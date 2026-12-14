package ru.tfc_aeronautics.stamping_press;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.belt.BeltBlockEntity;
import com.simibubi.create.content.kinetics.belt.BeltHelper;
import com.simibubi.create.content.kinetics.belt.behaviour.BeltProcessingBehaviour.ProcessingResult;
import com.simibubi.create.content.kinetics.belt.behaviour.TransportedItemStackHandlerBehaviour;
import com.simibubi.create.content.kinetics.belt.behaviour.TransportedItemStackHandlerBehaviour.TransportedResult;
import com.simibubi.create.content.kinetics.belt.transport.TransportedItemStack;
import com.simibubi.create.content.kinetics.press.PressingBehaviour;
import com.simibubi.create.content.kinetics.press.PressingBehaviour.PressingBehaviourSpecifics;
import com.simibubi.create.content.logistics.depot.DepotBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.filtering.FilteringBehaviour;

import net.createmod.catnip.math.VecHelper;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import net.dries007.tfc.client.TFCSounds;
import net.dries007.tfc.common.component.heat.HeatCapability;
import net.dries007.tfc.common.component.heat.IHeat;
import net.dries007.tfc.common.recipes.AnvilRecipe;
import net.dries007.tfc.common.recipes.KnappingRecipe;

/**
 * Brain of the {@link StampingPressBlock}. Wires a stock {@link PressingBehaviour}
 * for cycle / animation / belt / particle handling, and adds a
 * {@link FilteringBehaviour} that drives the recipe filter.
 *
 * <p>Two kinds of work:
 *
 * <ul>
 * <li><b>Наковальня</b> — один полный {@code tfc:anvil} рецепт за удар. Рецепт подходит,
 * если предмет горячий и его результат проходит фильтр.</li>
 * <li><b>Лепка глины</b> — рецепты кнаппинга TFC с типом «глина»/«огнеупорная глина»
 * ({@link ClayWorkingRecipes}). Один удар съедает порцию глины (5 кусочков) и штампует
 * изделие, выбранное фильтром рецептов.</li>
 * </ul>
 *
 * <p>Штатные belt-колбэки Create заточены под «пресс съедает ровно один предмет за удар»
 * ({@code BeltPressingCallbacks}: остаток стека уезжает на конвейер, минус одна штука).
 * Для лепки это не годится: пресс должен забирать с конвейера сразу порцию глины и уметь
 * оставить остаток — поэтому колбэки переопределены своими
 * ({@link #onBeltItemReceived} / {@link #onBeltItemHeld}).
 *
 * <p><b>Глина не прячется внутри пресса.</b> Прес держит стопку глины ({@link #clayHeld})
 * там, куда её положили — на конвейере или в контейнере — и ждёт, пока наберётся порция.
 * Следующие стопки складываются в неё: на конвейере пресс дотягивает их сам
 * ({@link #pullClayFromBehind}), в контейнере стопка копится на месте. Так что игрок всегда
 * видит, сколько глины осталось. Изделие получается только когда глины реально хватает: ровно
 * столько, сколько съедает удар ({@link #clayCost}), и никогда больше.
 *
 * <p>Фильтр — это и есть «задание» прессу: пустой фильтр означает, что ни один предмет не
 * обрабатывается, предметы просто проезжают под прессом.
 */
public class StampingPressBlockEntity extends KineticBlockEntity implements PressingBehaviourSpecifics {

    /**
     * Anvil tier the press counts as. TFC gates recipes behind the anvil's metal
     * tier ({@code copper = 1} … {@code red steel = 6}); the press is not made of
     * a TFC metal, so it satisfies every tier.
     */
    private static final int MAX_TIER = Integer.MAX_VALUE;

    /**
     * Сколько тиков пресс может не видеть свою стопку глины, прежде чем решить, что её
     * забрали из-под него. Страховка от «призрака»: если глину вынули из контейнера, пресс
     * не должен потом складывать в неё новую. Запас в несколько тиков нужен на окно между
     * ударом и следующим колбэком по остатку глины.
     */
    private static final int CLAY_HELD_GRACE = 4;

    /**
     * Радиус, в котором пресс ищет стопку глины, стоящую на ленте ЗА удерживаемой.
     *
     * <p>Create держит между соседними предметами на ленте зазор в целый блок
     * ({@code BeltInventory.spacing}), а удерживаемая стопка стоит ровно в центре
     * блока под прессом. Из-за этого следующая стопка упирается в удерживаемую на
     * расстоянии блока и до зоны пресса не доезжает вообще — прессу нужно дотягивать
     * её до себя самому. Радиус заведомо больше блока, чтобы накрыть стопку, которая
     * ещё подъезжает; вторая стопка очереди стоит в двух блоках и не попадает в окно.
     */
    private static final float CLAY_BEHIND_RADIUS = 1.75f;

    public PressingBehaviour pressingBehaviour;
    public FilteringBehaviour filtering;

    /**
     * Стопка глины, которую пресс держит под собой и ждёт, пока наберётся порция.
     * Лежит там, куда её положили (на конвейере или в контейнере), поэтому игрок её видит.
     */
    private TransportedItemStack clayHeld;

    /** Сколько кусочков глины съедает один удар для стопки {@link #clayHeld}. */
    private int clayCost;

    /** Когда пресс последний раз видел {@link #clayHeld} — по нему отсекаем «призраки». */
    private long clayHeldSeenAt;

    /** Последняя обработка на конвейере была лепкой — от этого зависит раскладка результата. */
    private boolean clayStrike;

    /**
     * Направление движения ленты под прессом: {@code +1} — {@code beltPosition}
     * растёт, {@code -1} — падает, {@code 0} — ленты под прессом нет (депот) или
     * её направление неизвестно.
     *
     * <p>Нужен, чтобы отличить «позади удерживаемой стопки» от «впереди неё»: у
     * ленты, идущей назад, позади — это БОЛЬШАЯ {@code beltPosition}, а не меньшая.
     */
    private int clayTrailSign;

    /**
     * Предмет, который пресс поймал с конвейера, но ещё не обработал. Нужен, чтобы в конце
     * цикла отличить «вход, ждущий удара» от «изделия прошлого удара»: изделие отпускать
     * надо, вход — обрабатывать.
     */
    private TransportedItemStack pendingBeltInput;

    public StampingPressBlockEntity(BlockPos pos, BlockState state) {
        super(StampingPressRegistration.STAMPING_PRESS_BE.get(), pos, state);
    }

    @Override
    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
        super.addBehaviours(behaviours);
        pressingBehaviour = new PressingBehaviour(this);
        // Свои колбэки вместо BeltPressingCallbacks: прессу нужно забирать с конвейера
        // сразу порцию глины, а не один предмет за удар.
        pressingBehaviour.whenItemEnters(this::onBeltItemReceived);
        pressingBehaviour.whileItemHeld(this::onBeltItemHeld);
        behaviours.add(pressingBehaviour);

        filtering = new FilteringBehaviour(this, new StampingPressFilterSlot())
            .forRecipes()
            .withCallback(this::onFilterChanged);
        behaviours.add(filtering);
    }

    @Override
    public void onLoad() {
        super.onLoad();
        if (level.isClientSide()) {
            StampingPressInstances.add(this);
        }
    }

    @Override
    public void tick() {
        super.tick();
        updateClayTrailSign();
        enableDepotMerging();
    }

    /**
     * Обновляет направление движения ленты под прессом.
     *
     * <p>Знак берётся ровно так, как его считает Create для самой ленты
     * ({@code BeltInventory}: {@code getDirectionAwareBeltMovementSpeed() > 0}),
     * иначе «позади» и «впереди» перепутаются на ленте, идущей назад.
     *
     * <p>Остановленная лента знак не обнуляет: очередь глины уже собрана, и её
     * надо продолжать догонять и после остановки ленты.
     */
    private void updateClayTrailSign() {
        if (!(level.getBlockEntity(worldPosition.below(2)) instanceof BeltBlockEntity belt)) return;
        BeltBlockEntity controller = belt.isController() ? belt : belt.getControllerBE();
        if (controller == null) return;
        float speed = controller.getDirectionAwareBeltMovementSpeed();
        if (speed > 0) clayTrailSign = 1;
        else if (speed < 0) clayTrailSign = -1;
    }

    /**
     * Включает накопление в депоте под прессом: без этого депот считает себя
     * занятым, пока в нём что-то лежит, и воронка больше не может положить туда
     * глину — пресс так и не дождётся порции.
     *
     * <p>Флаг {@code allowMerge} в NBT депота не сохраняется, поэтому включать его
     * надо каждый тик — это заодно переживает замену депота.
     */
    private void enableDepotMerging() {
        DepotBehaviour depot = BlockEntityBehaviour.get(level, worldPosition.below(2), DepotBehaviour.TYPE);
        if (depot != null && !depot.canMergeItems()) depot.enableMerging();
    }

    @Override
    public void onChunkUnloaded() {
        super.onChunkUnloaded();
        StampingPressInstances.remove(this);
    }

    /**
     * Фильтр сменили — значит, задание пресса сменилось тоже.
     */
    private void onFilterChanged(ItemStack filter) {
        setChanged();
    }

    @Override
    protected AABB createRenderBoundingBox() {
        return new AABB(worldPosition).expandTowards(0, -1.5, 0)
            .expandTowards(0, 2, 0);
    }

    // ----- Belt callbacks (замена BeltPressingCallbacks) -----

    /**
     * Предмет только въехал в зону пресса. Если пресс может его обработать — запускаем
     * цикл и держим предмет под прессом ({@code HOLD}), иначе предмет едет дальше.
     *
     * <p>Глина идёт отдельным путём: пресс не штампует, пока не наберётся порция. Стопка,
     * которой не хватает, остаётся на месте — пресс держит её и ждёт следующую; следующие
     * стопки пресс дотягивает к ней сам ({@link #pullClayFromBehind}).
     *
     * <p>Здесь мы лишь задерживаем стопку — после этого она оказывается в зоне и дожидается
     * своей очереди.
     */
    private ProcessingResult onBeltItemReceived(TransportedItemStack transported, TransportedItemStackHandlerBehaviour handler) {
        if (pressingBehaviour.specifics.getKineticSpeed() == 0) return ProcessingResult.PASS;

        Optional<KnappingRecipe> clayRecipe = findClayRecipe(transported.stack);
        if (clayRecipe.isPresent()) {
            if (clayHeld != null && level.getGameTime() - clayHeldSeenAt > CLAY_HELD_GRACE) {
                // Глину из-под пресса забрали — пресс больше её не держит.
                clayHeld = null;
            }
            if (clayHeld == null && !pressingBehaviour.running) {
                // Первая стопка: пресс берёт её и ждёт, пока наберётся порция.
                clayHeld = transported;
                clayCost = ClayWorkingRecipes.cost(clayRecipe.get());
                clayHeldSeenAt = level.getGameTime();
                if (clayHeld.stack.getCount() >= clayCost) {
                    pressingBehaviour.start(PressingBehaviour.Mode.BELT);
                }
                return ProcessingResult.HOLD;
            }
            // Пресс уже держит глину или занят — стопка ждёт: её дотянут в накопленную
            // в {@link #pullClayFromBehind}.
            return ProcessingResult.HOLD;
        }

        if (pressingBehaviour.running) {
            // Пресс занят — предмет ждёт под ним своего удара.
            pendingBeltInput = transported;
            return ProcessingResult.HOLD;
        }
        if (!tryProcessOnBelt(transported, null, true)) return ProcessingResult.PASS;

        pendingBeltInput = transported;
        pressingBehaviour.start(PressingBehaviour.Mode.BELT);
        return ProcessingResult.HOLD;
    }

    /**
     * Предмет висит под прессом. Каждый тик ждём момент удара ({@code CYCLE / 2}) и в этот
     * момент обрабатываем предмет.
     */
    private ProcessingResult onBeltItemHeld(TransportedItemStack transported, TransportedItemStackHandlerBehaviour handler) {
        if (pressingBehaviour.specifics.getKineticSpeed() == 0) return ProcessingResult.PASS;

        if (transported == clayHeld) {
            clayHeldSeenAt = level.getGameTime();
            if (!pressingBehaviour.running && clayHeld.stack.getCount() < clayCost) {
                // Глины не хватает — тянем следующую стопку с ленты.
                pullClayFromBehind(handler);
            }
        } else {
            // Глина в зоне пресса, но не та, которую пресс держит: значит прежнюю
            // стопку забрали (или депот подменил предмет) — перепринимаем новую.
            // Слияния здесь не бывает: стопка позади дотягивается pullClayFromBehind,
            // а депот копит сам. Сливать в прежнюю стопку нельзя — она уже не на
            // ленте, и глина ушла бы в никуда.
            Optional<KnappingRecipe> clayRecipe = findClayRecipe(transported.stack);
            if (clayRecipe.isPresent()) {
                clayHeld = transported;
                clayCost = ClayWorkingRecipes.cost(clayRecipe.get());
                clayHeldSeenAt = level.getGameTime();
                if (!pressingBehaviour.running && clayHeld.stack.getCount() >= clayCost) {
                    pressingBehaviour.start(PressingBehaviour.Mode.BELT);
                }
                return ProcessingResult.HOLD;
            }
        }

        if (!pressingBehaviour.running) {
            // Цикл закончился. Если под прессом висит ещё не обработанный вход (он приехал,
            // пока пресс был занят), начинаем новый цикл — иначе предмет уедет непереработанным.
            // Изделие прошлого удара отпускаем: его перерабатывать не нужно.
            if (transported == pendingBeltInput) {
                pendingBeltInput = null;
                if (!tryProcessOnBelt(transported, null, true)) return ProcessingResult.PASS;
                pressingBehaviour.start(PressingBehaviour.Mode.BELT);
                return ProcessingResult.HOLD;
            }
            if (transported == clayHeld) {
                // Стопка глины под прессом: порции ещё не набралось — держим её на месте
                // и ждём следующую стопку.
                if (clayHeld.stack.getCount() >= clayCost) {
                    pressingBehaviour.start(PressingBehaviour.Mode.BELT);
                }
                return ProcessingResult.HOLD;
            }
            return ProcessingResult.PASS;
        }
        if (pressingBehaviour.runningTicks != PressingBehaviour.CYCLE / 2) return ProcessingResult.HOLD;

        pressingBehaviour.particleItems.clear();
        List<ItemStack> results = new ArrayList<>();
        if (!tryProcessOnBelt(transported, results, false)) return ProcessingResult.PASS;

        boolean clay = clayStrike;
        if (transported == pendingBeltInput) pendingBeltInput = null;
        transported.clearFanProcessingData();

        List<TransportedItemStack> collect = results.stream()
            .map(stack -> {
                TransportedItemStack copy = transported.copy();
                boolean centered = BeltHelper.isItemUpright(stack);
                copy.stack = stack;
                copy.locked = true;
                copy.angle = centered ? 180 : level.random.nextInt(360);
                return copy;
            })
            .collect(Collectors.toList());

        if (clay) {
            // Остаток глины остаётся там же, где лежал. Если он короче порции — пресс
            // продолжает держать его и ждёт следующую стопку; если длиннее — остаток
            // остаётся на конвейере и сам запускает следующий удар.
            TransportedItemStack left = transported.copy();
            left.locked = true;
            if (left.stack.isEmpty()) {
                handler.handleProcessingOnItem(transported, TransportedResult.convertTo(collect));
                if (clayHeld == transported) clayHeld = null;
            } else {
                handler.handleProcessingOnItem(transported, TransportedResult.convertToAndLeaveHeld(collect, left));
                if (clayHeld == transported) clayHeld = left;
            }
        } else {
            // Наковальня: поведение Create — за удар съедается один предмет, остаток стека
            // остаётся на конвейере.
            boolean bulk = canProcessInBulk() || transported.stack.getCount() == 1;
            if (bulk) {
                if (collect.isEmpty()) {
                    handler.handleProcessingOnItem(transported, TransportedResult.removeItem());
                } else {
                    handler.handleProcessingOnItem(transported, TransportedResult.convertTo(collect));
                }
            } else {
                TransportedItemStack left = transported.copy();
                left.stack.shrink(1);
                if (collect.isEmpty()) {
                    handler.handleProcessingOnItem(transported, TransportedResult.convertTo(left));
                } else {
                    handler.handleProcessingOnItem(transported, TransportedResult.convertToAndLeaveHeld(collect, left));
                }
            }
        }

        pressingBehaviour.blockEntity.sendData();
        return ProcessingResult.HOLD;
    }

    /**
     * Тянет стопку глины, стоящую на ленте ЗА удерживаемой, в удерживаемую.
     *
     * <p>Обычным порядком стопка до пресса не доедет: Create держит между соседними
     * предметами на ленте зазор в целый блок, а удерживаемая стопка стоит ровно в
     * центре блока под прессом. Следующая стопка упирается в удерживаемую, и до зоны
     * пресса не доходит никогда — пресс достаёт её сам.
     *
     * <p>Сливается только глина того же типа, что и уже накопленная: рецепт лепки
     * выбирается по типу глины, и огнеупорная в обычную не подмешивается.
     *
     * <p>Работает только для ленты: в депоте накопление делает сам депот.
     */
    private void pullClayFromBehind(TransportedItemStackHandlerBehaviour handler) {
        if (clayHeld == null || clayTrailSign == 0) return;

        ResourceLocation heldType = ClayWorkingRecipes.clayTypeFor(clayHeld.stack);
        if (heldType == null) return;

        ItemStack held = clayHeld.stack;
        int room = held.getMaxStackSize() - held.getCount();
        if (room <= 0) return;

        boolean[] merged = { false };
        handler.handleCenteredProcessingOnAllItems(CLAY_BEHIND_RADIUS, t -> {
            if (merged[0]) return null;
            // Только то, что позади удерживаемой стопки: у ленты, идущей назад,
            // позади — это большая beltPosition.
            if (clayTrailSign * (clayHeld.beltPosition - t.beltPosition) <= 0) return null;
            if (!heldType.equals(ClayWorkingRecipes.clayTypeFor(t.stack))) return null;

            int take = Math.min(room, t.stack.getCount());
            if (take <= 0) return null;
            merged[0] = true;
            held.grow(take);

            if (take == t.stack.getCount()) {
                // Стопка ушла целиком в накопленную — убираем её с ленты.
                return TransportedResult.removeItem();
            }
            // Не влезло целиком — остаток возвращается на ленту отдельной стопкой.
            TransportedItemStack remainder = t.copy();
            remainder.stack.setCount(t.stack.getCount() - take);
            remainder.locked = false;
            return TransportedResult.convertTo(List.of(remainder));
        });

        if (merged[0] && !pressingBehaviour.running && held.getCount() >= clayCost) {
            // Порция набралась — бьём. Если пресс уже работает, цикл не трогаем:
            // перезапуск сбрасывал бы прогресс и удар мог бы не случиться никогда.
            pressingBehaviour.start(PressingBehaviour.Mode.BELT);
        }
    }

    // ----- PressingBehaviourSpecifics -----

    @Override
    public boolean tryProcessInBasin(boolean simulate) {
        return false;
    }

    @Override
    public boolean tryProcessOnBelt(TransportedItemStack input, List<ItemStack> outputList, boolean simulate) {
        clayStrike = false;

        Optional<KnappingRecipe> clayRecipe = findClayRecipe(input.stack);
        if (clayRecipe.isPresent()) {
            if (simulate) return true;
            return processClay(input, outputList, clayRecipe.get());
        }

        Optional<AnvilRecipe> recipe = findMatchingRecipe(input.stack);
        if (recipe.isEmpty()) return false;
        if (simulate) return true;

        pressingBehaviour.particleItems.add(input.stack);
        ItemStack output = assemble(recipe.get(), input.stack);
        if (!output.isEmpty()) outputList.add(output);
        return true;
    }

    @Override
    public boolean tryProcessInWorld(ItemEntity itemEntity, boolean simulate) {
        ItemStack input = itemEntity.getItem();

        Optional<KnappingRecipe> clayRecipe = findClayRecipe(input);
        if (clayRecipe.isPresent()) {
            // Пресс бьёт по глине, только если её хватает на порцию: иначе он будет
            // бесконечно стучать по куску, которого жалко.
            if (simulate) return input.getCount() >= ClayWorkingRecipes.cost(clayRecipe.get());
            return processClayInWorld(itemEntity, clayRecipe.get());
        }

        Optional<AnvilRecipe> recipe = findMatchingRecipe(input);
        if (recipe.isEmpty()) return false;
        if (simulate) return true;

        pressingBehaviour.particleItems.add(input);

        ItemStack output = assemble(recipe.get(), input);

        input.shrink(1);
        if (input.getCount() <= 0) itemEntity.discard();

        if (!output.isEmpty()) {
            ItemEntity out = new ItemEntity(level, itemEntity.getX(), itemEntity.getY(), itemEntity.getZ(), output);
            out.setDefaultPickUpDelay();
            level.addFreshEntity(out);
        }
        return true;
    }

    @Override
    public boolean canProcessInBulk() {
        return false;
    }

    @Override
    public void onPressingCompleted() {
        // Если стопку глины забрали, пока пресс бил, — цикл отработал вхолостую, и
        // держать её дальше не на чем: предмет давно не на ленте.
        if (clayHeld != null && level.getGameTime() - clayHeldSeenAt > CLAY_HELD_GRACE) {
            clayHeld = null;
        }
    }

    @Override
    public int getParticleAmount() {
        return 15;
    }

    @Override
    public float getKineticSpeed() {
        return getSpeed();
    }

    // ----- Лепка глины -----

    /**
     * Рецепт лепки, который подходит под фильтр пресса и под тип приехавшей глины.
     */
    private Optional<KnappingRecipe> findClayRecipe(ItemStack input) {
        if (filtering.getFilter().isEmpty()) return Optional.empty();
        // Дешёвая предварительная проверка: глина ли это вообще. Без неё пришлось бы
        // перебирать все рецепты кнаппинга на каждый предмет, попавший в зону пресса.
        if (!ClayWorkingRecipes.isClay(input)) return Optional.empty();
        return ClayWorkingRecipes.find(level, input, stack -> filtering.test(stack));
    }

    /**
     * Один удар пресса по стопке глины.
     *
     * <p>Удар съедает ровно порцию ({@link #clayCost}) и штампует изделие. Если глины
     * меньше порции — изделия нет, стопка остаётся на месте: пресс её держит и ждёт
     * следующую.
     */
    private boolean processClay(TransportedItemStack input, List<ItemStack> outputList, KnappingRecipe recipe) {
        clayStrike = true;
        int cost = ClayWorkingRecipes.cost(recipe);

        ItemStack clayStack = input.stack.copyWithCount(1);
        pressingBehaviour.particleItems.add(clayStack);

        if (input.stack.getCount() < cost) {
            // Глины не хватает — изделия нет, стопка остаётся там, где лежала.
            spawnClayParticles(clayStack, true);
            playClaySound(true);
            setChanged();
            return true;
        }

        input.stack.shrink(cost);
        outputList.add(recipe.getResultItem(level.registryAccess()).copy());

        spawnClayParticles(clayStack, true);
        playClaySound(true);
        setChanged();
        return true;
    }

    /**
     * То же, но для предметов, лежащих на земле под прессом: изделие появляется как
     * отдельная сущность, остаток глины остаётся лежать и будет обработан следующим
     * ударом.
     */
    private boolean processClayInWorld(ItemEntity itemEntity, KnappingRecipe recipe) {
        int cost = ClayWorkingRecipes.cost(recipe);

        ItemStack stack = itemEntity.getItem();
        ItemStack clayStack = stack.copyWithCount(1);
        pressingBehaviour.particleItems.add(clayStack);

        if (stack.getCount() < cost) {
            // Глины не хватает — изделия нет, кусок остаётся лежать на месте.
            spawnClayParticles(clayStack, false);
            playClaySound(false);
            setChanged();
            return true;
        }

        stack.shrink(cost);
        if (stack.isEmpty()) itemEntity.discard();

        ItemStack output = recipe.getResultItem(level.registryAccess()).copy();
        if (!output.isEmpty()) {
            ItemEntity out = new ItemEntity(level, itemEntity.getX(), itemEntity.getY(), itemEntity.getZ(), output);
            out.setDefaultPickUpDelay();
            level.addFreshEntity(out);
        }

        spawnClayParticles(clayStack, false);
        playClaySound(false);
        setChanged();
        return true;
    }

    /**
     * Разлетающиеся частицы глины: штатные частицы пресса (из {@code particleItems}) плюс
     * облачко брызг вокруг места удара.
     */
    private void spawnClayParticles(ItemStack clayStack, boolean onBelt) {
        if (!(level instanceof ServerLevel serverLevel)) return;

        Vec3 pos = strikePosition(onBelt);
        serverLevel.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, clayStack),
            pos.x, pos.y, pos.z, 14, 0.25, 0.15, 0.25, 0.02);
    }

    /** Звук лепки глины — тот же, что TFC играет при ручном кнаппинге. */
    private void playClaySound(boolean onBelt) {
        if (level == null || level.isClientSide) return;
        Vec3 pos = strikePosition(onBelt);
        level.playSound(null, pos.x, pos.y, pos.z, TFCSounds.KNAP_CLAY.get(), SoundSource.BLOCKS,
            0.9f, 0.92f + level.random.nextFloat() * 0.16f);
    }

    /** Точка удара: так же, как считает Create — на ленте это блок под прессом, на земле — блок ниже. */
    private Vec3 strikePosition(boolean onBelt) {
        if (onBelt) {
            return VecHelper.getCenterOf(worldPosition.below(2)).add(0, 8 / 16f, 0);
        }
        return VecHelper.getCenterOf(worldPosition.below(1)).add(0, -1 / 4f, 0);
    }

    // ----- Recipe lookup -----

    private Optional<AnvilRecipe> findMatchingRecipe(ItemStack input) {
        if (filtering.getFilter().isEmpty()) return Optional.empty();
        if (!HeatCapability.has(input)) return Optional.empty();

        IHeat heat = HeatCapability.get(input);
        if (heat == null || !heat.canWork()) return Optional.empty();

        return AnvilRecipe.getAll(level, input, MAX_TIER).stream()
            .map(RecipeHolder::value)
            .filter(r -> filtering.test(assemble(r, input)))
            .findFirst();
    }

    /**
     * Mirrors {@code AnvilBlockEntity}: the output always inherits the input's
     * temperature, so a pressed part comes out as hot as it went in.
     */
    private ItemStack assemble(AnvilRecipe recipe, ItemStack input) {
        ItemStack output = recipe.assemble(stubInventory(input.copyWithCount(1)), level.registryAccess());
        IHeat outputHeat = HeatCapability.get(output);
        if (outputHeat != null) outputHeat.setTemperatureIfWarmer(HeatCapability.get(input));
        return output;
    }

    private AnvilRecipe.Inventory stubInventory(ItemStack input) {
        return new AnvilRecipe.Inventory() {
            @Override public ItemStack getItem(int slot) { return input; }
            @Override public int size() { return 1; }
            @Override public ItemStack getItem() { return input; }
            @Override public int getTier() { return 0; }
            @Override public long getSeed() { return level instanceof ServerLevel sl ? sl.getSeed() : 0; }
        };
    }
}
