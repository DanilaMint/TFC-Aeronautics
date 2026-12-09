package ru.tfc_aeronautics.stamping_press;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;

import net.dries007.tfc.common.recipes.KnappingRecipe;
import net.dries007.tfc.common.recipes.RecipeHelpers;
import net.dries007.tfc.common.recipes.TFCRecipeTypes;
import net.dries007.tfc.util.data.KnappingType;

/**
 * Рецепты «лепки глины» — это рецепты кнаппинга TFC ({@code tfc:knapping}), у которых тип
 * кнаппинга — глина или огнеупорная глина.
 *
 * <p>В TFC отдельных рецептов лепки нет: у {@link KnappingRecipe} нет ингредиента, сама глина
 * задаётся типом кнаппинга ({@code tfc:clay} → {@code minecraft:clay_ball},
 * {@code tfc:fire_clay} → {@code tfc:fire_clay}), а расход глины (5 кусочков) зашит в тип
 * ({@link KnappingType#amountToConsume()}). Рецепты различаются формой, которую игрок
 * лепит руками; для машины формой пренебрегаем — рецепт выбирается по результату, который
 * задан фильтром рецептов пресса.
 *
 * <p>Важно: {@link KnappingType#get(ItemStack)} для поиска типа не годится — он зовёт
 * {@code SizedIngredient#test}, а тот требует {@code count >= amount} (5). Поэтому тип глины
 * определяется через {@code inputItem().ingredient().test(stack)}, который проверяет только
 * ингредиент.
 */
public final class ClayWorkingRecipes {

    /** Тип кнаппинга «обычная глина». */
    public static final ResourceLocation CLAY_KNAPPING = ResourceLocation.fromNamespaceAndPath("tfc", "clay");
    /** Тип кнаппинга «огнеупорная глина». */
    public static final ResourceLocation FIRE_CLAY_KNAPPING = ResourceLocation.fromNamespaceAndPath("tfc", "fire_clay");

    private ClayWorkingRecipes() {}

    /**
     * Только рецепты глины: у камня, кожи и прочих типов кнаппинга другой ингредиент,
     * прессу они не нужны.
     */
    public static boolean isClayKnapping(KnappingRecipe recipe) {
        ResourceLocation id = recipe.knappingType().id();
        return CLAY_KNAPPING.equals(id) || FIRE_CLAY_KNAPPING.equals(id);
    }

    /**
     * Дешёвая проверка «это глина?» — без неё пришлось бы перебирать все рецепты
     * кнаппинга на каждый предмет, попавший в зону пресса.
     */
    public static boolean isClay(ItemStack stack) {
        if (stack.isEmpty()) return false;
        for (ResourceLocation id : new ResourceLocation[] { CLAY_KNAPPING, FIRE_CLAY_KNAPPING }) {
            KnappingType type = KnappingType.MANAGER.get(id);
            if (type != null && type.inputItem().ingredient().test(stack)) return true;
        }
        return false;
    }

    /**
     * Тип кнаппинга, которому соответствует стек: {@code tfc:clay} для обычной
     * глины, {@code tfc:fire_clay} для огнеупорной. {@code null}, если стек —
     * не глина.
     *
     * <p>Тип определяется через {@code inputItem().ingredient()} — только ингредиент:
     * {@code SizedIngredient#test} требует {@code count >= 5} и на стеке из одного
     * кусочка не сработает.
     *
     * <p>Нужен, чтобы не подмешивать огнеупорную глину к обычной: рецепт лепки
     * выбирается по типу глины, и у них разные наборы рецептов.
     */
    public static ResourceLocation clayTypeFor(ItemStack stack) {
        if (stack.isEmpty()) return null;
        for (ResourceLocation id : new ResourceLocation[] { CLAY_KNAPPING, FIRE_CLAY_KNAPPING }) {
            KnappingType type = KnappingType.MANAGER.get(id);
            if (type != null && type.inputItem().ingredient().test(stack)) return id;
        }
        return null;
    }

    /**
     * Ищет рецепт лепки, который пресс может выполнить прямо сейчас.
     *
     * @param level      мир пресса
     * @param input      предмет, приехавший на пресс (должен быть глиной нужного типа)
     * @param resultTest проверка результата рецепта — в прессе это фильтр рецептов
     * @return рецепт с максимальным количеством результата, если такой есть
     */
    public static Optional<KnappingRecipe> find(Level level, ItemStack input, Predicate<ItemStack> resultTest) {
        List<KnappingRecipe> matches = new ArrayList<>();
        for (var holder : RecipeHelpers.getRecipes(level, TFCRecipeTypes.KNAPPING)) {
            KnappingRecipe recipe = holder.value();
            if (!isClayKnapping(recipe)) continue;
            if (!clayIngredient(recipe).test(input)) continue;
            if (!resultTest.test(recipe.getResultItem(level.registryAccess()))) continue;
            matches.add(recipe);
        }
        // На один предмет могут быть два рецепта (чашка: 4 или 2) — берём максимум.
        return matches.stream()
            .max(Comparator.comparingInt(recipe -> recipe.getResultItem(level.registryAccess()).getCount()));
    }

    /** Сколько кусочков глины съедает один удар пресса. */
    public static int cost(KnappingRecipe recipe) {
        return recipe.knappingType().get().amountToConsume();
    }

    /** Какой предмет считается глиной для этого рецепта. */
    public static Ingredient clayIngredient(KnappingRecipe recipe) {
        return recipe.knappingType().get().inputItem().ingredient();
    }
}
