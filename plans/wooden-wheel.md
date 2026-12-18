# Wooden Wheels (TFC wood variants, per-wood)

**Прогресс:** 13/13 ✓ (сборка jar'а успешна; рантайм-чек в Prism-лаунчере — за пользователем)

20 предметов — по одному колесу на каждую породу дерева TFC.
Namespace-путь в стиле TFC convention: `tfc_aeronautics:wood/wheel/<wood>`.

Колесо садится на `offroad:wheel_mount` (мод Create Offroad, jarjar-ом внутри
`create-aeronautics-bundled`) и ведёт себя как резиновая шина — с одним отличием:
**изнашивается**. Прочность 256, каждый пройденный блок пути стоит 1/20 прочности
(≈5120 блоков до поломки). Сломанное колесо исчезает с крепления, машина остаётся
без колеса.

Рецепт: 8 брусьев нужного дерева (`tfc:wood/lumber/<wood>`) ромбом вокруг палки
(`minecraft:stick`) — `["lll","lsl","lll"]` → 1 колесо.

Список 20 пород: acacia, ash, aspen, birch, blackwood, chestnut,
douglas_fir, hickory, kapok, mangrove, maple, oak, palm, pine, rosewood,
sequoia, spruce, sycamore, white_cedar, willow.

## Регистрация предметов
- [x] `src/main/java/ru/tfc_aeronautics/wheel/WoodenWheelItem.java` — extends `dev.ryanhcode.offroad.content.items.tire.TireItem` (наследуем сообщение «шину нужно насаживать на переднюю сторону колёсного крепления»); константы `DURABILITY = 256`, `RADIUS = 15.5f/16f` (как у `offroad:tire`), `BLOCKS_PER_DAMAGE = 20.0`; `appendHoverText` → `item.tfc_aeronautics.wood.wheel.tooltip`
- [x] `src/main/java/ru/tfc_aeronautics/wheel/WoodenWheelRegistration.java` — `DeferredRegister.Items` + цикл по 20 породам → `ITEMS.register("wood/wheel/" + wood, ...)` с `.stacksTo(1).durability(DURABILITY).component(OffroadDataComponents.TIRE, new TireLike(RADIUS))`
- [x] Подключение в `TFCAeronautics.java` → `WoodenWheelRegistration.register(modEventBus)`
- [x] В `CreativeTabs.java` → 20 предметов в `displayItems`

## Износ (миксин)
- [x] `src/main/java/ru/tfc_aeronautics/mixin/WheelMountBlockEntityMixin.java` — `@Mixin(WheelMountBlockEntity.class)`, `@Inject(method = "sable$physicsTick", at = @At("HEAD"))`: берём скорость contraption'а (`handle.getLinearVelocity().length()`), копим пройденный путь, каждый `BLOCKS_PER_DAMAGE` блоков добавляем `minecraft:damage` в стек колеса; при достижении прочности колесо ломается (`slot.setStack(ItemStack.EMPTY)` + звук `ITEM_BREAK`)
- [x] `src/main/resources/tfc_aeronautics.mixins.json` → `"WheelMountBlockEntityMixin"`

## Модель (Blockbench → OBJ)
- [x] Модель собрана в Blockbench (формат `free`): **27 кубов** — восьмиугольный обод (8 балок),
      8 спиц, деревянная ступица, стальной воротник ступицы, стальная ось, 8 стальных заклёпок
      на ободе; `check_model` → 0 geometry issues, `audit_complexity` → acceptable
- [x] Модель **стоячая**: диск в плоскости XY, ось вдоль Z, центр колеса — (8, 8, 8) юнитов =
      (0.5, 0.5, 0.5) блока. Это тот же кадр, что у штатной `offroad:tire`: её модель лежит
      плашмя, а рендерер offroad ставит её вертикально поворотом +90° по X из
      `TireLike.rotation`. Наше колесо уже стоит, поэтому поворот компонента —
      `new TireLike(RADIUS, new Vec3(0, 0, 0), Vec3.ZERO, null)`
- [x] Внешний радиус — 1.0 блока (как у штатной шины; физический радиус колеса 15.5/16)
- [x] Деревянная часть (обод, спицы, ступица, воротник, заклёпки) сдвинута по оси к
      креплению на +4 юнита: z = 9…15 (0.5625…0.9375 блока) — ступица вплотную к оси
      крепления. Ось `axle` укорочена до 2×2×6 (z = 10…16): спрятана в ступице, наружу
      выступает только 1 юнит в сторону крепления и упирается в `tele_inner` (торец на
      z = 1.0 блока, как `axis` у штатной шины); снаружи стального вала не видно. В
      item-моделях — `"automatic_culling": false`, иначе OBJ-лоадер пометил бы торец оси
      (z = 1) cullface-ом и он бы не рисовался
- [x] Экспорт в OBJ: `generate/generate_wheel_obj.py` собирает из дампа `item.obj` + `item.mtl`
      в `src/main/resources/assets/tfc_aeronautics/models/item/wood/wheel/`. Без поворота группы
      (модель уже в нужном кадре), масштаб 1/16, box-UV на грань (1 тексель = 1/16 блока),
      смещение UV — детерминированное от имени куба, чтобы соседние детали не брали один
      и тот же клочок доски
- [x] `.bbmodel` сохранён: `blockbench/wooden_wheel.bbmodel` (песочница Blockbench не видит
      воркспейс, поэтому файл выгружен через MCP `execute_script` и записан на хосте)

## Текстуры и модели предметов
- [x] Текстура стали: `generate/generate_wooden_wheel.py` → `assets/tfc_aeronautics/textures/block/wooden_wheel/steel.png` (16×16, PIL)
- [x] Per-wood item-модели: тот же скрипт → `assets/tfc_aeronautics/models/item/wood/wheel/<wood>.json` — `loader: neoforge:obj`, общая геометрия + привязка материала `wood` к `tfc:block/wood/planks/<wood>`
- [x] `item_size` (TFC): `generate/item_sizes_map.py` → группа `medium`/`large` для 20 колёс

## Рецепты
- [x] 20 × `src/generated/resources/data/tfc_aeronautics/recipe/crafting/wood/wheel/<wood>.json` (генерирует `generate/generate_wooden_wheel.py`):
  ```json
  {
    "type": "minecraft:crafting_shaped",
    "category": "misc",
    "show_notification": false,
    "key": {
      "l": { "item": "tfc:wood/lumber/oak" },
      "s": { "item": "minecraft:stick" }
    },
    "pattern": [ "lll", "lsl", "lll" ],
    "result": { "count": 1, "id": "tfc_aeronautics:wood/wheel/oak" }
  }
  ```

## Зависимости
- [x] `build.gradle` → 4 × `compileOnly`: `offroad-neoforge-1.3.2.jar`, `simulated-neoforge-1.3.2.jar`, `sable-neoforge-1.21.1-2.0.6.jar`, `veil-neoforge-4.3.2.jar`
- [x] `tools/fetch_offroad_libs.sh` — достаёт эти jar'ы из jarjar-бандла и мода sable в `libs/` (каталог в `.gitignore`)
- [x] `src/main/templates/META-INF/neoforge.mods.toml` → зависимость `modId="offroad"`, `type="required"`

## Локализация
- [x] `item.tfc_aeronautics.wood.wheel.<wood>` — 40 ключей (ru_ru + en_us), нейтральные формы: «Дубовое колесо» / "Oak Wheel"
- [x] `item.tfc_aeronautics.wood.wheel.tooltip` — «Изнашивается при езде» / "Wears out while driving"

## Доработки (goggle-строка, конфиг, столкновения, звук поломки)
- [x] Конфиг `Config.WOODEN_WHEEL_WEAR_MULTIPLIER` (`woodenWheelWearMultiplier`, 1.0, 0.0–100.0) — множитель износа (езда и столкновения); 0.0 отключает износ
- [x] `WheelMountBlockEntityMixin` — износ умножается на `woodenWheelWearMultiplier`; добавлен износ от столкновений: `Δv` линейной скорости между соседними сабстепами выше `WoodenWheelItem.COLLISION_IMPACT_THRESHOLD` (2.0 м/с) → `wearFraction += Δv * COLLISION_BLOCKS_PER_SPEED` (4.0 блока на м/с)
- [x] `KineticBlockEntityGogglesMixin` (`@Mixin(KineticBlockEntity)` → инъекция в `addToGoggleTooltip` на RETURN) — по наведению с инженерными очками на колесо на `offroad:wheel_mount` добавляет в оверлей строку «Состояние колеса: NN%» (процент оставшейся прочности); зарегистрирован в `tfc_aeronautics.mixins.json`
- [x] Звук поломки: 3 mp3 из `tmp/` (0.80/1.41/4.21 с) обрезаны до ≤1 с (тишина по краям убрана, 8 мс fade in/out, нормализация −1 dBFS) и закодированы в Ogg Vorbis: `assets/tfc_aeronautics/sounds/wooden_wheel/break_1..3.ogg` (0.280/1.000/1.000 с); `assets/tfc_aeronautics/sounds.json` → `wood/break` (3 варианта, случайный выбор); `WoodenWheelRegistration.SOUNDS/BREAK_SOUND`; в миксине вместо `SoundEvents.ITEM_BREAK`
- [x] Локализация: `tfc_aeronautics.goggles.wooden_wheel.condition` («Состояние колеса: %s%%» / "Wheel condition: %s%%"), `subtitles.tfc_aeronautics.wood.break`
