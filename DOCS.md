# TFC Aeronautics — документация мода

> Бридж-аддон между TerraFirmaCraft, Create и Simulated. Добавляет аэронавтику
> в реалистичное выживание TFC: материалы, металлургию, переплавку и механику
> кинетических машин, которые корректно работают с TFC-теплом и TFC-формовкой.

---

## Содержание

1. [Конфигурация](#1-конфигурация)
2. [Металлические порошки](#2-металлические-порошки)
3. [Штамп-пресс (Stamping Press)](#3-штамп-пресс-stamping-press)
4. [Нагреватель (Heater)](#4-нагреватель-heater)
5. [Спут Create + TFC литьё](#5-спут-create--tfc-литьё)
6. [Тонкие листы (Tight sheet)](#6-тонкие-листы-tight-sheet)
7. [Урон от вращающегося вала](#7-урон-от-вращающегося-вала)
8. [Корпуса Create из брёвен TFC](#8-корпуса-create-из-брёвен-tfc)
9. [Фреймворк атмосферных структур](#9-фреймворк-атмосферных-структур)
10. [Древняя гробница (Ancient Graveyard)](#10-древняя-гробница-ancient-graveyard)
11. [Древнее укрытие (Ancient Shelter)](#11-древнее-укрытие-ancient-shelter)
12. [Дом фермера (Farmer House)](#12-дом-фермера-farmer-house)
13. [Богатая гробница (Rich Graveyard)](#13-богатая-гробница-rich-graveyard)
14. [Дом кожевника (Tanner House)](#14-дом-кожевника-tanner-house)
15. [Пропитанная джутовая ткань (Impregnated Burlap Cloth)](#15-пропитанная-джутовая-ткань-impregnated-burlap-cloth)
16. [Нагревательные элементы (Heat Dealers)](#16-нагревательные-элементы-heat-dealers)
17. [Топливо TFC в портативных двигателях](#17-топливо-tfc-в-портативных-двигателях)
18. [Скрытие TFC-кинематики](#18-скрытие-tfc-кинематики)
19. [Простые замены рецептов (Recipe overrides)](#19-простые-замены-рецептов-recipe-overrides)
20. [Замена slimeball на `tfc:glue`](#20-замена-slimeball-на-tfcglue)
21. [Наковальни для остальных металлов (Tier-1 Anvils)](#21-наковальни-для-остальных-металлов-tier-1-anvils)
22. [Деревянные кронштейны по породе (TFC Wooden Brackets)](#22-деревянные-кронштейны-по-породе-tfc-wooden-brackets)
23. [Depot: крафт молотком по андезитовому корпусу (Hammer-craft Depot)](#23-depot-крафт-молотком-по-андезитовому-корпусу-hammer-craft-depot)
24. [TFC FOOD processing в Create-машинах](#24-tfc-food-processing-в-create-машинах)
25. [Сверло через TFC-сварку (Drill Head)](#25-сверло-через-tfc-сварку-drill-head)
26. [Бесплатная конвертация `tfc:rope` ↔ `simulated:rope_coupling`](#26-бесплатная-конвертация-tfcrope--simulatedrope_coupling)
27. [`create:electron_tube`: ручной и deploy-альтернативный крафт](#27-createelectron_tube-ручной-и-deploy-альтернативный-крафт)
28. [Сварочный стол (Welding Depot)](#28-сварочный-стол-welding-depot)
29. [Точная температура через инженерные очки Create](#29-точная-температура-через-инженерные-очки-create)
30. [Точная температура в heat-индикаторах блок-GUI](#30-точная-температура-в-heat-индикаторах-блок-gui)
31. [Редстоун-пластина (Redstone Plate)](#31-редстоун-пластина-redstone-plate)
32. [Лезвие харвестера через TFC-наковальню (Harvester Blade)](#32-лезвие-харвестера-через-tfc-наковальню-harvester-blade)
33. [Сохранение тепла в `create:pressing` (RecipeApplierHeatMixin)](#33-сохранение-тепла-в-createpressing-recipeapplierheatmixin)
34. [Змеевик-конденсатор (Condenser Coil)](#34-змеевик-конденсатор-condenser-coil)
35. [Тег `tfc_aeronautics:iron_sheet` — консолидация листов железа/стали](#35-тег-tfc_aeronauticsiron_sheet)
36. [TFC Crucible: интеграция с belt / fluid_pipe / funnel / heat](#36-tfc-crucible-интеграция-с-belt--fluid_pipe--funnel--heat)
37. [Шины offroad из резины (Rubber Tires)](#37-шины-offroad-из-резины-rubber-tires)
38. [TFC-сундуки как хранилища конструкций Create (Mounted Storage)](#38-tfc-сундуки-как-хранилища-конструкций-create-mounted-storage)
39. [Чаша Create выполняет `tfc:barrel_instant` рецепты](#39-чаша-create-выполняет-tfcbarrel_instant-рецепты)
40. [Достижения (advancements)](#40-достижения-advancements)
40. [Кок-сагыз (Kok-Saghyz) — культура](#40-кок-сагыз-kok-saghyz--культура)

---

## 1. Конфигурация

Файл: `common.toml` в директории конфигов. Загружается через
`ModConfig.Type.COMMON`, поглощается в `Aeronautics#Aeronautics` через
`modContainer.registerConfig`.

| Ключ | Тип | Диапазон | Назначение |
|------|-----|----------|------------|
| `tfcFuelInEngines` | boolean | — | Включает распознавание TFC-топлива в `simulated:portable_engine` (и любых других потребителях `getBurnTime`). См. [раздел 17](#17-топливо-tfc-в-simulated-portable_engine). |
| `resinDropChance` | double | 0.0–1.0 | Шанс выпадения комка смолы при обдирании коры. 0.15 = 15%. |
| `shaftDamageEnabled` | boolean | — | Включает урон от касания голого вращающегося вала. См. [раздел 7](#7-урон-от-вращающегося-вала). |
| `shaftDamageStartRpm` | double | 0.0–1024.0 | Минимальный порог оборотов, ниже которого вал безопасен. |
| `shaftDamageLethalRpm` | double | 1.0–1024.0 | Обороты, на которых наносится `shaftDamageLethal`. Выше урон продолжает расти. |
| `shaftDamageLethal` | double | 0.0–1000.0 | Урон в HP на смертельных оборотах. 6.67 ≈ треть HP игрока без брони. |
| `shaftDamageMultiplier` | double | 0.0–100.0 | Сквозной множитель всей кривой урона. |
| `shaftKnockbackBase` | double | 0.0–2.0 | Базовая сила отбрасывания при ударе валом. |
| `shaftKnockbackPerRpm` | double | 0.0–0.1 | Прибавка к отбрасыванию за каждый оборот выше порога. |
| `shaftSoundVolume` | double | 0.0–1.0 | Громкость звука удара. 0.0 — тишина. |
| `heaterSpeedMultiplier` | double | 0.0–10.0 | Множитель скорости нагрева `tfc_aeronautics:heater`. Масштабирует параметр `modifier` TFC'овского `HeatCapability.addTemp` (default `3`) — то есть умножает скорость нагрева `modifier / heatCapacity` за тик — и температуру, передаваемую в `HeatCapability.provideHeatTo` (блок сверху). 1.0 = как сейчас; 2.0 ≈ вдвое быстрее; 0.0 = за один тик предмету и блоку сверху назначается температура с ручки (`maxTemperature`), после чего обычная логика `tryApplyHeatingRecipe` проверяет, есть ли рецепт при этой температуре, и преобразует предмет. Чтобы рецепт сработал, ручка должна быть выставлена не ниже температуры рецепта. Не влияет на физическую `temperature` блока (сохранение в NBT). |

Все ключи работают и предназначены в первую очередь для сборок:
---

## 2. Металлические порошки

Мод вводит 8 металлических порошков — перемолотого сырья, пригодного для
переплавки в стандартной TFC-печи.

| Порошок | id | Температура плавления | Жидкий металл |
|---------|----|----------------------|----------------|
| Медный | `copper` | 1080 °C | `tfc:metal/copper` |
| Оловянный | `tin` | 230 °C | `tfc:metal/tin` |
| Цинковый | `zinc` | 420 °C | `tfc:metal/zinc` |
| Висмутный | `bismuth` | 270 °C | `tfc:metal/bismuth` |
| Чугунный | `cast_iron` | 1535 °C | `tfc:metal/cast_iron` |
| Золотой | `gold` | 1060 °C | `tfc:metal/gold` |
| Серебряный | `silver` | 970 °C | `tfc:metal/silver` |
| Никелевый | `nickel` | 1450 °C | `tfc:metal/nickel` |

### Регистрация

Точка входа: `ru.tfc_aeronautics.powder.PowderRegistration`. Каждое значение
перечисления `MetalPowder` автоматически превращается в `DeferredHolder<Item, ?>`
через `Helpers.mapOf(...)` — тот же приём, что в TFC `TFCItems.METAL_ITEMS`.
Итоговое имя в реестре: `tfc_aeronautics:powder/<id>`.

Каждый порошок — это `MetalPowderItem extends Item`. Сама по себе вещь не
обладает поведением — всё нагревание и метаморфозы делает TFC через датапаки.

### Получение

Один путь на сегодня — только через жернов (см. каталог
`tfc_aeronautics:only_quern` ниже).

* **`tfc:quern`** — жернов. Перемалывает слиток в 20 ед. порошка (медленно,
  руками). Рецепты лежат в `data/tfc_aeronautics/recipe/quern/<id>_powder.json`
  с типом `tfc:quern`.

#### `tfc_aeronautics:only_quern` — каталог рецептов только для жернова

Это не отдельный `RecipeType`, а соглашение об именовании директорий. TFC
обрабатывает любой рецепт с `"type": "tfc:quern"` независимо от вложенной
папки, а Create-мельница видит только `"type": "create:milling"`. Поэтому,
чтобы рецепт «видел только жернов», достаточно не публиковать его
`create:milling`-зеркало.

Сейчас в эту категорию попадают 8 слитков → порошков: bismuth, cast_iron,
copper, gold, nickel, silver, tin, zinc.

#### Зеркалирование TFC `tfc:quern` рецептов в Create `milling`

Большинство TFC-рецептов `tfc:quern` мы зеркалируем в
`data/create/recipe/milling/<тот_же_путь>.json` с типом `create:milling`,
`processing_time: 250`, чтобы Create-мельница тоже их обрабатывала
(зеркалирование — по конвенции в исходный неймспейс, см.
[[feedback-recipe-override-convention]]).

Зеркалируются как обычные `create:milling` (59 файлов под `data/create/recipe/milling/`):

* `canola_paste.json`, `lime_dye.json` — одиночные ингредиенты;
* `ore/gypsum.json` — известняк → 1 гипс;
* `powder/*.json` (56 файлов) — одиночные рудные ингредиенты и `#tfc:fluxstone`.

`bone` → 3 bone_meal уже покрыт собственным рецептом Create
`data/create/recipe/milling/bone.json` (который ещё и бонусом даёт
25% шанс white_dye), так что зеркало не публикуем — иначе бы затенили
полезный бонус.

#### `tfc_aeronautics:quern_milling` — поддержка TFC-модификаторов в мельнице

У TFC `food/<grain>_flour.json` ингредиент — сложный `tfc:and { item: …, tfc:not_rotten }`,
а результат несёт `result.modifiers: [{ type: tfc:copy_food }]` и обёртку
`result.stack`. Стандартный `create:milling` не поддерживает ни сложные
предикаты, ни модификаторы результата, поэтому для этих 6 рецептов
заводим кастомный `RecipeType` и собственный маршрут обработки в
Create-мельнице.

JSON-форма (см. `data/tfc_aeronautics/recipe/milling/food/wheat_flour.json`):

```json
{
  "type": "tfc_aeronautics:quern_milling",
  "ingredient": {
    "type": "tfc:and",
    "children": [
      { "item": "tfc:food/wheat_grain" },
      { "type": "tfc:not_rotten" }
    ]
  },
  "result": {
    "modifiers": [{ "type": "tfc:copy_food" }],
    "stack": { "count": 1, "id": "tfc:food/wheat_flour" }
  },
  "processing_time": 250
}
```

Чтобы мельница вообще увидела этот `RecipeType`, реализация живёт в Java
(`src/main/java/ru/tfc_aeronautics/recipe/`):

* `QuernMillingRecipe` — наследник `MillingRecipe`, хранит `Ingredient` и
  `ItemStackProvider` (включая модификаторы).
* `QuernMillingRecipeSerializer` — `RecipeSerializer`, читает тот же TFC-формат
  через `ItemStackProvider.CODEC` (включая `tfc:copy_food`).
* `QuernMillingRecipeType` — `DeferredRegister` для `RecipeType` и
  `RecipeSerializer` под id `tfc_aeronautics:quern_milling`.
* `mixin/MillstoneBlockEntityMixin` — три `@Inject`/`@Redirect` в `tick()`,
  `process()` и `canProcess()`. Когда вход соответствует нашему рецепсу,
  `process()` вызывает `ItemStackProvider.getSingleStack(input)` вместо
  стандартного `rollResults(random)` — поэтому `tfc:copy_food` (и любой
  другой `ItemStackModifier`) реально применяется, а не теряется.

Поведенческий результат неотличим от жернова: Create-мельница принимает
**только несгнившее** зерно (через `tfc:not_rotten`), а получившаяся мука
получает decay и food-data зерна (через `tfc:copy_food`).

**Синхронизация срока годности.** В первой реализации срок у муки из мельницы
сбрасывался: `MillstoneBlockEntity.process()` сначала делал `inputSlot.shrink(1)`,
потом уже вызывал `rollResults` — к этому моменту в слоте оставалось
`ItemStack.EMPTY`, и `FoodCapability.updateFoodFromPrevious(EMPTY, flour)`
отказывался копировать FOOD-данные (`oldFood == null` → ранний возврат). TFC-жернов
работает иначе: `recipe.assemble(inputStack)` вызывается **до** `shrink(1)`, поэтому
input всегда non-empty. Mixin теперь захватывает pre-shrink input в начале
`process()` через `@Inject(at = @At("HEAD"))` и сохраняет в `@Unique`-поле
**копию** (`inputInv.getStackInSlot(0).copy()`, а не голую ссылку — иначе
последующий in-place `shrink(1)` обнулит count у нашего снимка, и `ItemStack.copy()`
внутри `getSingleStack` отдаст `EMPTY`); redirect `aeronautics$rollResults`
подставляет его в `ItemStackProvider.getSingleStack`. `CopyFoodModifier` получает
реальное зерно и корректно применяет TFC-формулу `Cf = (1 - p) * T + p * Ci` с
`p = newDecay / oldDecay` — мука из мельницы теперь имеет тот же
`creationDate`, что и мука из жернова, помолотого из того же зерна.

**Не зеркалируются** — естественно остаются только на жернове:

* `redstone.json`, `blue_dye.json` … `yellow_dye.json` (13 + redstone) —
  несколько ингредиентов; Create `milling` принимает только один
  (`ProcessingRecipe.validate`, максимум один item-ингредиент).
* `powder/amethyst.json`, `diamond.json`, `emerald.json`, `lapis_lazuli.json`,
  `opal.json`, `ruby.json`, `sapphire.json`, `topaz.json` — `gem/<x>` ИЛИ
  `ore/<x>` (массив из двух).

#### Прочее

Для порошков также есть парные рецепты `create:crushing` — Create-дробилка
даёт тот же порошок (`data/tfc_aeronautics/recipe/crushing/<id>_powder.json`,
как и для листов/двойных_листов/стержней — см. раздел про tight sheet и
metal powder).

### Температура и плавка

В датапаках `data/tfc_aeronautics/tfc/item_heat/<id>_powder.json` лежат
характеристики нагрева:

* `heat_capacity` — сколько тепла нужно, чтобы довести порошок до точки
  перехода.
* `forging_temperature` — минимальная температура, при которой порошок можно
  ковать.
* `welding_temperature` — минимальная температура для сварки.

Рецепты `tfc:heating` (`.../recipe/heating/<id>_powder.json`) описывают, что
получается из порошка при полном переплавлении: 100 мB (`amount: 100`)
соответствующего жидкого металла.

### Поведение в инвентаре

`MetalPowderItem` ничего не делает сам. При попадании в нагревающееся
устройство (TFC-печь, наш `Heater`) TFC через `HeatCapability` начнёт вести
учёт температуры, а при достижении порога — выполнит heating-рецепт.

---

## 3. Штамп-пресс (Stamping Press)

Это кинетическая машина, которая автоматизирует TFC-работу наковальни:
сбрасывает нагретый предмет, проверяет, что выполняется TFC-рецепт наковальни,
и выдаёт результат. По сути — «наковальня, которую можно подключить к
кинетической сети Create».

### Регистрация

* Блок: `StampingPressBlock extends HorizontalKineticBlock implements IBE<StampingPressBlockEntity>, IWrenchable`.
* BlockEntity: `StampingPressBlockEntity extends KineticBlockEntity implements PressingBehaviourSpecifics`.
* Имя: `tfc_aeronautics:stamping_press`.
* Кинетическая нагрузка: `8.0 SU` (как у Create `mechanical_press`).
* Стресс-импакт регистрируется в `RegisterEvent` внутри `StampingPressRegistration#register`.

### Форма и размещение

* `VoxelShape` — `AllShapes.MECHANICAL_PROCESSOR_SHAPE`. Для игрока
  возвращается `AllShapes.CASING_14PX.get(DOWN)` — это позволяет избежать
  «застревания» внутри блока.
* `canSurvive` запрещает установку над `BasinBlock` (башенкой Create).
* `getRotationAxis` — горизонтальная ось, совпадает с `HORIZONTAL_FACING`.
* `hasShaftTowards` — только от горизонтальной грани, в которую смотрит блок.
* `getStateForPlacement` — ориентирует блок «лицом туда, куда смотрит игрок».

### Текстуры: один атлас

Все 10 текстур пресса (5 граней корпуса + shaft + 4 грани головы) лежат не
отдельными файлами, а одной картинкой:
`assets/tfc_aeronautics/textures/stamping_press/atlas.png` (64×64, 10 плиток
по сетке 16). Каждая плитка выдержана в масштабе «1 тексель = 1/16 блока»:
размер текстуры точно совпадает с размером её грани в модели, поэтому
`uv: [0,0,16,16]` даёт пиксель-в-тексель без искажений.

Чтобы из одного PNG получились десять спрайтов, в
`assets/minecraft/atlases/blocks.json` добавлен source типа
`minecraft:unstitch`: он режет большую картинку на прямоугольники и
регистрирует их в ванильном block-атласе под теми же id
(`tfc_aeronautics:block/stamping_press_north` и т.д.), которые уже стоят в
моделях. Поэтому `models/block/stamping_press*.json` не менялись.

Дескриптор атласа лежит в namespace `minecraft` — так делают Create, TFC и
сам NeoForge: файлы `atlases/blocks.json` **мерджатся** (source'ы всех паков
конкатенируются), а не заменяют друг друга.

Детали, которые важно не сломать:

* **Каждая плитка — отдельный спрайт со своим мип-чейном.** Если бы все 10
  плиток были одним спрайтом, мип-уровни смешивали бы соседние плитки и на
  расстоянии пресс «серел» бы.
* **`particle` обязан быть отдельным спрайтом.** `TerrainParticle` берёт
  `getParticleIcon(state)` и рисует **случайную четвертинку** этого спрайта.
  Если бы particle был всем атласом, в частицах разрушения был бы мусор из
  чужих плиток. Сейчас particle — спрайт `north` (16×12), как и раньше.
* **Лист не должен лежать в `textures/block/` или `textures/item/`** — иначе
  ванильный source типа `directory` сделает из него лишний спрайт.
* **Исходники обязаны быть убраны из `textures/block/`** — иначе те же id
  зарегистрируются дважды, и какой из них победит, зависит от приоритета
  паков.

### Поведение

Блок-энтити реализует `PressingBehaviourSpecifics` — тот же интерфейс, что
использует Create Mechanical Press. Create сам вызывает эти методы,
когда кинетика работает.

* `addBehaviours` — добавляет `PressingBehaviour` (анимация бойка) и
  `FilteringBehaviour` (слот фильтра).
* `tryProcessInBasin` возвращает `false` — пресс не вставляет результат в
  башенку, как обычный Create-пресс. Выход — отдельный `ItemEntity`.
* `canProcessInBulk` возвращает `false` — единичная обработка, типичная для
  Create `mechanical_press`.
* `getKineticSpeed()` — возвращает `getSpeed()` текущего блока.

### Алгоритм поиска рецепта (`findMatchingRecipe`)

1. Если фильтр пуст (`filtering.getFilter().isEmpty()`) — рецепта нет, предмет
   просто проезжает под прессом. Фильтр — это и есть «задание» прессу.
2. Получить `IHeat` предмета. Если нагрева нет или `canWork() == false`
   (предмет не нагрет до своей ковочной температуры) — рецепта нет.
3. Загрузить подходящие `AnvilRecipe` через
   `AnvilRecipe.getAll(level, input, MAX_TIER)`, где `MAX_TIER = Integer.MAX_VALUE`.
   Тир обязателен: `getAll` отбрасывает рецепты с `minTier > tier`, а у всех
   металлических рецептов `minTier = metal.tier()` (медь = 1, бронза = 2 …).
   С тиром `0` не проходил ни один металлический рецепт, и пресс молчал.
4. Из всех подходящих оставить первый, чей результат проходит
   `filtering.test(...)`.

Результат собирается в `assemble(recipe, input)`: рецепт применяется к стеку из
одного предмета, а затем на выход переносится температура входа
(`setTemperatureIfWarmer`) — так же, как это делает `AnvilBlockEntity`.

### Обработка в мире (`tryProcessInWorld`)

Create зовёт этот метод, когда `ItemEntity` оказался над блоком во время
удара. Алгоритм:

1. Проверить фильтр (если пустой — ничего).
2. Найти рецепт через `findRecipe`.
3. Уменьшить стек `ItemEntity` на 1, остаток выбросить обратно.
4. Собрать результат одним вызовом `recipe.assemble(inv, registries)`.
5. Скопировать температуру с входа на выход через `HeatCapability`.
6. Заспавнить `ItemEntity` с результатом и частицами.

### Обработка на ленте (`tryProcessOnBelt`)

То же самое, только вход приходит через `TransportedItemStack` от Create-ленты.
Результат кладётся в `outputList` — Create сам создаст `ItemEntity` или
передаст дальше по ленте.

### Анимация

В `StampingPressRenderer`:

* Над блоком рисуется стандартный `KineticBlockEntityRenderer` с валом.
* Дополнительно загружается `AllPartialModels.MECHANICAL_PRESS_HEAD`,
  поворачивается по `HORIZONTAL_FACING`, и его вертикальное смещение берётся
  из `PressingBehaviour.getRenderedHeadOffset(partialTicks) * headOffset`.
  То есть боёк буквально опускается при ударе.
* Если клиент поддерживает Flywheel (`VisualizationManager.supportsVisualization`),
  то возврат из render сразу — модели рисует Flywheel-визуализация.

### Фильтр

`FilteringBehaviour` рендерит слот-фильтр на двух горизонтальных гранях,
перпендикулярных оси вала (см. `StampingPressFilterSlot#isSideActive`):
это `HORIZONTAL_FACING.getClockWise()` и `getCounterClockWise()`. Задняя
грань (противоположная `HORIZONTAL_FACING`) теперь не активна — раньше
фильтр стоял именно там и перекрывал свободный торец блока. Теперь
игрок может поставить/забрать фильтр с любого из двух боков.

`FilteringBehaviour.forRecipes()` — это значит, что слот работает в режиме
recipe-filter (как у Create-механизмов), а не tag-filter.

### Рендер фильтра: две особенности

Стандартный Create рисует рамку value-box только на той грани, куда смотрит
игрок. Чтобы рамки висели на обеих перпендикулярных гранях постоянно,
`StampingPressFrameTickHandler` на `ClientTickEvent.Post` обходит загруженные
блок-энтити и вызывает `Outliner.getInstance().showOutline(key, box)` с
отдельным ключом на каждую сторону. Сам предмет фильтра при этом рисует
`FilteringRenderer.renderOnBlockEntity` из BER — он уже умеет обходить все
шесть направлений для `Sided`-трансформа.

Две вещи, на которых это ломалось:

* **Позиция слота.** Смещение `Sided`-трансформа используется и для
  hit-теста, и для рендера. Модель пресса — глухая оболочка без выемки под
  слот, поэтому стандартные для Create 15.5 вокселя (полвокселя *внутрь*
  грани) прятали и рамку, и предмет, хотя правый клик продолжал работать.
  `StampingPressFilterSlot#getLocalOffset` выносит слот на `voxelSpace(8, 8,
  16.5f)` — полвокселя *наружу*; рамка рисуется на полвокселя обратно к
  блоку и садится вровень с гранью.
* **Flywheel глушит ванильный BER.** `SimpleBlockEntityVisualizer.Builder` по
  умолчанию отключает `BlockEntityRenderer`, как только у блок-энтити есть
  визуал. Create от этого явно отказывается, и `StampingPressClientRegistration`
  теперь тоже — через `.neverSkipVanillaRender()`. Без этого
  `StampingPressRenderer` не вызывался вовсе, и предмет фильтра не рисовался
  (рамка при этом оставалась видна, потому что её рисует Outliner в обход BER).

### Фильтр в режиме "press and copy"

После успешного удара `HotAware`-аналогии нет — пресс не блокирует изъятие
сам. Но фильтр — это и есть способ «задания»: какой предмет является
результатом, то и нужно положить в фильтр.

### Что ещё нужно сделать

В ROADMAP отмечены открытые пункты по прессу:

* вынести фильтр на перпендикулярную грань (сделано)
* добавить звук скрипа вала
* добавить звук удара наковальни
* заменить Createpress-модель на TFC-флавированную
* валидировать рендер шахты и бойка

---

## 4. Нагреватель (Heater)

Главный блок мода. Принимает предмет, нагревает его, выдаёт результат (жидкий
металл во встроенный бак либо готовый предмет). Поддерживает топливо,
кузнечные мехи TFC и вентиляторы Create, имеет регулируемый максимум
температуры.

### Регистрация

* Блок: `HeaterBlock extends Block implements IBE<HeaterBlockEntity>, IWrenchable`.
* BlockEntity: `HeaterBlockEntity extends SmartBlockEntity implements IBellowsConsumer`.
* BlockState: `LIT` + `HORIZONTAL_FACING`.
* Свет: `getLightEmission` = 14, когда `LIT == true`.
* Аналоговый сигнал (редстоун): 15 при горении, иначе 0.

### Инвентарь

Внутри `ItemStackHandler(2)`:

| Слот | Имя | Назначение | Лимит |
|------|-----|------------|-------|
| 0 | `SLOT_ITEM` | Нагреваемая вещь. Принимает только предмет с `HeatCapability`. | 1 |
| 1 | `SLOT_FUEL` | Топливо. Принимает только предмет, для которого `Fuel.get(stack) != null` (т.е. TFC-топливо). | 64 |

При замене предмета в слоте 0 инвалидируется кеш heating-рецепта.

### Бак

Внутренний `FluidTank(TANK_CAPACITY = 2000 мB)` для расплавленного металла.
Переопределён `fill`:

* Если в баке уже есть флюид *другого типа* — вставка отклоняется. Металлы не
  смешиваются.
* Если новой порции не хватает места — принимается только то, что влезло.
  Остаток молча отбрасывается. Это сделано сознательно: входной предмет уже
  расплавился, его нужно убрать в любом случае.

### Капасити (Capabilities)

В `HeaterCapabilities.register` (через `RegisterCapabilitiesEvent`):

* `Capabilities.ItemHandler.BLOCK` → `HotAwareItemHandler`. Это обёртка над
  основным `ItemStackHandler`, она запрещает извлечение из слота 0, пока
  предмет не достиг уставки `maxTemperature`.
* `Capabilities.FluidHandler.BLOCK` → возвращается только если `ctx ==
  Direction.DOWN`, иначе `null`. То есть расплавленный металл можно выкачать
  только трубой/ведром снизу.

Это означает, что в любую грань можно подключить Create chute, Create funnel,
Minecart hopper, руку-манипулятор — все они будут работать через этот общий
`IItemHandler`.

### Температурный режим

Внутри блока поддерживаются четыре величины:

* `temperature` — текущая температура устройства (°C).
* `burnTemperature` — целевая температура горения, берётся из `Fuel.get(stack).temperature()`.
* `burnTicks` — сколько тиков осталось гореть.
* `airTicks` — «воздушный заряд» от мехов и вентиляторов (см. ниже).
* `maxTemperature` — уставка, регулируемая игроком через кран (см. ниже).

Каждый тик (только серверная сторона):

1. **Сканирование воздуха.** `scanForAirSources` обходит все 6 направлений, и
   если в одной из клеток стоит `EncasedFanBlockEntity` (Create) и поток
   воздуха направлен в нагреватель — вызывается `intakeAir(level, ..., rpm)`.
2. **Декремент таймеров.** `burnTicks` уменьшается на 1, либо на 2, если есть
   `airTicks > 0` или идёт дождь над блоком (дождь гасит огонь).
   `airTicks` уменьшается на 1.
3. **Повторная загрузка топлива.** Если `burnTicks <= 0` — пытаемся
   сжечь ещё один предмет из слота 1 (`consumeFuel`). Не получилось —
   `burnTemperature = 0`.
4. **Дрейф `temperature`.** Целевая температура — минимум `burnTemperature` и
   `maxTemperature`. Дальше `HeatCapability.adjustDeviceTemp` подтягивает
   `temperature` к цели, учитывая `airTicks` (мехи ускоряют разогрев).
   Жёсткий потолок: `MAX_TEMP + 200` (см. ниже).
5. **Нагрев предмета.** Если в слоте 0 есть предмет с `HeatCapability`, и
   `temperature > 0`, то `HeatCapability.addTemp(heat, temperature)` —
   ежесекундный прирост тепла в сам предмет.
6. **Heating-рецепт.** Когда предмет нагрет до нужного диапазона, TFC
   `HeatingRecipe` отдаёт жидкость и/или новый предмет. Жидкость
   заливается в `tank`, предмет заменяет собой стек в слоте 0.
7. **Синхронизация `LIT`.** При смене `LIT` вызывается
   `level.setBlock(..., UPDATE_ALL)`, что включает свет и текстуру.
8. **Частицы.** Если `burnTicks > 0`, каждые 3 тика отправляются частицы
   `FLAME` и `SMOKE` на верхнюю грань.

Шаги 5 и 6 учитывают `Config.HEATER_SPEED_MULTIPLIER.get()` (ключ
`heaterSpeedMultiplier` в [конфигурации](#1-конфигурация)). Значение `1.0` —
как сейчас; больше — быстрее (через `modifier` TFC'овского `addTemp`),
меньше (включая `0.0`) — медленнее. При `multiplier <= 0` шаг 6 в обход
TFC'овской физики вызывает `IHeat.setTemperature(maxTemperature)` — предмету
и блоку сверху мгновенно назначается температура с боковой ручки печи;
если у предмета есть рецепт при этой температуре, шаг 7 ниже его преобразует.
Поле `temperature` самого блока не масштабируется — оно по-прежнему отражает
физическую температуру устройства и сохраняется в NBT.

### Максимальная температура (max-temperature knob)

`HeaterValueBehaviour extends ScrollValueBehaviour` — стандартная Create-ручка
с UI-доской.

* `INTERVAL = 50 °C`. Доска содержит 32 слота (`max / INTERVAL` = 1600 / 50).
* Диапазон: 0..`MAX_TEMP` (`Heat.maxVisibleTemperature()`).
* Формат: «<число> °C».
* Колбэк: `HeaterBlockEntity::setMaxTemperature`, который зеркалит значение в
  приватное поле через `Mth.clamp`.

`HeaterValueBoxTransform` позиционирует кнопку на грани, совпадающей с
`HORIZONTAL_FACING`. То есть повернуть нагреватель вручную (через wrench)
можно, и кнопка переедет на новую грань.

### Обмен с инвентарём без GUI

В `HeaterBlock#useItemOn` и `useWithoutItem`:

* ПКМ по грани → вставляется 1 единица предмета из руки в подходящий слот.
* Shift + ПКМ → извлекается 1 единица из слота 0 (если предмет догрелся до
  `maxTemperature`).
* Извлечь топливо из слота 1 нельзя.

При разрушении блока `onRemove` сбрасывает оба слота в мир через
`Containers.dropItemStack`.

### Приём воздуха от мехов (TFC) и вентиляторов (Create)

`IBellowsConsumer` — стандартный TFC-интерфейс. TFC сам зовёт
`intakeAir(level, pos, state, amount)`, когда мехи направлены на нагреватель.

В `scanForAirSources` мы дополнительно обходим соседей и ищем
`EncasedFanBlockEntity`. Валидным считается поток, который «дует» именно в
нагреватель (направление воздуха вентилятора противоположно нашему
направлению к вентилятору). Количество воздуха — `Math.min(200, Mth.floor(rpm))`.

### Кинетика и вода

* Блок не кинетический — это `Block`, не `KineticBlock`. То есть подключать
  валы к нему нельзя.
* Дождь гасит огонь (см. выше: `burnTicks` декрементируется на 2 при дожде).
* Вода не тушит (тушением занималась бы TFC-логика, но мы не делаем её явно).
* Температура не связана с горением TFC: дровами/углём в TFC-печи,
  нагреватель — самодостаточное устройство.

### Ограничения

* Входной предмет обрабатывается поштучно (лимит слота 0 = 1).
* Если рецепт требует больше жидкости, чем влезет в бак — лишняя жидкость
  теряется. Это компромисс: проще, чем делать очередь/задержку.
* Один нагреватель — один расплавленный металл. Сменить металл можно только
  после полного опустошения бака.

### Рендер

Своего блок-энтити-рендерера нет: обе визуальные формы задаёт
`blockstates/heater.json`, который ссылается на модели Create blaze burner —
`create:block/blaze_burner/block` при `LIT == false` и
`create:block/blaze_burner/block_with_fire` при `LIT == true`. Огонь во второй
модели — ванильная анимированная текстура `block/campfire_fire`, поэтому
анимация не требует кода. Предмет наследует пустую жаровню
(`models/item/heater.json` → `create:block/blaze_burner/block`).
Никаких звуков пока нет.

### Получение

Верстак, shaped-рецепт `data/tfc_aeronautics/recipe/crafting/heater.json`:

```
 C     C — create:andesite_casing
STS    S — лист чугуна, тег c:sheets/cast_iron (→ tfc:metal/sheet/cast_iron)
 M     T — create:fluid_tank
       M — create:precision_mechanism
```

Выход — 1 шт. Тег `c:sheets/cast_iron` объявлен самим TFC, свой shadow не нужен.

---

## 5. Спут Create + TFC литьё

Чтобы TFC-формовка работала в автоматических линиях Create, мы регистрируем
кастомное `BlockSpoutingBehaviour` для блок-энтити TFC `mold_table`.

### Точка подключения

`SpoutCompat.onCommonSetup` (подписан на `FMLCommonSetupEvent`):

```java
BlockSpoutingBehaviour.BY_BLOCK_ENTITY.register(
    TFCBlockEntities.MOLD_TABLE.get(),
    SpoutCastingBehavior.INSTANCE
);
```

Регистрация именно в `enqueueWork`, потому что и TFC-реестр
`TFCBlockEntities`, и реестр Create-интерфейса должны быть живы.

### Поведение (`SpoutCastingBehavior#fillBlock`)

Спут заливает расплавленный металл из своего бака в форму, которая лежит на
mold_table под ним. **Не** выполняет `recipe.assemble` и **не** кладёт cast-предмет
в `OUTPUT_SLOT` — спут работает как «насос жидкости в mold», а cast-извлечение
остаётся отдельной задачей (см. «Известные ограничения» ниже).

Create вызывает `fillBlock` каждый тик, пока спут активен. Наш обработчик:

1. Получить блок-энтити по позиции. Не TFC `mold_table` → возврат 0.
2. Если `moldTable.getOutputStack()` не пуст → возврат 0 (форма уже залита).
3. Если `moldStack.isEmpty()` → возврат 0 (нет模具).
4. Получить `IMold` через `IMold.get(moldStack)`. Не форма → 0.
5. Загрузить `CastingRecipe.get(mold)` — это TFC рецепт литья, привязанный к
   типу формы. Не нашлось → 0.
6. `amount = recipe.getFluidIngredient().amount()` — сколько мB нужно всего
   (100 для инготной формы, 200 для двойной, и т.д.).
7. Если `availableFluid` не подходит под рецепт → 0.
8. `existing = mold.getFluidInTank(0)`, `currentAmount = existing.getAmount()`,
   `remaining = amount - currentAmount`.
9. `remaining <= 0` → форма уже заполнена, возврат 0.
10. Если `currentAmount > 0` и `existing.getFluid() != availableFluid.getFluid()` →
    разные металлы, возврат 0 (форма проедет мимо).
11. `drainable = min(remaining, availableFluid.getAmount())`. Если `drainable <= 0`
    → в спуте пусто, возврат 0.
12. `simulate == true` → сразу возвращаем `drainable`. Create вызывает метод дважды:
    сначала simulate, потом «по-настоящему», поэтому в simulate ничего не портим.
13. `mold.fill(new FluidStack(fluid, drainable), EXECUTE)` — заливаем в форму
    через стандартный `IFluidHandlerItem.fill`. Если фактически влилось меньше
    (защита IFluidHandler'а от переполнения) — возвращаем сколько влилось.
14. `moldTable.markForSync()` — синхронизируем с клиентом.
15. Возвращаем фактически влитый объём — Create затем сам забирает столько же
    мB из своего бака.

### Сценарии (на примере медной инготной формы, amount = 100 mB)

| # | Сценарий | Результат |
|---|----------|-----------|
| 1 | пустой mold + ≥100 mB меди в спуте | mold = 100 mB, едет дальше |
| 2 | mold полный (≥100 mB) | проходит без изменений |
| 3 | mold с железом + спут с медью | проходит (разные металлы) |
| 4 | mold 30 mB меди + спут 60 mB меди | доливаем 60 → mold = 90 mB, едет дальше |
| 5 | mold 50 mB меди + спут 100 mB меди | доливаем 50 → mold = 100 mB, едет дальше |

### Ограничения

* Спут работает только сверху над mold_table, никаких других позиций.
* Не работает для форм-«пустышек» без mold (см. пункт 3 выше).
* Если в mold_table уже что-то в `OUTPUT_SLOT` — спут не сольёт (см. пункт 2).
* Спут **не** производит cast-предмет и **не** опустошает форму — форма продолжает
  движение по belt'у с металлом внутри. Cast-извлечение остаётся отдельной задачей
  (например, отдельная станция, либо `recipe.assemble(mold)` через инвентарь/правый
  клик). См. планы/spout-casting.md «Известные ограничения».
* Не реализован mixin в `SpoutBlockEntity.whenItemHeld` для поддержки «wait in place»,
  если в спуте не хватает металла для полной доливки — в этом случае спут доливает
  сколько есть и форма уезжает дальше с частичным заполнением (см. сценарий 4).
  Для дозаливки пользователь строит возвратный belt-контур.

### Аналогия

Это точная копия паттерна, который сам Create использует в
`com.simibubi.create.compat.tconstruct.SpoutCasting`. Только у нас — TFC, и мы
**не** вызываем сборку cast-предмета внутри спута.

---

## Принципы

* **Кинетика через Create.** Все машины используют стандартные `KineticBlockEntity`
  и `ValueSettingsBehaviour`.
* **Data-driven.** Нагрев, формовка, сплавы — всё в JSON-датапаках. В Java
  только регистрация и поведение машин.
* **Клиент отдельно.** `src/client/java/...` для рендера и `IClientFluidTypeExtensions`.

---

## 6. Тонкие листы (Tight sheet)

«Тонкий лист» — это промежуточный продукт между слитком и обычным
TFC-листом: одна единица `metal/tight_sheet/<металл>` содержит 100 мB
металла (вдвое меньше, чем стандартный `tfc:metal/sheet/<металл>`).
Используется там, где нужен тонкий, плотно прокатанный металл —
например, для обшивки воздушных шаров и герметичных корпусов.

### Варианты

* `tfc_aeronautics:metal/tight_sheet/copper`
* `tfc_aeronautics:metal/tight_sheet/brass`
* `tfc_aeronautics:metal/tight_sheet/wrought_iron`
* `tfc_aeronautics:metal/tight_sheet/steel`

Регистрируются через `TightSheetRegistration.TIGHT_SHEETS` — `Map`,
построенный из enum-класса `TightSheet` через `Helpers.mapOf(...)`.
Каждая запись enum-а несёт `id`, `meltTemperature` и ленивый `Supplier`
на выходной жидкий металл из `TFCFluids.METALS.get(Metal.X)`.

### Получение

Два пути, оба data-driven:

1. **Create-пресс.** `data/create/recipe/pressing/tight_sheet_<metal>.json`
   превращает слиток из тега `c:ingots/<metal>` в наш тонкий лист. Этот
   рецепт работает на стандартном Create `Mechanical Press`.
   Исключение — латунь: апстрим `create:pressing/brass_ingot` шэдоуится
   через override (`data/create/recipe/pressing/brass_ingot.json`) на
   `tfc_aeronautics:metal/tight_sheet/brass`; recipe-id сохраняется, но
   отдельный файл `tight_sheet_brass.json` не создаётся (см. §19).
2. **Наковальня TFC.** `data/tfc_aeronautics/recipe/anvil/tight_sheet_<metal>.json`
   — `tfc:anvil`-рецепт «один слиток → один тонкий лист», правила
   `hit_last`, `hit_second_last`, `hit_third_last` (как у обычного
   TFC-листа), тиры 1/2/3/4 для меди/латуни/железа/стали. Для латуни
   `apply_bonus: true` (прецедент `wrench_head_brass.json` — тоже латунь
   tier 2).

### Нагрев

* `data/tfc_aeronautics/tfc/item_heat/<metal>_tight_sheet.json` —
  задаёт `heat_capacity: 9.6`, температуры ковки и сварки (≈60 % и
  ≈80 % от температуры плавления).
* `data/tfc_aeronautics/recipe/heating/<metal>_tight_sheet.json` —
  `tfc:heating`-рецепт: тонкий лист → 100 мB соответствующего жидкого
  металла (`tfc:metal/<metal>`) при температуре плавления.
* Tight_sheet'ы **не** входят в common-тег `c:sheets/<metal>`:
  TFC ванильный heating-рецепт `tfc/recipe/heating/metal/sheet/<metal>.json`
  использует тот же тег и возвращает 200 мB (стандартный TFC-лист). Если
  добавить tight_sheet в `c:sheets/<metal>`, оба рецепта совпадут и TFC
  ванильный выиграет (200 мB вместо 100 мB). Вместо этого для каждого
  металла создаётся проектный umbrella-тег
  `data/tfc_aeronautics/tags/item/sheets/<metal>.json`, который
  собирает все латунные листы (включая tight_sheet) для нужд мода —
  например, `tfc_aeronautics:sheets/brass` =
  `create:brass_sheet` + `tfc:metal/sheet/brass` +
  `tfc_aeronautics:metal/tight_sheet/brass`.

### Регистрация

`TightSheetRegistration.register(modEventBus)` вызывается в
`Aeronautics#Aeronautics`. Листы попадают в общий креатив-таб через
`TightSheetRegistration.TIGHT_SHEETS.values().forEach(s -> output.accept(s.get()))`.

### Текстуры

`textures/item/metal/tight_sheet/<metal>.png` — 16×16, с тонкими
горизонтальными «полосами прокатки», отличающими плотный тонкий лист
от более «рваного» стандартного TFC-листа. Текстуры сгенерированы
скриптом в `/tmp/gen_tight_sheet_textures.py` (PIL) и при необходимости
перегенерируются тем же скриптом.

---

## 7. Урон от вращающегося вала

Голый вращающийся вал или шестерня Create наносят урон всему живому, что их
касается. Урон растёт линейно с оборотами; закрытая корпусом передача
безопасна. Смысл — вернуть кинетике ощущение опасного механизма, как этого
требует TFC, и дать корпусам практическую ценность помимо декоративной.

### Что опасно, а что нет

Проверка одна: `state.getBlock() instanceof AbstractShaftBlock`. В иерархии
Create этот класс покрывает ровно «голые» передачи, а все закрытые варианты
живут на соседней ветке (`AbstractEncasedShaftBlock` / `EncasedCogwheelBlock`).

| Опасно | Безопасно |
|--------|-----------|
| `create:shaft` | `create:andesite_encased_shaft`, `create:brass_encased_shaft` |
| `create:cogwheel`, `create:large_cogwheel` | `create:andesite_encased_cogwheel`, `create:brass_encased_cogwheel` (и large-версии) |
| вал под паровым двигателем (`PoweredShaftBlock`) | `create:gearshift`, `create:girder_encased_shaft` |

То есть чтобы обезопасить передачу, достаточно ПКМ-нуть по ней андезитовым
или латунным корпусом. Отдельного списка блоков в коде нет — защита следует
из иерархии классов Create, поэтому новые закрытые передачи в будущих версиях
Create автоматически окажутся безопасными.

### Кривая урона

| RPM | Урон без брони |
|-----|----------------|
| 128 | 0.0 |
| 160 | 1.7 |
| 192 | 3.3 |
| 224 | 5.0 |
| **256** | **6.67** |
| 320 | 10.0 |

Формула: `(rpm − startRpm) / (lethalRpm − startRpm) × lethalDamage × multiplier`.
Верхней границы нет — выше 256 RPM урон продолжает расти линейно.

Тип урона `tfc_aeronautics:shaft` **не** входит в `minecraft:bypasses_armor`,
поэтому броня урон снижает штатно. `scaling: never` выбран сознательно, чтобы
пороги в RPM означали одно и то же на любой сложности.

Частоту ударов ограничивают штатные кадры неуязвимости: собственного кулдауна
нет, повторный удар возможен не чаще раза в 10 тиков. На практике отбрасывание
обычно разрывает контакт раньше.

### Обратная связь

* **Отбрасывание** — импульс от центра блока, спроецированный на плоскость,
  перпендикулярную оси вращения вала. Горизонтальный вал подкидывает вверх или
  вбок, вертикальный — отшвыривает по горизонтали. Сила: `shaftKnockbackBase +
  (rpm − startRpm) × shaftKnockbackPerRpm`. Обязателен `hurtMarked = true`,
  иначе импульс не доедет до клиента.
* **Звук** — `AllSoundEvents.CRUSHING_1` (хруст дробилки Create), тон растёт
  с оборотами. Отключается через `shaftSoundVolume = 0.0`.

### Сообщение о смерти

`death.attack.tfc_aeronautics.shaft` — «`<Игрок>` намотался(ась) на вал».
Тип урона объявлен вручную в
`src/main/resources/data/tfc_aeronautics/damage_type/shaft.json` (датагена в
проекте нет, все data-файлы пишутся руками) и продублирован ключом
`ResourceKey<DamageType>` в `AeronauticsDamageTypes`.

### Точка подключения

Create подключён как `compileOnly` и миксинов в проекте нет, поэтому
переопределить `Block#entityInside` у классов Create невозможно. Вместо этого
`ShaftDamageHandler` слушает `EntityTickEvent.Post` на GAME-шине и на серверной
стороне перебирает клетки, пересекающиеся с хитбоксом существа (для игрока это
~8 клеток). Касание проверяется по реальной форме блока — стойка 5..11 px у
вала, диск со стойкой у шестерни, — а не по границам клетки: хитбокс раздувается
на 0.05 и пересекается с `state.getShape(...)` через `Shapes.joinIsNotEmpty`.
За тик срабатывает максимум один вал.

### Ограничения

* Валы в составе контрапции — не блоки мира, в скан не попадают.
* Перегруженная сеть и пауза дают `getSpeed() == 0`, урона нет.
* Креатив, спектатор и `isInvulnerable()` — ранний выход.
* Вал в металлической балке (`girder_encased_shaft`) считается закрытым,
  хотя визуально вал виден: балка трактуется как обшивка.

---

## 8. Корпуса Create из брёвен TFC

Стандартные рецепты Create используют тег `c:stripped_logs`, в который
обрубленные брёвна TFC не входят. Мод добавляет собственный тег
`tfc_aeronautics:stripped_logs` со всеми 20 вариантами
`tfc:wood/stripped_log/<порода>` и три рецепта `create:item_application`:

| Основа | Наносимый материал | Результат |
|--------|---------------------|-----------|
| Обрубленное бревно TFC | `tfc_aeronautics:composite` | `create:andesite_casing` |
| Обрубленное бревно TFC | `c:ingots/brass` | `create:brass_casing` |
| Обрубленное бревно TFC | `c:ingots/copper` | `create:copper_casing` |

Латунь и медь принимаются через общие теги слитков, поэтому используются
соответствующие TFC-слитки. Обычные брёвна и блоки
`tfc:wood/stripped_wood/<порода>` намеренно не включены: рецепт действует
только на обрубленные брёвна.

### Массовый крафт корпусов (shapeless)

Помимо поштучных `create:item_application`, мод даёт обычный верстачный
крафт из **тонких листов**: 1 лист + N брёвен → N корпусов, N = 1..8.

| Лист | Расходник | Результат |
|------|-----------|-----------|
| `tfc_aeronautics:metal/tight_sheet/brass` | N × `#tfc_aeronautics:stripped_logs` | N × `create:brass_casing` |
| `tfc_aeronautics:metal/tight_sheet/copper` | N × `#tfc_aeronautics:stripped_logs` | N × `create:copper_casing` |
| `tfc_aeronautics:metal/tight_sheet/wrought_iron` | N × `#tfc_aeronautics:stripped_logs` | N × `create:andesite_casing` |
| `tfc_aeronautics:metal/tight_sheet/steel` | N × `create:brass_casing` | N × `create:railway_casing` |

Рецепты — shapeless, генерируются скриптом
`generate/generate_casing_recipes.py` в datagen-каталог
`src/generated/resources/data/tfc_aeronautics/recipe/crafting/casing/<вариант>_<N>.json`
(`brass_casing_1.json` … `brass_casing_8.json` и т.д. по каждому варианту).
Каталог `src/generated/resources/` в git не входит и перегенерируется
автоматически (gradle-задача `generateResources` → `python3
generate/generate.py`); вручную — `python3 generate/generate.py --only casing`.

**Почему восемь рецептов, а не один с диапазоном.** В Minecraft 1.21.1 нет
count-диапазонов в рецептах: у `Ingredient` нет поля `count` вовсе, а
`result.count` в `ShapelessRecipe` — обычное целое число. «1-8 → 1-8» одним
JSON не выразить. Восемь отдельных shapeless-рецептов дают точный эффект:
`ShapelessRecipe.matches()` требует, чтобы число занятых слотов сетки
**точно** совпало с числом ингредиентов, поэтому рецепт с N брёвнами
срабатывает только при N+1 заполненных слотах. Потолок N = 8 — это 1 лист
+ 8 брёвен, то есть полная сетка 3×3 (больше 9 ингредиентов
`ShapelessRecipe` не принимает).

**Нюанс UX.** Расходник нужно раскладывать по **разным** слотам: стопка из
8 брёвен в одном слоте считается одним занятым слотом, и такая сетка
сматчится с рецептом на N = 1 — получится один корпус, а остальные 7 брёвен
останутся в сетке.

Старые пути `create:item_application` (1 бревно + 1 слиток/composite → 1
корпус) остаются и работают параллельно — в том числе для `railway_casing`
(`create:brass_casing` + `tfc_aeronautics:metal/tight_sheet/steel`).

**Про уведомления.** В рецептах проставлено `show_notification: false`, но
в 1.21.1 это поле есть только у `minecraft:crafting_shaped`; кодек
`ShapelessRecipe` его не читает, поэтому подсказка «рецепт открыт» будет
показываться и для shapeless-вариантов (один раз на каждый рецепт). Ключ
оставлен для единообразия с остальными рецептами мода, на загрузку он не
влияет.

---

## 9. Фреймворк атмосферных структур

Пакет `ru.tfc_aeronautics.worldgen` предоставляет абстракции для регистрации
структур с «нетипичными механиками» — пост-генерационными эффектами
(выпадение специфического лута, спавн НИП, расстановка блоков вокруг), а
также фильтрацией по TFC-климату. Это **скаффолд**: конкретных структур
пока нет, только API и datapack-папки.

### Регистрация

Сами структуры в 1.21.1 — **датапак-реестр** (`Registries.STRUCTURE` динамический),
поэтому в коде регистрируются только статические подреестры:

* `StructureType` — тип кодека. `tfc_aeronautics:atmospheric` для общего фреймворка,
  плюс отдельные типы под конкретные структуры (например,
  `tfc_aeronautics:ancient_graveyard`).
* `StructurePieceType` — фабрика куска. Нужна каждой не-джигсоу структуре.
* `StructureProcessorType` — фабрика процессора блоков.

Сами объекты структур описываются только в JSON:

```json
{
  "type": "tfc_aeronautics:atmospheric",
  "biomes": "#tfc:has_structure/example",
  "step": "surface_structures",
  "terrain_adaptation": "beard_thin",
  "atmosphere": {
    "climate": { "min_temperature": 10.0, "max_temperature": 25.0 },
    "effects": ["spawn_pilots", "mark_landing_pad"]
  }
}
```

Или, если нужны конкретные биомы прямо в структуре:

```java
new StructureSettings(
    Optional.empty(),
    TerrainAdjustment.BEARD_THIN,
    context.lookup(Registries.BIOME).getOrThrow(TagKey.create(Registries.BIOME,
        ResourceLocation.fromNamespaceAndPath("tfc", "has_structure/example")))
)
```

### `AtmosphereSpec`

Запись из двух опциональных частей:

```java
public record AtmosphereSpec(
    Optional<ClimateBounds> climateBounds,  // границы температуры/осадков
    List<String> effectIds                  // кодовые эффекты, выполняемые
                                            // после генерации структуры
) { ... }
```

* `ClimateBounds` — `min/max_temperature` и `min/max_rainfall` в JSON.
  Без TFC-интеграции матчер — `NOOP` (всегда принимает).
  Для реального климат-фильтра нужен `AtmosphereSpec.Resolver`,
  устанавливаемый через `AtmosphereSpec.installResolver(resolver)`
  в момент старт-инициализации (например, в `FMLCommonSetupEvent`).
* `effectIds` — строки-ключи. Каждый ключ резолвится в
  `AtmosphereSpec.Effect` (зарегистрированный в
  `AtmosphereSpec.Effect.REGISTRY` через
  `Effect.register(id, (level, random, center) -> { ... })`).

### JSON-формат структуры

```json
{
  "type": "tfc_aeronautics:atmospheric",
  "biomes": "#tfc:has_structure/example",
  "step": "surface_structures",
  "terrain_adaptation": "beard_thin",
  "atmosphere": {
    "climate": {
      "min_temperature": 10.0,
      "max_temperature": 25.0,
      "min_rainfall": 200.0,
      "max_rainfall": 500.0
    },
    "effects": ["spawn_pilots", "mark_landing_pad"]
  }
}
```

Биомы и шаг — стандартные ванильные поля `StructureSettings`,
`atmosphere` — расширение фреймворка.

### Папки datapack

| Папка | Назначение |
|---|---|
| `data/tfc_aeronautics/worldgen/structure/` | По JSON на структуру (`type: tfc_aeronautics:atmospheric`). |
| `data/tfc_aeronautics/worldgen/structure_set/` | По JSON на размещение структуры по биомам/расстоянию. |
| `data/tfc_aeronautics/worldgen/template_pool/` | Пул джигсоу-кусков. |
| `data/tfc_aeronautics/worldgen/processor_list/` | Процессоры замены блоков (например, ванильный камень → TFC-порода). |
| `data/tfc_aeronautics/structure/` | NBT-файлы джигсоу-кусков. |

### Чего фреймворк пока НЕ делает

* Не реализует кастомный `StructurePlacementType` для климат-фильтрации —
  TFC-овский `ClimateStructurePlacement` дергает внутренний
  `ChunkGeneratorExtension`, который аддону недоступен. Для точечной
  климат-фильтрации — внешний `Resolver` (см. выше).
* Не интегрируется напрямую с TFC — `tfc_aeronautics:atmospheric` тип
  структуры совместим с ванильным `structure_set` (биом-фильтрация через
  теги `#tfc:has_structure/...`).

### Что уже есть

* `tfc_aeronautics:ancient_graveyard` — рабочий пример на фреймворке (см.
  [раздел 10](#10-древняя-гробница-ancient-graveyard)). Маленький склеп 5×5×5,
  закопаный под поверхностью, с адаптацией материалов под TFC-почву/камень
  и лутом в сосуде.
* `tfc_aeronautics:ancient_shelter` — наземный шалаш из брёвен с большим
  сосудом (климатически-фильтрованный лут) и потухшим костром (зола).
* `tfc_aeronautics:farmer_house` — саманный дом с грядками, инструментом и
  сосудом, где лут подстраивается под климат так же, как культура на грядках.
* `tfc_aeronautics:rich_graveyard` — заглубленный каменный склеп с лутом в
  сундуке и полированным маркером на поверхности.
* `tfc_aeronautics:tanner_house` — деревянный дом с тремя бочками (вода /
  известковое молоко / танин) и сундуком со шкурами и ножом.

---

## 10. Древняя гробница (Ancient Graveyard)

Первая конкретная структура на фреймворке атмосферных структур. Маленький
склеп 5×5×5, который **генерируется только на суше** (TFC-биомы с почвой на
поверхности) и **зарыт под землю**: на поверхности торчит ровно один блок
самого верхнего среднего саманного кирпича, остальное уходит вниз, внутри
полость.

### Шаблон

`data/tfc_aeronautics/structure/ancient_graveyard.nbt` — 5×5×5 куб:

| y | Содержимое |
|---|------------|
| 4 | пусто (structure_void), только центральный блок — саманный кирпич. Это «торчащий» блок. |
| 3 | саманный кирпич сплошняком по периметру, центр — пусто |
| 2 | саманный кирпич по периметру, центр — пусто |
| 1 | саманный кирпич по периметру, внутри — большой сосуд TFC (`tfc:ceramic/large_vessel`) на (3,1,1) |
| 0 | булыжник по всей нижней грани |

То есть:

* Внешние грани (стены, пол, крыша) — саман и булыжник.
* Внутренняя полость — реальный `minecraft:air` (в шаблоне), который при размещении вырезает камеру.
* Всё «пустое место» за стенами (то, что при размещении должно остаться землёй вокруг) — `minecraft:structure_void`. `BlockIgnoreProcessor` в `AncientGraveyardPiece` его пропускает, и наружный рельеф остаётся нетронутым.
* Сосуд внутри хранит лут.

### Архитектура

```
data/tfc_aeronautics/
├── structure/
│   └── ancient_graveyard.nbt          # шаблон
├── worldgen/
│   ├── structure/
│   │   └── ancient_graveyard.json     # описание структуры (тип, биомы, эффекты)
│   └── structure_set/
│       └── ancient_graveyard.json     # random_spread, spacing 24, separation 8
├── tags/
│   └── worldgen/biome/has_structure/
│       └── ancient_graveyard.json     # 12 TFC-биомов с почвой на поверхности
├── tags/
│   └── item/ancient_graveyard/
│       ├── seeds.json                 # 29 культур → лут
│       └── small_ores.json            # 12 рудных осколков → лут
└── loot_table/
    └── ancient_graveyard.json         # 3–5 руллов, 5 взвешенных типов

src/main/java/ru/tfc_aeronautics/worldgen/
├── AncientGraveyardStructure.java     # extends AtmosphericStructure
├── AncientGraveyardPiece.java         # extends TemplateStructurePiece
├── GraveyardMaterialProcessor.java    # StructureProcessor (адаптация материалов)
├── GraveyardLootEffect.java           # AtmosphereSpec.Effect (наполнение сосуда)
├── AeronauticsStructureTypes.java     # +ANCIENT_GRAVEYARD
├── AeronauticsStructurePieceTypes.java
├── AeronauticsProcessorTypes.java
└── WorldgenSetup.java                 # подписчик FMLCommonSetupEvent
```

### Регистрация (статические реестры)

В коде регистрируется три реестра — `AeronauticsStructureTypes`,
`AeronauticsStructurePieceTypes`, `AeronauticsProcessorTypes`. Сами
структуры как объекты живут только в JSON (см. выше), потому что
`Registries.STRUCTURE` — датапак-реестр.

| Реестр | Запись | Что разруливает |
|--------|--------|-----------------|
| `StructureType<?>` | `tfc_aeronautics:ancient_graveyard` → `AncientGraveyardStructure.CODEC` | Десериализация JSON в правильный подкласс. |
| `StructurePieceType` | `tfc_aeronautics:ancient_graveyard` → `AncientGraveyardPiece::new` | Восстановление куска из NBT после выгрузки чанка. |
| `StructureProcessorType<?>` | `tfc_aeronautics:graveyard_material` → `GraveyardMaterialProcessor.CODEC` | Нужен `getType()` (deprecation API); процессор собирается per-placement, не из JSON. |

`AncientGraveyardStructure` объявляет собственный `MapCodec` (с явным
type-witness `RecordCodecBuilder.<AncientGraveyardStructure>mapCodec(...)`)
— иначе DFU не выводит тип, и при десериализации всегда получался бы базовый
`AtmosphericStructure`.

### `findGenerationPoint` — как гробница «прячется»

```text
1. surfaceY = getFirstOccupiedHeight(x, z, WORLD_SURFACE_WG)
2. if surfaceY ≤ seaLevel → Optional.empty()       (отбраковка под водой)
3. size = template.getSize()
4. origin = (x − size.x/2, surfaceY − (size.y − 1), z − size.z/2)
            ↑ верх шаблона = surfaceY,
              центр верхнего слоя — над выбранной колонкой
5. rotation = Rotation.getRandom(random)
6. → GenerationStub(origin, builder → addPiece(new AncientGraveyardPiece(...)))
```

То есть центр верхнего слоя шаблона (тот самый единственный саманный блок)
ложится ровно на выбранную поверхностную колонку. Всё, что выше него в
слое — `structure_void` и игнорируется, так что окружающая земля остаётся
как была.

### `AncientGraveyardPiece` — один кусок

`TemplateStructurePiece` с двумя особенностями:

* **Rotation pivot = центр шаблона.** При ротации по Y центр остаётся на
  месте → футпринт стабильный, торчащий блок всегда над выбранной колонкой.
* **Rotation персистится в NBT** под ключом `"Rotation"`. Ванильный
  `TemplateStructurePiece.addAdditionalSaveData` этого не делает.

В `postProcess` заново резолвится `GraveyardMaterialProcessor.resolve(...)`,
чтобы переписать материалы под текущий чанк (а не под чанк, в котором
структура впервые сгенерилась — в иных случаях чанк мог уже быть
перезаписан).

### `GraveyardMaterialProcessor` — адаптация материалов

`StructureProcessor`, который **per-placement** подбирает три замены:

1. **Саманные кирпичи** (`tfc:mud_bricks/<variant>`). Ищет вверх от
   `box.maxY() + 4` первый блок из списка грунтовых типов
   (`GRASS, DIRT, DUFF, COARSE_DIRT, ROOTED_DIRT, GRASS_PATH, FARMLAND,
   CLAY_GRASS, CLAY_DUFF, CLAY, MUD`) — это и есть «локальная почва». По
   найденному блоку определяет `SoilBlockType.Variant` (mollisol, podzol
   и т. д.), затем кладёт `TFCBlocks.SOIL.get(MUD_BRICKS).get(variant)`.
2. **Булыжник** (`tfc:rock/cobble/andesite` в шаблоне). Через
   `ChunkData.get(chunk).getRockData().getSurfaceRock(x, z).cobble()`. В
   try/catch — на нетфц-чанках `ChunkData` бросает исключение, и мы
   оставляем andesite как fallback.
3. **Большой сосуд** (`tfc:ceramic/large_vessel`). С шансом 50 % →
   `TFCBlocks.GLAZED_LARGE_VESSELS.get(<случайный DyeColor>)`. Сохраняет
   `facing`/`sealed`/`powered` исходного блока через `withPropertiesOf`.

`processBlock` для каждого блока шаблона возвращает новый `StructureBlockInfo`
с подставленным `BlockState`. Совпадение идёт по семейству блоков
(`MUD_BRICKS`, `COBBLES`, `instanceof LargeVesselBlock`), поэтому можно
пере-авторствовать шаблон с другим `variant`/`rock` — замена всё равно
сработает.

### `afterPlace` — где ваниль подставила нам палку

`Structure.afterPlace(WorldGenLevel, StructureManager, ChunkGenerator,
RandomSource, BoundingBox box, ChunkPos, PiecesContainer)` получает в
качестве `box` **чанк**, в котором сейчас пишется (vanilla-метод
`StructureStart.placeInChunk` итерирует по кускам и зовёт `afterPlace` для
каждого с одним и тем же чанк-боксом). Если вызвать
`atmosphere.runEffects(level, random, box.getCenter())` отсюда, лут-поиск
будет крутиться вокруг центра чанка, а сосуд стоит в центре структуры —
он промажет.

Решение: переопределить `afterPlace` в `AncientGraveyardStructure` и звать
`runEffects` от `pieces.calculateBoundingBox().getCenter()`:

```java
if (atmosphere().hasAtmosphere()) {
    atmosphere().runEffects(level, random, pieces.calculateBoundingBox().getCenter());
}
```

`calculateBoundingBox()` обходит все куски старта и выдаёт их реальный
объединённый бокс. Это даёт правильный центр.

### `GraveyardLootEffect` — наполнение сосуда

`AtmosphereSpec.Effect` с id `tfc_aeronautics:ancient_graveyard_loot`:

1. Загружает `LootTable` через
   `server.getServer().reloadableRegistries().getLootTable(KEY)`. Если
   таблица не нашлась — выход.
2. В кубе 4×4×4 вокруг `center` ищет `LargeVesselBlockEntity`. Для каждого
   сосуда: если пуст — катает `table.getRandomItems(...)` и раскладывает по
   слотам `IItemHandlerModifiable`.

Почему **не** `setLootTable` на `BlockEntity`? Потому что TFC-шный
`LargeVesselBlockEntity extends InventoryBlockEntity`, а не
`RandomizableContainerBlockEntity`. Ванильный путь «запомнить LootTable, при
первом открытии раскатать» для TFC-сосуда просто отсутствует. Поэтому катаем
сразу, при размещении.

Идемпотентность: если сосуд уже непустой (например, при пересечении чанков
структура обрабатывается несколько раз) — пропускаем. Это важно, потому что
`StructureStart.placeInChunk` вызывает `afterPlace` **на каждый чанк**, через
который проходит bounding box структуры.

### Лут-таблица

`data/tfc_aeronautics/loot_table/ancient_graveyard.json` — один пул,
`rolls: { min: 3, max: 5 }`, пять взвешенных записей:

| Запись | Weight | Count | Что на практике |
|--------|--------|-------|-----------------|
| `minecraft:rotten_flesh` | 25 | 0..16 | Тухлятина, основная «масса» лута. |
| `minecraft:bone` | 25 | 0..4 | Кости, фоновый лут. |
| `#tfc_aeronautics:ancient_graveyard/seeds` (`minecraft:tag`) | 15 | 0..16 | Любое из 29 TFC-семян (`tfc:seeds/...`) в случайном количестве. |
| `#tfc_aeronautics:ancient_graveyard/small_ores` (`minecraft:tag`) | 5 | 0..8 | Любой из 12 TFC-рудных осколков (`tfc:ore/small_<ore>`). |
| `tfc:powder/salt` | 5 | 0..8 | Соль. |

Используется `minecraft:tag` entry type (`expand: false` по умолчанию) —
один случайный предмет из тега, а не все сразу. Теги семян и руд лежат в
`data/tfc_aeronautics/tags/item/ancient_graveyard/{seeds,small_ores}.json`.

### Где не генерируется

Тег `#tfc_aeronautics:has_structure/ancient_graveyard` содержит ровно
12 биомов: `plains, hills, lowlands, rolling_hills, highlands, plateau,
plateau_wide, low_canyons, river_valley, terrace_upper, terrace_lower,
salt_marsh`. Сознательно исключены океаны/пляжи, пустыни, голые породы
(каньоны, месы), горы, ледники, карст — везде либо нет почвы, либо
неуместно.

Дополнительно `findGenerationPoint` отбраковывает позиции ниже уровня моря.

### Структура `tfc_aeronautics:ancient_graveyard` как пример

Эта структура — рабочий референс для будущих атмосферных структур:

* Свой `StructureType` (`AeronauticsStructureTypes.ANCIENT_GRAVEYARD`) — иначе
  vanilla десериализует JSON в `AtmosphericStructure` и теряет `findGenerationPoint`.
* Свой `MapCodec` с явным type-witness.
* `TemplateStructurePiece` с rotation pivot по центру и персистом rotation в NBT.
* `StructureProcessor`, который собирается per-placement (не из JSON), чтобы
  делать мир-зависимые решения (тип почвы, камень).
* `AtmosphereSpec.Effect` для пост-генерационных действий, которые не
  выразить процессорами (в нашем случае — наполнение сосуда).
* `afterPlace` override, чтобы получить настоящий центр структуры вместо
  per-chunk бокса от vanilla.

При копировании этого паттерна в новые структуры: меняется `template`,
биомный тег и эффекты — код `AtmosphereSpec.Effect` остаётся узкоспециальным.

---

## 11. Древнее укрытие (Ancient Shelter)

Небольшой наземный шалаш — самый «древний» из наших строений. По сути это
навес из брёвен с двумя контейнерами внутри: большим сосудом и потухшим
костром.

### Материалы

Все деревянные блоки (брёвна, доски, плиты, двери, бочки, полки, листва)
переписываются под локальную породу дерева через `LocalMaterialProcessor`
(см. раздел 9). Камня, самана и почвы в шаблоне нет — только дерево,
структурный пустоты вокруг и два контейнера.

### Эффекты (`AncientShelterEffects`)

| ID | Что делает |
|----|------------|
| `tfc_aeronautics:ancient_shelter_vessel` | Наполняет большой сосуд. Лут катается в коде через `AncientShelterLoot` (см. ниже). |
| `tfc_aeronautics:ancient_shelter_ash` | Засыпает 1–2 `tfc:powder/wood_ash` в потухший firepit (через `setAsh` на `AbstractFirepitBlockEntity`). Лут-таблица — `loot_table/ancient_shelter_ash.json`. |

### Климатически-фильтрованный лут сосуда (`AncientShelterLoot`)

Стандартная JSON-таблица тут не подходит: чтобы в тёплом климате не
выпадали клюква и снежная ягода, а в холодном — бананы и апельсины, нужно
знать локальный климат в момент генерации. Поэтому лут-пул живёт в коде:

```java
private static final List<Entry> POOL = List.of(
    // Без климатических ограничений:
    entry(4, null, "food/beef", 1, 3),
    entry(4, null, "food/pork", 1, 3),
    // ...
    entry(3, null, "powder/salt", 1, 4),
    entry(1, null, "ore/small_native_copper", 1, 8),

    // Тёплые фрукты:
    entry(3, ClimateRanges.BANANA_PLANT, "food/banana", 1, 4),
    entry(3, ClimateRanges.FRUIT_TREES.get(FruitBlocks.Tree.ORANGE), "food/orange", 1, 4),

    // Холодные кусты:
    entry(1, ClimateRanges.STATIONARY_BUSHES.get(FruitBlocks.StationaryBush.SNOWBERRY), "food/snowberry", 1, 4),
    entry(1, ClimateRanges.STATIONARY_BUSHES.get(FruitBlocks.StationaryBush.CLOUDBERRY), "food/cloudberry", 1, 4),
    // ...
);
```

Каждая запись несёт `weight`, `Supplier<ClimateRange>` (или `null`, если
без ограничений), `ResourceLocation` предмета и диапазон количества.
`ClimateRange` берётся прямо из тех же `ClimateRanges`, что управляют
ростом культур и фруктовых деревьев в TFC.

В `roll` мы читаем `ChunkData` для центра структуры, фильтруем пул по
`range.checkBoth(groundwater, temperature, false)` и бросаем один
взвешенный ролл. То есть одно укрытие — один предмет (мясо / фрукт /
овощ / руда / соль).

Идемпотентность: `fillLargeVessel` пропускает сосуд, если он уже непустой
— на случай повторного `afterPlace` при пересечении чанков.

### Где генерируется

`#tfc_aeronautics:has_structure/ancient_shelter` — 12 TFC-биомов
(plains, hills, lowlands, rolling_hills, highlands, plateau, plateau_wide,
low_canyons, river_valley, terrace_upper, terrace_lower, salt_marsh).
Сознательно исключены пустыни и горы — там дерево не растёт.

Плотность: `random_spread`, spacing 22, separation 4, salt 100101
(≈ 1/484 чанков, по дизайну «≈ 1/500 блоков»).

---

## 12. Дом фермера (Farmer House)

Саманный дом с грядками под открытым небом. Саман и земля подстраиваются
под локальную почву, брёвна — под локальное дерево. Внутри: закрытый
большой сосуд с едой и семенами и стеллаж с мотыгой.

### Эффекты (`FarmerHouseEffects`)

| ID | Что делает |
|----|------------|
| `tfc_aeronautics:farmer_house_vessel` | Наполняет сосуд 3–16 единиц еды и 4–16 единиц семян той же культуры, что растёт на грядках. |
| `tfc_aeronautics:farmer_house_tool_rack` | Кладёт каменную (реже — медную) мотыгу в стеллаж. |

### Климатический пикер культур (`FarmerHouseCrops`)

Ключевая инвариантность дома фермера: культура, которую кладёт процессор на
грядки, **та же самая**, что попадает в сосуд. Для этого оба пользуются
общим пикером:

```java
public static Optional<Crop> pick(LevelReader level, BlockPos center) {
    final ChunkData data = ChunkData.get(level.getChunk(center));
    final float temperature = data.getAverageSeaLevelTemp(center);
    final float groundwater = data.getAverageGroundwater(center);
    final List<Crop> suitable = new ArrayList<>();
    for (Crop crop : FOOD_IDS.keySet()) {
        final ClimateRange range = crop.getClimateRange().get();
        if (range != null && range.checkBoth((int) groundwater, temperature, false)) {
            suitable.add(crop);
        }
    }
    final RandomSource rng = RandomSource.create(center.asLong());
    return Optional.of(suitable.get(rng.nextInt(suitable.size())));
}
```

* `FOOD_IDS` — отфильтрованный список `Crop`-ов, у которых есть
  `tfc:food/<...>` (CANOLA, ALFALFA, JUTE и прочие «без еды» отброшены).
* RNG засеян от `center.asLong()`, а не от структурного — это гарантирует,
  что и `LocalMaterialProcessor.resolve` (запускается в `postProcess`), и
  `FarmerHouseEffects.fillVessel` (запускается в `afterPlace`) видят одну
  и ту же последовательность случайных чисел и попадают на одну культуру.
* `WHEAT` как fallback на случай, когда `ChunkData` ещё пуст или в
  диапазоне не нашлось ни одной культуры.

В `fillVessel` дальше:

```java
final Crop crop = FarmerHouseCrops.pick(level, center).orElse(Crop.WHEAT);
final Item foodItem = FarmerHouseCrops.foodItem(crop);
final Item seedItem = FarmerHouseCrops.seedItem(crop);  // TFCItems.CROP_SEEDS.get(crop)
final int foodCount = 3 + random.nextInt(14);   // 3..16
final int seedCount = 4 + random.nextInt(13);   // 4..16
```

### Стеллаж

`ToolRackBlockEntity` — стандартный TFC-стеллаж на `ItemStackHandler`.
Через `setStackInSlot` (это ванильный хендлер без TFC-овского
onContentsChanged-цикла, дедлока нет). Лут-таблица —
`loot_table/farmer_house_tool_rack.json`:

| Предмет | Вес |
|---------|-----|
| `tfc:stone/hoe/sedimentary` | 5 |
| `tfc:stone/hoe/igneous_extrusive` | 4 |
| `tfc:stone/hoe/igneous_intrusive` | 3 |
| `tfc:stone/hoe/metamorphic` | 3 |
| `tfc:metal/hoe/copper` | 2 |

Все с `set_damage: { uniform: 0..0.85 }` — стартовая мотыга почти
истёрта.

### Где генерируется

`#tfc_aeronautics:has_structure/farmer_house` — те же 12 TFC-биомов, что и
у `ancient_shelter` (тёплые и умеренные). Плотность: spacing 26,
separation 4, salt 100102 (≈ 1/676 чанков, по дизайну «1/700 блоков»).

---

## 13. Богатая гробница (Rich Graveyard)

Заглубленный каменный склеп с лутом в сундуке (или в бочке). В отличие от
`ancient_graveyard`, эта структура сделана по общему фреймворку
`AtmosphericTemplateStructure` с типом `placement: underground` — шаблон
укладывается внутри каменного слоя, на 5 блоков ниже поверхности.

### Эффекты (`RichGraveyardEffects`)

| ID | Что делает |
|----|------------|
| `tfc_aerveyard_marker` | Кладёт один блок `tfc:rock/smooth/<локальная_порода>` на поверхность над склепом, чтобы у игрока был визуальный след. |

Сундук/бочка лутятся через стандартный ванильный механизм
`RandomizableContainer` — `LootTable` зашит прямо в NBT блока шаблона
(инжектится скриптом `tmp/inject_chest_loot.py`), TFC-контейнеры
наследуют то же поведение.

### Полированный маркер на поверхности

```java
final Rock rock = LocalMaterialProcessor.lookupRock(
    data.getRockData().getSurfaceRock(center.getX(), center.getZ()));
final BlockState marker = TFCBlocks.ROCK_BLOCKS.get(rock).get(Rock.BlockType.SMOOTH).get().defaultBlockState();
final int surfaceY = generator.getBaseHeight(x, z, Heightmap.Types.WORLD_SURFACE_WG, ...);
level.setBlock(new BlockPos(x, surfaceY, z), marker, Block.UPDATE_ALL_IMMEDIATE);
```

Резолвится порода слоя под структурой (через `ChunkData`), не
поверхности, потому что шаблон сидит в камне — `getSurfaceRock` на
координатах структуры возвращает ту же породу, что стены склепа.

### Сундук vs бочка

В шаблоне стоит сундук; в NBT дополнительно прописан флаг
«заменить сундук бочкой с шансом 50 %» — реализуется прямо в NBT
блока через `tmp/inject_chest_loot.py`. Если стоит бочка — в ней
наливается вода/алкоголь/уксус до 2000 мБ (распределение — через
`RandomizableContainer`).

### Лут

`loot_table/rich_graveyard_chest.json`, четыре пула:

| Пул | Содержимое |
|-----|------------|
| `bones` | 3–8 костей (всегда). |
| `flesh` | 3–8 тухлятины (всегда). |
| `salt` | 40 % шанс на 1–3 `tfc:powder/salt`, иначе пусто. |
| `valuables` | 45 % пусто; 55 % шанс на слиток (`copper`, `bronze`, `bismuth_bronze`, `silver`, `gold`) 1–2 шт. или самоцвет (`diamond`, `emerald`, `lapis_lazuli`) 1–4 шт. |

### Треснутые и замшелые кирпичи

`MaterialConfig { cracked_chance: 0.30, mossy_chance: 0.30 }` — каждый
каждый кирпич в шаблоне с 30 % шансом превращается в
`rock/cracked_bricks` или в `rock/mossy_bricks` соответственно
(`LocalMaterialProcessor.chooseRockVariant`).

### Где генерируется

`#tfc_aeronautics:has_structure/rich_graveyard` — **21 TFC-биом**, все
обитаемые, в том числе горы, пустыни и побережья (то есть «по всему
миру»). Плотность: spacing 32, separation 4, salt 100103 (≈ 1/1024
чанков).

---

## 14. Дом кожевника (Tanner House)

Деревянное здание с тремя бочками внутри — водой, известковым молоком и
танином — и сундуком со шкурами и ножом.

### Эффекты (`TannerHouseEffects`)

| ID | Что делает |
|----|------------|
| `tfc_aeronautics:tanner_house_chest` | Наполняет сундук шкурами и ножом (через `ContainerLootFiller.fill` + ванильную `LootTable`). |
| `tfc_aeronautics:tanner_house_barrel` | Наполняет три бочки в коде и запечатывает их обратно. |

### Наполнение бочек в коде

Стандартная JSON-таблица тут не подходит: лут — это не предметы, а
жидкости в разных объёмах. Поэтому `TannerHouseEffects` собирает план
бочек в коде:

```java
private static final List<BarrelSpec> BARREL_SPECS = List.of(
    new BarrelSpec(Fluids.WATER, 1000, 5000),     // 1000..5000 мБ
    new BarrelSpec(resolveFluid(LIMEWATER_ID), 1, 2000),
    new BarrelSpec(resolveFluid(TANNIN_ID),    1, 2000)
);
```

`ContainerLootFiller.fillWithCodeLoot` обходит бочки в порядке обхода
`(dx, dy, dz)` вокруг центра структуры и применяет эффект к каждой.
Внутри эффекта:

1. Очистить слоты предметов бочки (через прямой write в
   `InventoryItemHandler.getInternalStacks()` — та же обход-цепочка
   TFC-sync, что и в `clearItems`, см. комментарий на
   `ContainerLootFiller.writeLoot`).
2. Взять следующий `BarrelSpec` по индексу, бросить объём жидкости
   `random.nextInt(min, max + 1)`.
3. `inventory.fill(new FluidStack(fluid, amount), FluidAction.EXECUTE)`.
4. Запечатать бочку обратно:

```java
final BlockState state = level.getBlockState(pos);
level.setBlock(pos, state.setValue(SealableDeviceBlock.SEALED, true),
    Block.UPDATE_ALL_IMMEDIATE);
barrel.onSeal();
```

Запечатывание **после** наполнения: `BarrelInventory.fill` гейтится на
`!getBlockState().getValue(SEALED)`, поэтому запечатанная бочка молча
отбросила бы заливку. `barrel.onSeal()` обновляет `sealedTick`,
помечает BE на синк и проигрывает звук закрытия — здесь это безопасно,
потому что ни вода, ни известковое молоко, ни танин сами по себе не
запускают `barrel_sealed` рецепт (для танина и воды TFC требует ещё
`tannin_logs` в слотах, а известковое молоко — это `barrel_instant`).

Ротация структуры может поменять порядок обхода бочек, и тогда «вода»,
«известковое молоко» и «танин» перемешаются между бочками — это
сознательно: три бочки визуально идентичны, и перемешивание не
ломает нарратив.

### Флюиды (`resolveFluid`)

```java
private static Fluid resolveFluid(ResourceLocation id) {
    final Fluid fluid = BuiltInRegistries.FLUID.get(id);
    if (fluid == null) {
        Aeronautics.LOGGER.error("TannerHouseEffects: required fluid {} is not registered", id);
        return Fluids.EMPTY;
    }
    return fluid;
}
```

TFC — жёсткая зависимость, так что `null` означает сломанный мод; в этом
случае логируем ошибку и пропускаем соответствующую бочку, а не валим
генерацию мира.

### Сундук

`loot_table/tanner_house_chest.json` — девять записей:

| Предмет | Вес | Количество |
|---------|-----|------------|
| `tfc:hide/small/raw` | 5 | 1–4 |
| `tfc:hide/small/scraped` | 4 | 1–4 |
| `tfc:hide/medium/raw` | 3 | 1–3 |
| `tfc:hide/medium/scraped` | 2 | 1–3 |
| `tfc:hide/large/raw` | 1 | 1–2 |
| `tfc:hide/large/scraped` | 1 | 1–2 |
| `tfc:metal/knife/copper` | 4 | 1, dmg 0..0.85 |
| `tfc:stone/knife/sedimentary` | 4 | 1, dmg 0..0.85 |
| `tfc:stone/knife/igneous_extrusive` | 3 | 1, dmg 0..0.85 |

### Где генерируется

`#tfc_aeronautics:has_structure/tanner_house` — 7 TFC-биомов умеренной
полосы (plains, hills, lowlands, rolling_hills, river_valley,
terrace_upper, terrace_lower). Жаркие и холодные биомы исключены —
танин и известковое молоко там неуместны. Плотность: spacing 28,
separation 4, salt 100105 (≈ 1/784 чанков, по дизайну «1/800 блоков»).

---

## 15. Пропитанная джутовая ткань (Impregnated Burlap Cloth)

Полуфабрикат для будущих воздухоплавательных конструкций мода (оболочки
аэростатов, дирижаблей, планера). Джутовая ткань, пропитанная канифолью,
перестаёт пропускать воздух и влагу — то, что нужно для аэростата.

### Регистрация

Пакет `burlap/` (`src/main/java/ru/tfc_aeronautics/burlap/BurlapRegistration.java`)
содержит `DeferredHolder<Item, Item> IMPREGNATED_BURLAP_CLOTH` — vanilla
`Item` со стандартным `Properties`. Регистрируется в `Aeronautics.java`
рядом с `ResinRegistration.register(...)` и выводится в `CreativeTabs.MAIN`
после `resin_clump`.

### Рецепт

`data/tfc_aeronautics/recipe/barrel/impregnated_burlap_cloth.json` —
`type: tfc:barrel_sealed`, `duration: 7200` (6 игровых часов),
`input_item: tfc:burlap_cloth × 1`, `input_fluid: tfc_aeronautics:rosin × 100 мб`,
`output_item: tfc_aeronautics:impregnated_burlap_cloth × 1`. Канифоль
потребляется полностью (нет `output_fluid`). Параметры подобраны под
стандарт TFC для замачивания (как `large_leather.json` в TFC).

### Логика

Это первое «заметное» применение канифоли в моде: раньше `rosin` шла
только в производство (`rosin.json` растворяет `resin_clump` в спирте).
Пропитка ткани замыкает первый производственный цикл: собираем смолу
с брёвен → делаем канифоль → пропитываем ткань → будущая оболочка.

### Текстура

Берёт `tfc:textures/item/burlap_cloth.png` (16×16) и накладывает тёплый
янтарный фильтр (умножение RGB на ~`0.95/0.70/0.30` + общее
затемнение 0.85), чтобы передать «пропитанность» канифолью. Текстура
хранится в `src/main/resources/assets/tfc_aeronautics/textures/item/
impregnated_burlap_cloth.png`; модель — стандартный `item/generated`
с `layer0` на эту текстуру.

---

## 16. Нагревательные элементы (Heat Dealers)

Общая шина тепла между устройствами TFC и механиками Create. Нагревательный
элемент — это блок, который умеет ответить на вопрос «какая у тебя сейчас
температура». Ответ всегда в градусах Цельсия по шкале TFC (0…1600,
`Heat.maxVisibleTemperature()`), а не в грубых уровнях Create.

Смысл абстракции — один реестр вместо попарных интеграций. Без него каждая
механика, которой нужен нагрев (паровой двигатель, паровой вентиль,
`create:mixing`, дистиллятор, змеевик-конденсатор), решала бы задачу «а что за
блок подо мной» заново и своим способом.

### Реестр

`ru.tfc_aeronautics.heat.HeatDealer` — функциональный интерфейс с одним
методом `float getTemperature(Level, BlockPos, BlockState)`. Возвращает
`HeatDealer.NO_HEAT` (`-1f`), если блок сейчас не греет.

Реестр `HeatDealer.REGISTRY` — это `SimpleRegistry<Block, HeatDealer>` из
публичного API Create (`com.simibubi.create.api.registry.SimpleRegistry`), тот
же класс, на котором построен `BoilerHeater.REGISTRY`. Своего реестра мод не
изобретает: этот потокобезопасен, поддерживает провайдеры по тегам и уже
загружен в память.

Запрос делается статикой: `HeatDealer.findTemperature(level, pos)` либо
перегрузкой с готовым `BlockState`. Для случаев, когда нужно узнать «а это
вообще нагреватель?» без чтения block entity, есть `isHeatDealer(BlockState)`.

### Зарегистрированные блоки

| Блок | Реализация | Источник температуры |
|------|-----------|----------------------|
| `tfc:firepit` | `HeatDealers.FIREPIT` | `AbstractFirepitBlockEntity#getTemperature` |
| `tfc:stove`, `tfc:stove_pot`, `tfc:grill`, `tfc:pot` | `HeatDealers.FIREPIT` | то же — все четыре наследуют `FirepitBlock` |
| `tfc_aeronautics:heater` | `HeatDealers.HEATER` | `HeaterBlockEntity#getTemperature` |

`tfc:charcoal_forge` в реестр **намеренно не входит**: кузня тушится, если над
ней стоит блок (проверка по тегу `#tfc:charcoal_forge_invisible`), поэтому басин
или котёл сверху её просто погасит — регистрировать её как нагревательный
элемент бессмысленно.

Регистрация живёт в `heat/HeatDealerRegistration.java` и выполняется в
`FMLCommonSetupEvent` через `enqueueWork`: холдеры `TFCBlocks` на момент
конструирования мода ещё не разрешены.

Критерий «блок не греет» — температура `<= 0`, а не block-state property
`LIT`/`HEAT`. Это осознанное решение: костёр, у которого только что прогорело
топливо, ещё несколько минут остаётся раскалённым, и обрывать по нему рецепты
было бы неверно физически и раздражающе в игре.

### Маппинги в шкалы Create

У Create две несовместимые шкалы нагрева, и обе грубее TFC-градусов, поэтому
конвертация односторонняя — из °C.

`HeatDealers.toHeatLevel(float)` → `BlazeBurnerBlock.HeatLevel` (для басина):

| °C | HeatLevel |
|----|-----------|
| < 80 | `NONE` |
| 80…399 | `SMOULDERING` |
| 400…799 | `FADING` |
| 800…1399 | `KINDLED` |
| ≥ 1400 | `SEETHING` |

`HeatDealers.toBoilerHeat(float)` → шкала `BoilerHeater` (для парового котла):

| °C | SU |
|----|----|
| < 80 | `NO_HEAT` (-1) |
| 80…279 | 0 (пассивный) |
| 280…479 | 1 |
| 480…679 | 2 |
| 680…879 | 3 |
| 880…1079 | 4 |
| 1080…1279 | 5 |
| 1280…1479 | 6 |
| 1480…1600 | 7 |

`SU` суммируется по всем нагревателям под котлом в `BoilerData.activeHeat`;
потолок — `min(18, boilerSize / 4)`. Шаг 200 °C выбран так, чтобы каждое видимое
изменение температуры костра/нагревателя двигало стрелку SU. Старая формула
(`0 / 1 / 2` по полосам 800/1400 °C) давала одинаковый SU на огромных участках
шкалы — игрок не видел эффекта от разведения огня.

### Привязка к паровому котлу

Кода почти нет: `BoilerHeater.REGISTRY.registerProvider(...)` отдаёт адаптер
`HeatDealers::boilerAdapter` для любого блока, у которого есть `HeatDealer`.
Сигнатура адаптера совпадает с `BoilerHeater#getHeat`, поэтому передаётся
method reference'ом. Реестр Create публичный — миксин не нужен, и новые
нагреватели подключаются к котлу автоматически, без правок здесь.

### Привязка к `create:mixing` (миксин на басин)

С басином так не вышло. `BasinBlockEntity.getHeatLevelOf(BlockState)`
принимает **только** состояние блока, а температура костра живёт в его block
entity и из состояния не восстанавливается. Единственное место с доступом к
`level` и позиции — package-private `BasinBlockEntity#getHeatLevel()`, поэтому
`mixin/BasinBlockEntityMixin.java` инжектится туда на `HEAD`.

Два неочевидных момента:

- **Если под басином не зарегистрированный `HeatDealer`, миксин ничего не
  возвращает и просто отдаёт управление оригиналу.** Благодаря этому blaze
  burner и всё содержимое тега `#create:passive_boiler_heaters` (лава, магма,
  ванильные костры) продолжают работать как раньше — регрессии нет.
- **Поле `cachedHeatLevel` намеренно не заполняется.** Температура костра
  меняется каждый тик, пока он разгорается и остывает; закэшированный уровень
  заморозил бы басин на том, что он увидел первым. Выход на `HEAD` этот кэш
  обходит и перечитывает источник при каждом вызове.

### Отдача тепла вверх

`HeaterBlockEntity#tick()` вызывает
`HeatCapability.provideHeatTo(level, worldPosition.above(), Direction.DOWN, temperature)` —
ровно как это делают `AbstractFirepitBlockEntity` и `CharcoalForgeBlockEntity`
в TFC. Это push-канал, дополняющий pull-реестр: любой блок сверху,
выставляющий TFC-capability `BlockCapabilities.HEAT` (`IHeatConsumer`),
начинает греться от нагревателя без единой строчки специального кода.

### Как подключить свой блок

```java
HeatDealer.REGISTRY.register(MyRegistration.MY_BURNER.get(),
    (level, pos, state) -> /* температура в °C, либо HeatDealer.NO_HEAT */);
```

Одна строка в `HeatDealerRegistration#registerHeatDealers` — и блок сразу
работает и с басином, и с паровым котлом, и со всеми будущими потребителями.
Именно так будет подключён `tfc_aeronautics:spirit_burner`.

---

## 24. TFC FOOD processing в Create-машинах

TFC сам по себе не предлагает механической автоматизации пищевого
производства — `tfc:barrel_sealed` годится для заквасок и длительной
выдержки, `tfc:pot` — для варки, наковальня — для формовки, — но для
промежуточных шагов (помол, замес, просушка, прессование сыра)
автоматизации нет. Этот раздел фиксирует проброс TFC FOOD шагов в
Create-машины с полной синхронизацией пищевых данных TFC (`tfc:food`
компонент: rot timer, `creationDate`, traits).

Трекер и мета-план — `plans/tfc-food-create-integration.md`.

### Общий принцип синхронизации rot timer

Для каждого шага:

1. TFC-рецепт (`tfc:advanced_shapeless_crafting`, `tfc:quern`, ...) уже
   синхронизирует food data — это baseline.
2. Create-аналог (`create:milling`, `create:mixing`, ...) — более
   быстрый, автоматизированный путь.
3. Если Create-путь не даёт тот же набор `ItemStackModifier`-ов
   (`tfc:copy_food`, `tfc:copy_oldest_food`), подключаем миксин:
   - `HEAD` ловит input **до** in-place `shrink(1)` через `.copy()`
     (см. [[feedback_mixin_itemstack_copy]]);
   - `TAIL` применяет `FoodCapability.updateFoodFromPrevious(input, output)`,
     или маршрутизирует через `ItemStackProvider.getSingleStack(input)`
     (когда нужны произвольные modifiers).

Формула `Cf = (1 - p) * T + p * Ci` с `p = newDecay / oldDecay`
сохраняет долю испорченности между input и output. `creationDate`
пересчитывается так, чтобы rot timer у муки из мельницы совпадал с
rot timer у муки из жернова, помолотого из того же зерна.

### Milling (grain → flour) — Create millstone

См. [раздел 2.3](#tfc_aeronauticsquern_milling--поддержка-tfc-модификаторов-в-мельнице)
(`tfc_aeronautics:quern_milling`): кастомный `RecipeType` extends
`MillingRecipe`, плюс `MillstoneBlockEntityMixin` для маршрутизации
через `ItemStackProvider.getSingleStack(capturedInput)`. Decay-таймер
муки из мельницы идентичен муке из жернова.

### Mixing (flour → dough) — Create basin + mixer

TFC'шное тесто (`tfc:food/{grain}_dough`) — базовый пищевой ингредиент,
который обычно получают через crafting grid + water bucket
(`tfc:advanced_shapeless_crafting`, `tfc:copy_oldest_food`). Альтернатива
— Create basin + mechanical mixer, с такой же синхронизацией rot timer.

Датаген: `generate/generate_mixing_recipes.py` → 6 JSON
`src/generated/resources/data/tfc_aeronautics/recipe/mixing/
{grain}_dough.json` (по одному на каждое зерно: wheat, barley, maize,
oat, rye, rice).

JSON-форма (пример для wheat, `wheat_dough.json`):

```json
{
  "type": "create:mixing",
  "ingredients": [
    { "item": "tfc:food/wheat_flour" },
    { "type": "neoforge:single", "amount": 100, "fluid": "minecraft:water" }
  ],
  "results": [{ "count": 1, "id": "tfc:food/wheat_dough" }]
}
```

Синхронизация rot timer: миксин
`src/main/java/ru/tfc_aeronautics/mixin/BasinMixingFoodDataMixin.java`
на `BasinOperatingBlockEntity.applyBasinRecipe`:

- `HEAD` обходит basin input inventory, ищет TFC flour
  (`tfc:food/*_flour` предикат по item-id) и сохраняет **копию**
  в `aeronautics$capturedFlour`. `.copy()` обязательно — иначе
  последующий in-place `shrink(1)` обнулит count у нашего снимка,
  и `ItemStack.copy()` внутри `updateFoodFromPrevious` отдаст
  `EMPTY` без FOOD-компонента → `tfc:copy_food` тихо срабатывает
  вхолостую. Та же ловушка, что и в `MillstoneBlockEntityMixin` (см.
  [раздел 2.3](#tfc_aeronauticsquern_milling--поддержка-tfc-модификаторов-в-мельнице)).
- `TAIL` обходит basin output inventory, и для каждого результата
  из `TFC_DOUGHS` set (явное перечисление шести TFC dough'ов:
  `tfc:food/{barley,maize,oat,rye,rice,wheat}_dough`) вызывает
  `FoodCapability.updateFoodFromPrevious(captured, output)`.
  Если у output нет `TFCComponents.FOOD` (например, recipe-result
  закешировался и `ItemStackHooks.onModifyItemStackComponents` не
  отработал) — прикрепляем свежий `FoodComponent` через
  `FoodCapability.getDefinition` + `new FoodComponent(def)`.

### Future

- **Dough → bread** — TFC выпекает хлеб в `tfc:pot` / `tfc:firepit`
  (нужна жарка). Create basin не подходит. Кандидаты: кастомная
  машина, либо адаптация `tfc:pot` под basin + heat через
  `tfc_aeronautics:heat_dealers` ([раздел 16](#16-нагревательные-элементы-heat-dealers)).
- **Sourdough starter** — TFC `tfc:barrel_sealed` 12-часовой рецепт.
  Возможен аналог через mixer spin-time или адаптация recipe type
  под sealed-семантику.
- **Dough → pasta** — TFC pasta shaping. Create `mechanical_press`
  через `tfc_aeronautics:stamping_press` ([раздел 3](#3-штамп-пресс-stamping-press))
  — кандидат.
- **Drying / smoking** — TFC drying мяса/рыбы/фруктов в pit/solar
  dryer. Автоматизация firepit/cooler.
- **Cheese pressing** — TFC cheese curds → cheese wheel через press.
  Аналог — `tfc_aeronautics:stamping_press` с другим фильтром.

---

## 17. Топливо TFC в портативных двигателях

`simulated:portable_engine` — кинетический двигатель Simulated, аналог
Create-паровых машин: один слот под твёрдое топливо, на выходе 32 RPM.
Проверка «что считать топливом» в Simulated жёстко завязана на
`ItemStack.getBurnTime(RecipeType.SMELTING)` — ровно тот же путь, что и у
ванильной печи. Никаких тегов, рецептов или хардкода нет.

TFC регистрирует своё топливо параллельно, через `net.dries007.tfc.util.data.Fuel`
(см. [раздел 4](#4-нагреватель-heater) — нагреватель использует тот же источник).
Без перехвата TFC-предметы (`tfc:wood/log/oak`, `tfc:peat`, `tfc:ore/lignite`,
`minecraft:charcoal` с TFC-записью) для двигателя невидимы: их `getBurnTime`
возвращает 0, слот отвергает вставку.

### Перехват

`ru.tfc_aeronautics.portable_engine.PortableEngineFuelHandler` слушает
`FurnaceFuelBurnTimeEvent` на game bus с `EventPriority.HIGH`. На каждый вызов:

1. Ранний выход, если `Config.TFC_FUEL_IN_ENGINES.get() == false`.
2. `Fuel.get(stack)` из TFC; `null` — выход, ванильная логика остаётся.
3. `duration = Mth.floor(fuel.duration() * fuel.purity())`.
4. `event.setBurnTime(duration)` — внутри отменяет событие, останавливая
   default-priority листенеры.

`@EventBusSubscriber(modid = TFCAeronautics.MOD_ID)` без аргумента `bus` —
это `Bus.GAME`. Подключения в `TFCAeronautics.java` не нужно: аннотация
регистрирует хендлер сама через сканер FML — ровно как
`ShaftDamageHandler`, другой хендлер на game bus.

Запись `setBurnTime` автоотменяет событие при `burnTime >= 0`, поэтому
аннотация `@SubscribeEvent` идёт **без** `cancellable = true`.

### Почему `EventPriority.HIGH`

Событие `FurnaceFuelBurnTimeEvent` — `ICancellableEvent`. Как только любой
листенер вызывает `setBurnTime`, default-priority листенеры дальше не
получают событие. Чтобы выиграть гонку у модов, которые могут добавить
свой хендлер на нормальном приоритете (Tech Reborn, Mekanism, сторонние
TFC-аддоны), мы подписываемся на `HIGH`. `HIGHEST` не используется —
оставляем зазор для модов, которые захотят перебить уже TFC-оверрайд.

### Pure as a factor

Перемножение на `purity` — не косметика. Без него `minecraft:leaves`
(600 тиков, purity 0.25) стоит ровно столько же, сколько уголь
(1415 °C, 2000 тиков, purity 1.0): возобновляемый ресурс кормит двигатель
на полную. С purity leaves → 150 тиков, pinecone → 33, driftwood → 160.
Purity по умолчанию `1.0` (`Fuel.CODEC`), поэтому у TFC-записей без
явного `purity` (`coal`, `charcoal`, `peat`, `lignite`, planks) поведение
не меняется.

### Численные примеры

| Топливо | TFC duration | Purity | Engine burn time |
|---------|--------------|--------|------------------|
| `minecraft:coal` | 2000 | 1.0 | 2000 |
| `minecraft:charcoal` | 1800 | 1.0 | 1800 (vs vanilla 1600) |
| `tfc:wood/log/oak` | 1000 | 0.95 | 950 |
| `tfc:wood/planks/oak` | 900 | 1.0 | 900 |
| `tfc:peat` | 2500 | 1.0 | 2500 |
| `tfc:ore/lignite` | 2200 | 1.0 | 2200 |
| `minecraft:leaves` | 600 | 0.25 | 150 |
| `tfc:groundcover/pinecone` | 220 | 0.15 | 33 |
| `tfc:groundcover/driftwood` | 400 | 0.40 | 160 |

### Поверхность воздействия

Хук **глобальный**: касается не только `simulated:portable_engine`, но и
ванильной печи, коптильни, домны, Create Blaze Burner, Create Trains —
всего, что вызывает `ItemStack.getBurnTime`. Гейтинг по
`RecipeType.SMELTING` сознательно не используется: он даёт несогласованное
разделение (печь + двигатель да, коптильня + домна нет), а главное — не
изолирует двигатель от печи. В TFC-аддоне глобальная семантика
естественна: TFC-топливо должно гореть везде, где кто-то попросит.

Для сборок, где это поведение нежелательно, есть escape hatch —
`Config.TFC_FUEL_IN_ENGINES = false` в `common.toml` и `/reload`.

### Ограничения

- **Super-heat** для TFC-топлива остаётся `false`. TFC не в датамапе
  `create:superheated_blaze_burner_fuels`, поэтому `getNextSuperHeated()`
  возвращает 0, и `getGeneratedSpeed()` не удваивается. Это сознательно:
  удвоение скорости — прерогатива blaze cake, а не углей.
- **Гейт вставки.** `PortableEngineInventory.canInsertItem` зовёт
  `getBurnTime(info.type().getDefaultInstance())`. Все 49 TFC fuel JSON
  используют `item`/`tag` ингредиенты (без component-sensitive types), так
  что `Fuel.get(defaultInstance) ≡ Fuel.get(actualStack)`. Вставка и
  сгорание согласованы.
- **`/reload` mid-burn.** `Fuel.CACHE` перезагружается через
  `IndirectHashCollection.reloadAllCaches`. Никакой лок не нужен — это
  та же модель, что в `FireboxBlockEntity` и `AbstractFirepitBlockEntity`
  у TFC. Новые значения разрешаются на лету, горелка продолжает
  декрементироваться.
- **Миксинов нет.** Simulated не нужен на classpath: `getBurnTime`
  перехватывается на game bus, до того как Simulated-сервис успевает
  вернуть что-либо.

---

## 18. Скрытие TFC-кинематики

TFC содержит собственную, полностью независимую от Create подсистему
механического вращения: `RotationNetworkManager` + `Node`/`SourceNode`/
`SinkNode`/`AxleNode`, отдельные пакеты `common.blocks.rotation.*` и
`common.blockentities.rotation.*`, 39 Java-файлов (см. ресёрч
`tmp_docs/tfc_rotation_research.md`). Это конкурирует с Create-кинетикой
за ресурсы и внимание игрока, плюс раздаёт бесполезные TFC-ачивки
(`tfc:story/windmill`, `tfc:story/water_wheel`, и т.д.).

Мод скрывает TFC-кинематику на уровне **рецептов**: все 145 рецептов,
ведущих к TFC-вращательным блокам и их зависимостям, перекрыты
datapack-тенями в нашем моде. Так как `tfc_aeronautics` объявляет TFC
как обязательную зависимость (`mods.toml`, `required`), наш datapack
загружается строго после TFC и перетирает оригиналы по тому же пути
`data/tfc/recipe/<...>.json`. Никакого Java-кода не добавлено.

### Что блокируется

| Категория | Файлов | Что |
|---|---|---|
| `crafting/crankshaft.json` | 1 | `tfc:crankshaft` |
| `crafting/power_loom.json` | 1 | `tfc:power_loom` |
| `crafting/steel_pump.json` | 1 | `tfc:steel_pump` |
| `crafting/trip_hammer.json` | 1 | `tfc:trip_hammer` |
| `crafting/{lattice,rustic}_windmill_blade.json` | 2 | ножницы ветряка |
| `crafting/windmill_blade/white.json` | 1 | белая лопасть |
| `crafting/wood/{axle,bladed_axle,clutch,encased_axle,gear_box,water_wheel}/<wood>.json` | 120 | 6 типов × 20 пород |
| `anvil/steel_pipe.json` | 1 | `tfc:steel_pipe` (через наковальню) |
| `barrel/windmill_blade/<color>.json` × 16 | 16 | цветные лопасти (через бочку) |
| `barrel/bleach_windmill_blade.json` | 1 | отбеливание цветных → белую |
| **Итого** | **145** | |

### Формат пустышек

Все recipes — валидные, но выдают `minecraft:stick` вместо TFC-предмета:

- **Crafting** (`minecraft:crafting_shaped`, 127 файлов): 1×1 grid, ключ `X = stick`, result `1× stick`. `ShapedRecipePattern` требует ≥1 непустого ряда и непустой key, и валидатор 1.21.1 отвергает `count: 0`.
- **Anvil** (`tfc:anvil`, 1 файл `steel_pipe`): реальный `ingredient` (`c:sheets/steel`), `tier: 4` (wrought iron), `rules: ["draw_last"]`, result = stick.
- **Barrel** (`tfc:barrel_sealed`, 17 файлов): реальный `input_fluid` (`tfc:limewater` — всегда есть в TFC, парсер резолвит fluid при загрузке datapack и падает на неизвестных ID), `input_item = stick`, `output_item = stick`.

### Что НЕ блокируется

- `crafting/wood/loom/*.json` — loom не входит в ротационную сеть (отдельный hand-driven блок для ткачества).
- `crafting/bloomery/*.json`, `casting/*.json`, `heating/*.json`, `knapping/*.json` — не связаны с вращением.
- `tfc:brass_mechanisms` — используется в погодных приборах (anemometer, vane, observer, piston), не трогаем.

### Что НЕ делается (намеренно)

- **Предметы остаются в креатив-вкладках TFC и в JEI/EMI.** Косметический недостаток: игрок видит их в поиске, но скрафтить не может. Полное скрытие потребовало бы `BuildCreativeModeTabContentsEvent` + JEI/EMI plugin + блокировку размещения через `BlockEvent.EntityPlaceEvent` — не входит в текущий scope.
- **Уже размещённые блоки в старых мирах остаются как декорации** и продолжают тикать через TFC `RotationNetworkManager`. Полное отключение тиков потребовало бы mixin в TFC.
- **Ачивки TFC остаются доступными** (`/advancement grant @s only tfc:story/windmill` сработает). Чтобы скрыть — нужно положить пустышки в `data/tfc/advancement/story/...`.

### Где лежит

```
src/main/resources/data/tfc/recipe/
├── crafting/{6 standalone + windmill_blade/white + wood/{6 типов × 20 пород}}.json
├── anvil/steel_pipe.json
└── barrel/{bleach_windmill_blade + windmill_blade/16 цветов}.json
```

Скрипты-генераторы для воспроизводимости: `tmp/gen_disabled_recipes.sh`
(первый проход, невалидный — сохранён как история) и
`tmp/fix_disabled_recipes.sh` (второй проход, валидный).

### Диагностика при падении datapack

При апдейте TFC или смене версии `ShapedRecipePattern` может начать
отвергать пустышки. Симптом: экран "Errors in currently selected data
packs prevented the world from loading" при запуске мира. Лечение:
смотреть `logs/latest.log`, искать `ShapedRecipePattern.unpack` /
`RecipeManager.apply` → первый свалившийся recipe. Частые причины:

- пустой `pattern` / `key` — нужна хотя бы одна непустая строка и один ключ;
- `count: 0` в `result` — валидатор 1.21.1+ требует `count ≥ 1`;
- неизвестный fluid в `tfc:barrel_sealed.input_fluid.fluid` — заменить на реальный TFC-fluid (`tfc:limewater`, `tfc:red_dye`, и т.п.).

### Когда пересобирать

При каждом бампе версии TFC: продифференцировать
`code_references/TerraFirmaCraft/src/generated/resources/data/tfc/recipe/...`
против нашего `src/main/resources/data/tfc/recipe/...` — добавить новые
shadow-файлы для появившихся ротационных рецептов.

---

## 19. Простые замены рецептов (Recipe overrides)

Некоторые рецепты Create предполагают наличие ингредиентов, которых в TFC
нет вовсе (ванильные бочки, стандартные пластины) или они должны
использовать модовые tight sheets вместо тяжёлых plates. Для таких случаев
остаётся только простая замена одного-двух ingredients — отдельный JSON-файл
override-рецепта по пути оригинала в namespace источника
(`data/create/recipe/...`). Это тот же convention, что для переноса
milling/pressing/квен-моста — см. `feedback_recipe_override_convention.md`.

Сюда не пишутся:
- сложные рецепты-мосты (milling↔quern, spout+casting, anvil-совмещение) — у
  них свои подробные разделы выше;
- блокировка/скрытие рецептов (раздел 18);
- перенос recipes между namespace в рамках адаптации нового TFC-контента
  (tight sheets в Create pressing и т.п.) — это идёт в профильный plan
  (`plans/tight-sheets.md`, `plans/press-to-sheet.md`).

### Актуальный список

| Override | Заменено | На |
|---|---|---|
| `data/create/recipe/crafting/kinetics/fluid_tank.json` | `c:plates/copper` (Create plates) | `tfc_aeronautics:metal/tight_sheet/copper` |
| | `c:barrels/wooden` (minecraft barrels) | `tfc:barrels` |
| `data/create/recipe/crafting/kinetics/white_sail.json` | `create:andesite_alloy` + `minecraft:wool` + `c:rods/wooden` (pattern `WS/SA`) | `tfc_aeronautics:composite` + `tfc:cloths` + `tfc:lumber` (pattern `PC/CI`) |
| `data/create/recipe/crafting/logistics/andesite_funnel.json` | `minecraft:dried_kelp` | `tfc:cloths` |
| `data/create/recipe/crafting/logistics/andesite_tunnel.json` | `minecraft:dried_kelp` | `tfc:cloths` |
| `data/simulated/recipe/mechanical_crafting/plunger_launcher.json` | `minecraft:slime_ball` (ключ `P`) | `c:slimeballs` (тег; см. [раздел 20](#20-замена-slimeball-на-tfcglue)) |
| `data/create/recipe/crafting/kinetics/super_glue.json` | Create-рецепт `["AS","NA"]` с `c:slimeballs + c:nuggets/iron + c:plates/iron` — невозможен в TFC-сборке (iron-теги пусты) | shapeless `tfc_aeronautics:metal/tight_sheet/steel + tfc:glue` (см. [раздел 20](#20-замена-slimeball-на-tfcglue)) |
| `data/aeronautics/recipe/white_envelope.json` | shaped `["WS","SW"]` с `minecraft:white_wool + minecraft:stick` → 4 | shaped `["CCC","C C"," R "]`: 5× `#tfc:cloths` + `tfc:rope` (снизу-середка) → 8 `aeronautics:white_envelope`. Выход ×2: TFC-ткань реже ванильной шерсти. Требует shadow-тег `tfc:cloths` |
| `data/aeronautics/recipe/{color}_envelope.json` (×15) | shaped `["WS","SW"]` с `minecraft:<color>_wool + minecraft:stick` → 4 | shapeless: `aeronautics:white_envelope` + `minecraft:<color>_dye` → 1 `aeronautics:<color>_envelope` (перекрашивание через ванильные красители) |
| `data/aeronautics/recipe/deploying/deploying_envelope_{color}.json` (×16) | `create:deploying` с `minecraft:<color>_wool + minecraft:stick` → 3 | тень-отключение: оба ингредиента `minecraft:bedrock` (недобываем → рецепт фактически мёртв) |
| `data/create/recipe/crafting/kinetics/encased_chain_drive.json` | Create shapeless `andesite_casing` + 3× `c:nuggets/iron` — bypasses TFC-металлургию (iron-нугеты не требуют цепи) | shapeless `create:andesite_casing + create:shaft + tag:c:chains` (`show_notification: false`). Тег `c:chains` задан самим TFC и содержит 9 металлических цепей (bismuth_bronze, black_bronze, bronze, copper, wrought_iron, steel, black_steel, blue_steel, red_steel); ванльная железная цепь в тег не входит. Параллельно цинковый вариант `create:crafting/kinetics/encased_chain_drive_from_zinc` удалён через `BANNED_RECIPES` в `src/main/java/ru/tfc_aeronautics/recipe/RecipeRemoval.java` (по образцу `fluid_pipe`/`fluid_pipe_vertical`), чтобы chain drive добывался только через TFC-цепи |
| `data/create/recipe/crafting/kinetics/water_wheel.json` | Create `["SSS","SCS","SSS"]`: 8× `#minecraft:planks` + 1× `create:shaft` | TFC-style `["LPL","PAP","LPL"]`: 4× `#tfc:lumber` (углы) + 4× `#minecraft:planks` (бока) + 1× `create:shaft` (центр). Lumber — тег из 20 пород TFC, planks после TFC-override — тоже 20 TFC-пород (ванильные плахи TFC заменяет). Рецепт визуально повторяет TFC `tfc:wood/water_wheel/<wood>` (паттерн `LPL/PAP/LPL`), но принимает любое дерево и выдаёт `create:water_wheel` |
| `data/create/recipe/crafting/kinetics/rope_pulley.json` | Create 1×3: 1× `create:andesite_casing` + `#minecraft:wool` + `#c:plates/iron` → 1 | TFC-style 3×3 `RCR`/`RRR`/`RSR`: 1× `create:andesite_casing` (верх-середина) + 1× `tfc:metal/sheet/wrought_iron` (низ-середина) + 7× `tfc:rope` (остальные) → 1 `create:rope_pulley`. Мотивация: rope — естественный заменитель шерсти в TFC (плетёная верёвка); wrought iron sheet — кованый металл вместо Create-only iron plate. `show_notification: false` |
| `data/create/recipe/crafting/kinetics/whisk.json` | Create `[" C ","SCS","SSS"]` с `create:andesite_alloy` + `#c:plates/iron` | TFC-style ромб `[" R ","R R"," R "]`: 4× `tfc:metal/rod/wrought_iron` (стержни кованого железа по четырём сторонам, углы и центр пусты) → 1 `create:whisk`. `show_notification: false` (structural reshape). Шейдинг-тегов не требуется: `tfc:metal/rod/wrought_iron` — прямой item-id. Advancement `data/create/advancement/.../whisk.json` ссылается на тот же `create:crafting/kinetics/whisk`, поэтому засчитывается без правок |
| `data/create/recipe/crafting/kinetics/propeller.json` | Create `[" S ","SCS"," S "]` с `create:andesite_alloy` + `#c:plates/iron` — невозможен в TFC (andesite_alloy Create-only, `c:plates/iron` пуст) | TFC-style `["S S"," R ","S S"]`: 4× `#tfc_aeronautics:iron_sheet` (углы; тег покрывает `create:iron_sheet`, `tfc:metal/sheet/wrought_iron`, `tfc_aeronautics:metal/tight_sheet/steel`) + 1× `tfc:metal/rod/wrought_iron` (центр) → 2 `create:propeller`. `show_notification: false`. Шейдинг-тегов не требуется. Recipe-id `create:crafting/kinetics/propeller` сохраняется, advancement Create засчитывается без правок. Раньше параллельно существовал `data/tfc_aeronautics/recipe/crafting/kinetics/steel_propeller.json` — после merge тега удалён, стальной пропеллер доступен через этот же рецепт |
| ~~`data/tfc_aeronautics/recipe/crafting/kinetics/steel_propeller.json`~~ | (был: параллельный вариант) | **удалён** в рамках merge'а через тег `tfc_aeronautics:iron_sheet` (см. предыдущую строку) |
| `data/create/recipe/crafting/kinetics/goggles.json` | Create shaped `[" S ","GPG"]` с `c:glass_blocks` + `c:plates/gold` + 1× `c:strings` | TFC-style шлем 3×3 `["SSS","S S","LPL"]`: 5× `c:strings` (контур шлема: 3 в ободе купола сверху + 2 по бокам, центр пуст — отверстие под линзы) + 2× `tfc:lens` (глаза, TFC glassworking) + 1× `tfc:metal/sheet/gold` (переносица, TFC anvil). `show_notification: false`. Шейдинг-тегов не требуется. Пустой слот — пробел, не `.` (1.21.1 парсер требует именно `' '`) |
| `data/create/recipe/crafting/kinetics/gearshift.json` | Create shapeless `andesite_casing` + `cogwheel` + tag `c:dusts/redstone` → 1 | shapeless `create:clutch` + `create:cogwheel` → 1. Мотивация: `clutch` уже содержит `andesite_casing` + `cogwheel`, поэтому это shortcut — экономит redstone и убирает необходимость собирать andesite_casing руками в TFC. Recipe-id сохраняется, advancement Create засчитывается без правок |
| `data/simulated/recipe/throttle_lever.json` | Simulated shaped 1×2 `["S", "B"]` с `minecraft:stick` (S) + `create:brass_casing` (B) → 1 | тот же pattern, ключ `S = #c:rods/wooden` → 1 `simulated:throttle_lever`. Мотивация: `minecraft:stick` в TFC-сборке труднодоступен (knapping, не базовый ресурс); `#c:rods/wooden` — common-тег из 20 TFC-twigs (`tfc:wood/twig/<wood>`), естественная «любая палка» в TFC-контексте. Прецедент — `create:crafting/kinetics/analog_lever` в самом Create использует тот же тег. `show_notification: false` (конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `simulated`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `#c:rods/wooden` — common-тег из датапака TFC. Recipe-id `simulated:throttle_lever` сохраняется, advancement `data/simulated/advancement/recipes/misc/throttle_lever.json` ссылается на тот же id — засчитывается без правок |
| `data/simulated/recipe/directional_gearshift.json` | Simulated shapeless `create:andesite_casing` + `create:cogwheel` + `minecraft:redstone_torch` + `create:shaft` → 1 | shapeless `create:clutch` + `create:gearshift` + tag `c:dusts/redstone` → 2. Мотивация: directional_gearshift = clutch + gearshift + redstone, поэтому собираем из тех же компонент вместо 4 разнородных. Выход ×2 — clutch и gearshift сами по себе дорогие, directional_gearshift — их сборка. Recipe-id сохраняется, advancement Simulated засчитывается без правок |
| `data/simulated/recipe/physics_assembler.json` | Simulated shaped `["   "," N ","ARA"]` с `create:andesite_alloy` (A) + `minecraft:lever` (N) + `create:andesite_casing` (R) → 1 | тот же pattern, ключ `A = tfc_aeronautics:composite` → 1 `simulated:physics_assembler`. Мотивация: `create:andesite_alloy` в TFC-сборке недоступен (Create-only сплав, циклически требует mechanical mixer); `tfc_aeronautics:composite` — наш аналог через TFC barrel-рецепт `data/tfc_aeronautics/recipe/barrel/dry_composite.json`. Тот же свап, что у `hand_crank.json` / `piston_extension_pole.json` / `linear_chassis.json` / `radial_chassis.json` / `crushing_wheel.json`. `show_notification: false`. **Ветка 1** скилла `recipe-override` (recipe-id в namespace `simulated`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: все 3 ingredient'а — прямые item-id. Recipe-id `simulated:physics_assembler` сохраняется, advancement `data/simulated/advancement/recipes/misc/physics_assembler.json` засчитывается без правок |
| `data/simulated/recipe/white_nameplate.json` | Simulated `minecraft:crafting_shapeless`: `minecraft:paper` + `minecraft:stick` + `create:andesite_alloy` → 4 `simulated:white_nameplate` (recipe-id `simulated:white_nameplate`). В TFC-сборке мёртв: `create:andesite_alloy` — Create-only сплав, требует mechanical press | тот же `minecraft:crafting_shapeless`, заменён **только** последний ингредиент: `tfc_aeronautics:composite` (промкомпозит, barrel-рецепт `data/tfc_aeronautics/recipe/barrel/dry_composite.json`). Pattern, `category` и count не тронуты — pure ingredient swap, без reshape. Мотивация: тот же свап, что у `hand_crank.json` / `piston_extension_pole.json` / `linear_chassis.json` / `radial_chassis.json` / `crushing_wheel.json` / `physics_assembler.json` / `steam_vent.json`. `show_notification: false` (конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `simulated`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: все 3 ingredient'а — прямые item-id. Recipe-id `simulated:white_nameplate` сохраняется; 15 dye-конверсий `crafting/<color>_nameplate_from_other_nameplate.json` (тег `simulated:nameplate_items` + тег `c:dyes/<color>`) не трогаем — andesite_alloy в них нет, это чистый перекрашивающий контур |
| `data/simulated/recipe/navigation_table.json` | Simulated shaped 1×3 `["S","P","B"]` с `create:brass_sheet` (S) + `create:precision_mechanism` (P) + `create:brass_casing` (B) → 1 | тот же pattern, ключ `S = tfc:metal/sheet/brass` → 1 `simulated:navigation_table`. Мотивация: `create:brass_sheet` — Create-only латунный лист (производится mechanical press из латунного слитка, недостижим в TFC-базовой сборке); `tfc:metal/sheet/brass` — стандартный TFC-латунный лист через anvil (естественная TFC-металлургия). Тот же свап, что у `redstone_accumulator.json`. `show_notification: false`. **Ветка 1** скилла `recipe-override` (recipe-id в namespace `simulated`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: все 3 ingredient'а — прямые item-id. Recipe-id `simulated:navigation_table` сохраняется, advancement Simulated засчитывается без правок |
| `data/tfc_aeronautics/recipe/kinetics/clutch.json` | Create shapeless `create:andesite_casing` + `create:shaft` + tag `c:dusts/redstone` → 1 | shaped 3×3 `LCL`/`MSR`/`LCL`: 4× `#tfc:lumber` (углы) + 2× `create:andesite_casing` + 1× `tfc:brass_mechanisms` (центр) + 1× `create:shaft` + 1× tag `c:dusts/redstone` → 2 `create:clutch`. Мотивация: оригинал слишком дёшев (3 ингредиента, count 1); TFC-латунный механизм в центре + доски по углам дают механически осмысленный craft в TFC-контексте, count=2 компенсирует трёх-шаговый anvil-recipe для `brass_mechanisms`. `show_notification: false` (structural reshape). Шейдинг-тегов не требуется. **Ветка 2** скилла `recipe-override` — оригинал `create:crafting/kinetics/clutch` (recipe-id из пути `data/create/recipe/crafting/kinetics/clutch.json`) запрещён через `BANNED_RECIPES` в `src/main/java/ru/tfc_aeronautics/recipe/RecipeRemoval.java` |
| `data/create/recipe/crafting/kinetics/hand_crank.json` | Create shaped `["CCC", "  A"]` с 3× `#minecraft:planks` + 1× `create:andesite_alloy` → 1 | shaped `["CCC", "  A"]` с теми же ключами: `C = #tfc:lumber` + `A = tfc_aeronautics:composite` → 1 `create:hand_crank`. Мотивация: в TFC-сборке `#minecraft:planks` — это TFC-плахи (blocks), игроку нужны обработанные lumber-предметы как items. `tfc_aeronautics:composite` (Industrial Composite / Промышленный композит) — наш аналог `andesite_alloy`, производится barrel-рецептом `data/tfc_aeronautics/recipe/barrel/dry_composite.json`. Pattern и аутпут неизменны — простой sub-recipe override, не TFC-style reshape. `show_notification: false`. **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `#tfc:lumber` уже в датапаке TFC (20 пород) и использован в 3 других наших override-рецептах (`clutch.json`, `water_wheel.json`, `white_sail.json`), `tfc_aeronautics:composite` — прямой item-id |
| `data/create/recipe/crafting/kinetics/display_board.json` | Create shaped `["PAP"]` с `P = create:andesite_alloy` + `A = create:electron_tube` → 2 `create:display_board` (recipe-id `create:crafting/kinetics/display_board`). В TFC-сборке мёртв: `andesite_alloy` — Create-only сплав, циклически требует mechanical mixer | тот же pattern, ключ `P = tfc_aeronautics:composite` (ключ `A = create:electron_tube` без изменений; electron_tube уже overridden через sequenced-assembly `data/tfc_aeronautics/recipe/sequenced_assembly/electron_tube.json`) → 2. Pattern, count, recipe-id, `category` не тронуты — pure ingredient swap, без reshape. Мотивация: тот же свап, что у `hand_crank.json` / `piston_extension_pole.json` / `linear_chassis.json` / `radial_chassis.json` / `white_sail.json` / `crushing_wheel.json`. `show_notification: false`. **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `tfc_aeronautics:composite` — прямой item-id из `composite/CompositeRegistration.java`, `create:electron_tube` — ингредиент, не требующий правок. Recipe-id `create:crafting/kinetics/display_board` сохраняется, advancement `data/create/advancement/recipes/misc/crafting/kinetics/display_board.json` засчитывается без правок |
| `data/create/recipe/crafting/kinetics/chute.json` | Create shaped 3×1 `A/I/A` с `#c:plates/iron` (A) + `#c:ingots/iron` (I) → 4 | shaped 3×1 `A/I/A`: 2× `tfc_aeronautics:metal/tight_sheet/wrought_iron` (A) + 1× `tfc:metal/ingot/wrought_iron` (I) → 4 `create:chute`. Мотивация: `c:plates/iron` и `c:ingots/iron` в TFC-сборке пусты; tight_sheet — наш аналог plate, TFC ingot — стандартный слиток. Pattern и аутпут неизменны — простой sub-recipe override, не TFC-style reshape. `show_notification: false`. **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: оба ingredient'а — прямые item-id. Параллельно добавлены `data/tfc_aeronautics/recipe/heating/chute.json` (chute → 75 мБ `tfc:metal/cast_iron` @ 1535°C, сохранение массы: 300 мБ → 4 chute → 75 мБ каждый) и `data/tfc_aeronautics/tfc/item_heat/chute.json` (`heat_capacity: 7.2`) — см. `plans/chute.md` |
| `data/tfc_aeronautics/recipe/anvil/bracket_{wrought_iron,steel,cast_iron}.json` (×3) | Create shaped `["SSS","PCP"]` с 3× `#c:nuggets/iron` (S) + 2× `#c:ingots/iron` (P) + 1× `create:andesite_alloy` (C) → 4 (recipe-id `create:crafting/kinetics/metal_bracket`) | TFC-наковальня per-металл: tag `c:ingots/wrought_iron` (tier 3) → 4 / `c:ingots/steel` (tier 4) → 8 / `c:ingots/cast_iron` (tier 0) → 2 `create:metal_bracket`. Прогрессия count (2 → 4 → 8) отражает «качество металла = выход»: cast_iron на любой наковальне минимум, steel на 4-tier максимум. Мотивация: в TFC-сборке оригинал мёртв (`c:ingots/iron` / `c:nuggets/iron` пусты, `andesite_alloy` — Create-only); скоба — кованая листовая заготовка, естественно идёт через TFC-наковальню. Per-metal tag вместо `c:ingots` umbrella исключает скобы из латуни/бронзы/меди. Bend-паттерн `["bend_last","bend_second_last"]` (2 сгиба) делает рецепт визуально отличимым в JEI от hit-паттерна `tight_sheet_*`. **Ветка 2** скилла `recipe-override` — оригинал `create:crafting/kinetics/metal_bracket` запрещён через `BANNED_RECIPES` в `src/main/java/ru/tfc_aeronautics/recipe/RecipeRemoval.java`. Шейдинг-тегов не требуется: per-metal subtag'и `c:ingots/<metal>` уже в датапаке TFC |
| `data/create/recipe/crafting/kinetics/fluid_valve.json` | Create shapeless `c:plates/iron` (пуст в TFC) + `create:fluid_pipe` → 1 | shaped `[" S ","PPP","   "]`: 1× `tfc_aeronautics:metal/tight_sheet/wrought_iron` (верх-середина) + 3× `create:fluid_pipe` (средний ряд) → 3 `create:fluid_valve`. Выход ×3 — логика «1 труба-сегмент = 1 клапан»: 3 трубы-сегмента + один общий кованый лист-перемычка = 3 готовых клапана. `show_notification: false`. **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: оба ingredient'а — прямые item-id |
| `data/create/recipe/crafting/kinetics/steam_whistle.json` | Create shaped `["P", "C"]` с `#c:plates/gold` (P) + `#c:ingots/copper` (C) → 1 | тот же pattern, ключи `P = #c:sheets/gold` + `C = #c:ingots/copper` → 1 `create:steam_whistle`. Мотивация: `c:plates/gold` в TFC-сборке содержит только `create:golden_sheet` (Create-only золотой лист, требует mechanical press); `c:sheets/gold` — common-тег золотых листов, в котором TFC регистрирует `tfc:metal/sheet/gold` (получается через TFC anvil из `c:double_ingots/gold`). Замена сохраняет семантику «любой золотой лист», но привязывает свисток к TFC-металлургическому пути — игроку больше не нужен Create-press. `show_notification: false` (конвенция проекта, как `wrench.json`). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `c:sheets/gold` — common-тег |
| `data/tfc_aeronautics/recipe/anvil/copper_valve_handle.json` | Create crafting_shaped `["CCC", " S "]` с `#c:plates/copper` (C) + `create:andesite_alloy` (S) → 1 (recipe-id `create:crafting/kinetics/copper_valve_handle`) | TFC-наковальня tier 1: `tfc:metal/rod/copper` → 1 `create:copper_valve_handle`. Rules `["bend_last", "draw_not_last", "upset_not_last"]` — последний удар всегда BEND (финальный изгиб ручки), среди двух предыдущих должны быть и DRAW (вытяжка), и UPSET (утолщение) — порядок этих двух свободный. Три разные операции (не «просто три удара»), с гибкостью в первой части последовательности. `apply_bonus: false`. Мотивация: в TFC-сборке оригинал мёртв (`c:plates/copper` пуст, `andesite_alloy` — Create-only); ручка клапана — кованое изделие из прутка: вытянуть, осадить конец, согнуть (по аналогии с `whisk.json` / `propeller.json` для wrought iron). **Ветка 2** скилла `recipe-override` — оригинал `create:crafting/kinetics/copper_valve_handle` запрещён через `BANNED_RECIPES` в `src/main/java/ru/tfc_aeronautics/recipe/RecipeRemoval.java`. Шейдинг-тегов не требуется: `tfc:metal/rod/copper` — прямой item-id |
| `data/create/recipe/crafting/kinetics/piston_extension_pole.json` | Create shaped `["P","A","P"]` с `P = #minecraft:planks` + `A = create:andesite_alloy` → 8 | тот же pattern, ключи `P = #tfc:lumber` + `A = tfc_aeronautics:composite` → 2 `create:piston_extension_pole`. Pattern и серилизатор (`crafting_shaped`) неизменны — простой sub-recipe override в духе `hand_crank.json`. Выход снижен 8 → 2 (4× удорожание по материалу): piston_extension_pole — mid-game kinetic-компонент, и в TFC-сборке `#tfc:lumber` (обработанные доски как items) и `tfc_aeronautics:composite` (Industrial Composite — аналог `andesite_alloy`, two-step stamping + barrel) реже ванильных planks/Create-альяжа, поэтому «2 штуки за один крафт» балансит стоимость. `show_notification: false`. **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `#tfc:lumber` — стандартный тег TFC (20 пород), `tfc_aeronautics:composite` — прямой item-id |
| `data/create/recipe/crafting/kinetics/linear_chassis.json` | Create shaped `[" P ","LLL"," P "]` с `create:andesite_alloy` (P, 2 шт.) + `#minecraft:logs` (L, 3 шт.) → 3 `create:linear_chassis` | тот же pattern, ключ `P = tfc_aeronautics:composite` → 3 `create:linear_chassis`. Мотивация: `create:andesite_alloy` в TFC-сборке недоступен (Create-only сплав, циклическая зависимость от mechanical mixer); `tfc_aeronautics:composite` — наш аналог, TFC barrel-рецепт `data/tfc_aeronautics/recipe/barrel/dry_composite.json`. Тот же свап, что у `hand_crank.json` / `piston_extension_pole.json`. `show_notification: false`. **Ветка 1** скилла `recipe-override` (без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `#minecraft:logs` уже в датапаке, `tfc_aeronautics:composite` — прямой item-id |
| `data/create/recipe/crafting/kinetics/radial_chassis.json` | Create shaped `[" L ","PLP"," L "]` с `create:andesite_alloy` (P, 1 шт.) + `#minecraft:logs` (L, 4 шт.) → 3 `create:radial_chassis` | тот же pattern, ключ `P = tfc_aeronautics:composite` → 3 `create:radial_chassis`. Мотивация: `create:andesite_alloy` в TFC-сборке недоступен (Create-only сплав, циклически зависит от andesite_alloy через mixer); `tfc_aeronautics:composite` (Industrial Composite) — наш аналог, TFC barrel-рецепт `data/tfc_aeronautics/recipe/barrel/dry_composite.json`. Тот же свап, что у `hand_crank.json` / `piston_extension_pole.json` / `linear_chassis.json`. `show_notification: false`. **Ветка 1** скилла `recipe-override` (без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `#minecraft:logs` уже в датапаке, `tfc_aeronautics:composite` — прямой item-id из `composite/CompositeRegistration.java`. Recipe-id `create:crafting/kinetics/radial_chassis` сохраняется, advancement Create засчитывается без правок |
| `data/create/recipe/crafting/kinetics/cart_assembler.json` | Create shaped 2×3 `["CRC","L L"]` с `create:andesite_alloy` (C) + `#minecraft:logs` (L) + `#c:dusts/redstone` (R) → 1 `create:cart_assembler` (recipe-id `create:crafting/kinetics/cart_assembler`) | тот же pattern `["CRC","L L"]`, заменён **только** ключ `C`: `tfc_aeronautics:composite` (C) + `#minecraft:logs` (L) + `#c:dusts/redstone` (R) → 1 `create:cart_assembler`. Pattern, count, recipe-id, `category` не тронуты — pure ingredient swap, без reshape. Мотивация: `create:andesite_alloy` в TFC-сборке недоступен (Create-only сплав, циклически требует mechanical mixer); `tfc_aeronautics:composite` (Industrial Composite) — наш аналог, TFC barrel-рецепт `data/tfc_aeronautics/recipe/barrel/dry_composite.json`. Тот же свап, что у `hand_crank.json` / `piston_extension_pole.json` / `linear_chassis.json` / `radial_chassis.json` / `crushing_wheel.json` / `adjustable_burner.json` / `steam_vent.json`. `show_notification: false` (конвенция проекта для всех sub-recipe overrides — memory `feedback_show_notification_false.md`). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`) — файл по тому же пути затеняет Create-овский рецепт автоматически (конвенция: `feedback_recipe_override_convention.md`). Шейдинг-тегов не требуется: `#minecraft:logs` уже в датапаке (20 TFC-пород), `#c:dusts/redstone` — common-тег, `tfc_aeronautics:composite` — прямой item-id из `composite/CompositeRegistration.java:28`. Recipe-id `create:crafting/kinetics/cart_assembler` сохраняется, advancement Create (если есть) ссылается на тот же id — засчитывается без правок |
| `data/create/recipe/crafting/kinetics/mechanical_piston.json` | Create shaped 3×1 `["B","C","I"]`: 1× `#minecraft:wooden_slabs` (B) + 1× `create:andesite_casing` (C) + 1× `create:piston_extension_pole` (I) → 1 `create:mechanical_piston` | TFC-style shaped 3×3 `[" P ","MCS"," E "]`: 1× `#minecraft:wooden_slabs` (P, верх-середина) + 1× `tfc:brass_mechanisms` (M, средний ряд левый) + 1× `create:andesite_casing` (C, центр) + 1× `create:shaft` (S, средний ряд правый) + 1× `create:piston_extension_pole` (E, низ-середина) → 1 `create:mechanical_piston`. Мотивация: оригинал — 3 разнородных компонента в столбик без внутренней структуры; TFC-style 3×3 «бутерброд» отражает устройство пистона: casing + shaft в центре образуют кинематическое ядро, `tfc:brass_mechanisms` слева (точный латунный интерфейс — прецедент `clutch.json`), `piston_extension_pole` снизу (к нему крепится шток), деревянный полублок сверху (декоративная «опора»). Латунный механизм — 3-шаговый anvil-recipe в TFC. `show_notification: false` (structural reshape). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `#minecraft:wooden_slabs` TFC re-defines под 20 TFC plank slabs (см. `code_references/TerraFirmaCraft/src/generated/resources/data/minecraft/tags/item/wooden_slabs.json`), `tfc:brass_mechanisms` — прямой item-id. Recipe-id `create:crafting/kinetics/mechanical_piston` сохраняется, advancement Create засчитывается без правок. Пустой слот — пробел `" "`, не `.` (1.21.1 парсер требует именно `' '`). Sticky mechanical_piston — отдельный рецепт (`data/create/recipe/crafting/kinetics/sticky_mechanical_piston.json`), этот override на sticky-путь не влияет |
| `data/tfc_aeronautics/recipe/crafting/kinetics/mechanical_plough/{wrought_iron,steel}.json` | Create shaped `["III","AAA"," C "]` с 3× `c:plates/iron` (I) + 3× `create:andesite_alloy` (A) + 1× `create:andesite_casing` (C) → 1 (recipe-id `create:crafting/kinetics/mechanical_plough`) | Два параллельных shapeless: 1× `create:andesite_casing` + 1× `tfc:metal/hoe_head/wrought_iron` (вариант A) или 1× `tfc:metal/hoe_head/steel` (вариант B) → 1 `create:mechanical_plough`. Мотивация: в TFC-сборке оригинал мёртв (`c:plates/iron` пуст по TFC-конвенции — металл идёт через `c:plates/<metal>` и `tfc:metal/sheet/<metal>`, `andesite_alloy` — Create-only сплав, требующий mechanical mixer); плуг — сельхоз-инструмент, головка мотыги в качестве режущего элемента семантически точна (нижняя лопасть = подрезающий нож крупнее мотыги), andesite_casing — рама и крепление кинематики. Wrought iron и steel — два TFC-тира, оба дают рабочий плуг; bronze/copper намеренно не включены (по запросу пользователя «железо или сталь»). `show_notification: false`. **Ветка 2** скилла `recipe-override` — оригинал `create:crafting/kinetics/mechanical_plough` запрещён через `BANNED_RECIPES` в `src/main/java/ru/tfc_aeronautics/recipe/RecipeRemoval.java`. Шейдинг-тегов не требуется: `create:andesite_casing`, `tfc:metal/hoe_head/wrought_iron` / `tfc:metal/hoe_head/steel` — прямые item-id |
| `data/create/recipe/crafting/kinetics/item_vault.json` | Create shaped 3×1 `B/C/B` с `#c:plates/iron` (B) + `#c:barrels/wooden` (C) → 1 | тот же pattern: 1× `#tfc_aeronautics:iron_sheet` (B; тег покрывает `create:iron_sheet`, `tfc:metal/sheet/wrought_iron`, `tfc_aeronautics:metal/tight_sheet/steel`) + 1× tag `#c:chests/wooden` (C, готовый common-тег: 20 TFC chest + 20 TFC trapped chest) → 1 `create:item_vault`. Мотивация: `#c:plates/iron` и `#c:barrels/wooden` в TFC-сборке пусты / не-TFC; «любой сундук из TFC» вместо бочки — по запросу пользователя. `show_notification: false`. **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `#c:chests/wooden` — common-тег. Recipe-id `create:crafting/kinetics/item_vault` сохраняется, advancement Create засчитывается без правок. Раньше параллельно существовал `data/tfc_aeronautics/recipe/crafting/kinetics/item_vault_steel_tight.json` — после merge тега удалён, стальной вариант доступен через этот же рецепт |
| ~~`data/tfc_aeronautics/recipe/crafting/kinetics/item_vault_steel_tight.json`~~ | (был: параллельный вариант) | **удалён** в рамках merge'а через тег `tfc_aeronautics:iron_sheet` (см. предыдущую строку) |
| `data/create/recipe/crafting/kinetics/nozzle.json` | Create shaped `[" S "," C ","SSS"]` с `create:andesite_alloy` + `#minecraft:wool` → 1 | TFC-style shaped 3×3 `["CCC","CCC","SSS"]`: 6× `#tfc:cloths` (2 верхних ряда) + 3× `tfc:metal/sheet/wrought_iron` (нижний ряд) → 3 `create:nozzle`. Мотивация: `#minecraft:wool` в TFC-сборке пуст, `andesite_alloy` — Create-only сплав; `tfc:cloths` (наш shadow burlap/wool/silk) — естественный TFC-аналог шерсти как фильтрующего слоя в пневматике; `tfc:metal/sheet/wrought_iron` — кованый железный каркас. Выход ×3 — компенсация за дорогие ингредиенты. `show_notification: false`. **Ветка 1** скилла `recipe-override` (без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `#tfc:cloths` уже зашаден. Recipe-id сохраняется, advancement Create засчитывается без правок |
| `data/create/recipe/mechanical_crafting/crushing_wheel.json` | Create mechanical_crafting 5×5 `[" AAA ","AAPAA","APSPA","AAPAA"," AAA "]`: 1× `#minecraft:planks` (P, центр) + 8× `create:andesite_alloy` (A) + 16× tag `c:stones` (S) → 2 `create:crushing_wheel` | TFC-style 5×5 `[" SSS ","SAPAS","SPsPS","SAPAS"," SSS "]`: 1× `create:shaft` (s, центр; в оригинале этого ключа не было — добавлен как кинематическое ядро колеса) + 4× `#minecraft:planks` (P, прокладки между камнем и композитом — 4 диагональных пары: A/P и P/A) + 8× `tfc_aeronautics:composite` (A, спицы) + 12× tag `c:stones` (S, обод: 4 в углах + 4 в нижне-верхних боковинах + 4 в верхне-нижних боковинах). Мотивация: `create:andesite_alloy` в TFC-сборке недоступен (Create-only сплав, циклически требует mechanical mixer); `tfc_aeronautics:composite` (Industrial Composite) — наш аналог, TFC barrel-рецепт `data/tfc_aeronautics/recipe/barrel/dry_composite.json`. Тот же свап, что у `hand_crank.json` / `piston_extension_pole.json` / `linear_chassis.json` / `radial_chassis.json`. Структурно — **TFC-style reshape**: другой паттерн (5×5 «колесо» с явным валом в центре, а не плотный диск) и явное кинематическое ядро. Аутпут `create:crushing_wheel` × 2 не изменился. `show_notification: false`. **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `#minecraft:planks` уже в датапаке (20 TFC-плах после TFC-override), `c:stones` — common-тег, `create:shaft` / `tfc_aeronautics:composite` — прямые item-id. **Внимание к ключам**: `S` (заглавная) = `c:stones`, `s` (строчная) = `create:shaft` — оба присутствуют в `key`, различаются только регистром, что и нужно для pattern'а |
| `data/create/recipe/item_application/railway_casing.json` | Create item_application: 1× `create:brass_casing` (слот станка) + tag `c:plates/obsidian` (в TFC-сборке сводится к `create:sturdy_sheet`, Create-only обсидиановый лист, требует mechanical press — недостижимо в TFC) → 1 `create:railway_casing` | тот же item_application: 1× `create:brass_casing` (слот станка) + 1× `tfc_aeronautics:metal/tight_sheet/steel` (в руке) → 1 `create:railway_casing`. Мотивация: tight_sheet/steel — аэронавтический лист (100 мБ vs 200 мБ для обычного `tfc:metal/sheet/steel`), естественно ложится в TFC-металлургический путь (tier 4 steel) и семантически точен как «обшивка рельсов» (railway_casing — каркас железнодорожного полотна Create). `show_notification: false`. **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: оба ingredient'а — прямые item-id |
| `data/create/recipe/crafting/kinetics/schedule.json` | Create shapeless: tag `c:plates/obsidian` (= `create:sturdy_sheet` в Create 6.0.11) + `minecraft:paper` → 4 `create:schedule` | тот же shapeless: 1× `tfc_aeronautics:metal/tight_sheet/steel` + 1× `minecraft:paper` → 4 `create:schedule`. Мотивация: тот же tag `c:plates/obsidian` → tight_sheet/steel свап, что у `railway_casing.json` (один и тот же недостижимый в TFC tag → стальной тонкий лист). tight_sheet/steel семантически точен как «жёсткая обложка» бумажного расписания поезда, лежит в TFC-металлургическом пути (tier 4 steel через TFC anvil или pressing). `show_notification: false`. **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: оба ingredient'а — прямые item-id. Caveat: advancement `data/create/advancement/recipes/misc/crafting/kinetics/schedule.json` содержит `has_item` на `#c:plates/obsidian` в AND с `has_the_recipe` — после override триггер `has_item` не сработает, «recipe unlocked» toast может не появиться (типичный side-effect override-рецептов; прецедент `gearshift.json`, `rope_pulley.json`, `transmitter.json`) |
| `data/create/recipe/crafting/materials/transmitter.json` | Create shaped 3×3 ` N / LLL /  R` с `c:plates/copper` (L, 3 шт.) + `minecraft:lightning_rod` (N) + tag `c:dusts/redstone` (R) → 1 `create:transmitter`. В TFC-сборке фактически мёртв: `minecraft:lightning_rod` — сезонный предмет из trial chambers (1.21+, не имеет TFC-аналога), `c:plates/copper` — Create-only plates (в TFC-сборке пуст) | shapeless: 1× `tfc_aeronautics:metal/tight_sheet/copper` + 1× `minecraft:redstone` → 1 `create:transmitter`. Мотивация: в TFC-сборке tight_sheet/copper — естественный медный лист (из TFC anvil или pressing `data/tfc_aeronautics/recipe/pressing/tight_sheet_copper.json`), `minecraft:redstone` — стандартный ванильный пылевидный редстоун. Shapeless-формат вместо shaped 3×3: «медная обмотка + редстоун-источник» — два ингредиента без пространственного порядка, что семантически точно отражает устройство transmitter (плоская плата с двумя контактами). `show_notification: false`. **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES` — станок тот же, верстак; меняется только serializer `crafting_shaped → crafting_shapeless`). Шейдинг-тегов не требуется: оба ingredient'а — прямые item-id |
| `data/tfc_aeronautics/recipe/anvil/brass_hand.json` | Create shaped `[" A ","BBB"," B "]` с `create:andesite_alloy` (A, 1 шт.) + tag `c:plates/brass` (B, 3 шт.) → 1 `create:brass_hand` (recipe-id `create:crafting/kinetics/brass_hand`). В TFC-сборке мёртв: `andesite_alloy` — Create-only сплав (требует mechanical mixer); `c:plates/brass` — общий тег латунных пластин | TFC-наковальня tier 2: tag `c:ingots/brass` → 1 `create:brass_hand`. Rules `["bend_last","draw_second_last","hit_third_last"]` + `apply_bonus: true` (семантическая последовательность: HIT → DRAW → BEND — расплющить слиток в плоскую заготовку → вытянуть «пальцы» → согнуть в форму хвата). Отличается от `wrench_head_brass.json` (3×HIT) и `copper_valve_handle.json` (DRAW → UPSET → BEND из прутка). Мотивация: brass_hand — кованая латунная заготовка; латунь tier 2 = латунная наковальня (`tfc:metal/anvil/brass`). **Ветка 2** скилла `recipe-override` — оригинал `create:crafting/kinetics/brass_hand` запрещён через `BANNED_RECIPES` в `src/main/java/ru/tfc_aeronautics/recipe/RecipeRemoval.java`. Шейдинг-тегов не требуется: `c:ingots/brass` — common-тег (содержит `tfc:metal/ingot/brass` и `create:brass_ingot`). Recipe-id **новый** (`tfc_aeronautics:anvil/brass_hand`), advancement Create по этому пути **не** засчитывается (компромисс Datapack, как у `copper_valve_handle.json` / `mechanical_plough/*.json`) |
| `data/create/recipe/crafting/logistics/packager.json` | Create shaped 3×3 `[" C ","CAC","RCR"]`: A=`create:cardboard_block` (центр, 1×) + C=`#c:ingots/iron` (4× — крестом вокруг центра) + R=`#c:dusts/redstone` (2× — нижние углы) → 1 `create:packager` (recipe-id `create:crafting/logistics/packager`). В TFC-сборке мёртв: `c:ingots/iron` пуст для TFC-wrought_iron_sheet (TFC хранит металлы в `tfc:metal/<form>/<type>` и не регистрирует листы в common-тегах `c:plates/*`); `c:dusts/redstone` для `minecraft:redstone` избыточно толерантен (тянет любые модовые «dust» аналоги) | TFC-style shaped 3×2 `["SCS","R R"]`: S=`#tfc_aeronautics:iron_sheet` (2×; тег покрывает `create:iron_sheet`, `tfc:metal/sheet/wrought_iron`, `tfc_aeronautics:metal/tight_sheet/steel`) + C=`create:cardboard_block` (1×) + R=`minecraft:redstone` (2×) → 1 `create:packager`. Мотивация: фиксируем точные ингредиенты — лист через тег (wrought iron / сталь / Create-iron) по двум верхним углам решётки, картонный блок в центре, ванильный редстоун по нижним углам. Pattern сжат с 3×3 до 3×2 (3 железные плиты → 2 кованых листа, логичнее для «корпуса» packager'а). `show_notification: false` (конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: все id — прямые item-id / common-тег. Recipe-id `create:crafting/logistics/packager` сохраняется, advancement `data/create/advancement/recipes/misc/crafting/logistics/packager.json` ссылается на тот же id — засчитывается без правок. Раньше параллельно существовал `data/tfc_aeronautics/recipe/crafting/logistics/packager_steel_tight.json` — после merge тега удалён, стальной вариант доступен через этот же рецепт |
| ~~`data/tfc_aeronautics/recipe/crafting/logistics/packager_steel_tight.json`~~ | (был: параллельный вариант) | **удалён** в рамках merge'а через тег `tfc_aeronautics:iron_sheet` (см. предыдущую строку) |
| `data/create/recipe/crafting/logistics/redstone_contact.json` | Create shaped 3×3 `[" S ","CWC","CCC"]` с 1× `#c:plates/iron` (S) + 1× tag `c:dusts/redstone` (W) + 7× `minecraft:cobblestone` (C) → 2 (recipe-id `create:crafting/logistics/redstone_contact`). В TFC-сборке `c:plates/iron` пуст — оригинал мёртв | TFC-style shaped 1×3 `["S","R","C"]`: 1× `tfc_aeronautics:metal/tight_sheet/wrought_iron` (S) + 1× tag `c:dusts/redstone` (R) + 1× tag `c:cobblestones` (C) → 2 `create:redstone_contact`. Мотивация: `c:plates/iron` в TFC-сборке пуст; `tfc_aeronautics:metal/tight_sheet/wrought_iron` — кованый железный лист из TFC anvil или pressing; `c:cobblestones` — common-тег булыжника (прецедент `sticker.json` в самом Create). Pattern сжат с 3×3 до 1×3 — redstone_contact это маленькая релейная плата, полоска «лист-контакт → редстоун → булыжник-подложка» семантически точнее, чем 9-блоковый «крест». Выход ×2 сохранён как в оригинале. `show_notification` опущен (как у `andesite_funnel.json` — соседнего override в `crafting/logistics/`). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется. Recipe-id `create:crafting/logistics/redstone_contact` сохраняется, advancement Create засчитывается без правок |
| `data/create/recipe/sequenced_assembly/precision_mechanism.json` | Create `create:sequenced_assembly` (5 циклов): 1× `c:plates/gold` (вход) + 3 шага деплоера (cogwheel → large_cogwheel → `c:nuggets/iron`), 9 результатов в `results[]` с суммарным шансом 28 у побочек (iron_ingot, clock, gold_nugget, shaft, crushed_raw_gold, golden_sheet, andesite_alloy, cogwheel) против 120 у `create:precision_mechanism` (≈81% успеха) | тот же `create:sequenced_assembly` (3 цикла): 1× `tfc_aeronautics:metal/tight_sheet/steel` (вход) + 3 шага деплоера (cogwheel → large_cogwheel → `tfc:metal/chain/copper`), 1 результат в `results[]` (`create:precision_mechanism` без `chance` → дефолт 1.0 → **100% гарантия**). Мотивация: `c:plates/gold` в TFC-сборке фактически мёртв (содержит только `create:golden_sheet` — Create-only лист, требует mechanical press); `tfc_aeronautics:metal/tight_sheet/steel` — аэронавтический стальной лист (100 мБ, tier 4 steel через TFC anvil или pressing), естественно ложится в TFC-металлургический путь. Iron nugget (`c:nuggets/iron` пуст в TFC) заменён на `tfc:metal/chain/copper` — медная цепь TFC, базовый TFC-металл. Сокращение 5 → 3 циклов убирает два лишних круга cogwheel/large_cogwheel, побочный дроп полностью убран (precision_mechanism = точный механизм, лишний мусор не нужен). `show_notification: false` (structural reshape). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `tfc_aeronautics:metal/tight_sheet/steel` — наш прямой item-id (`src/main/java/ru/tfc_aeronautics/metal/TightSheet.java:35`), `tfc:metal/chain/copper` — TFC-форма `chain` для меди (literal item, не тег), `create:cogwheel` / `create:large_cogwheel` / `create:incomplete_precision_mechanism` — Create items. Recipe-id `create:sequenced_assembly/precision_mechanism` сохраняется |
| `data/create/recipe/crafting/kinetics/mechanical_crafter.json` | Create shaped 1×3 `["B","C","R"]`: 1× `create:electron_tube` (B) + 1× `create:brass_casing` (C) + 1× `minecraft:crafting_table` (R) → 3 `create:mechanical_crafter` | тот же pattern, ключ `R = #tfc:workbenches` → 3 `create:mechanical_crafter`. Мотивация: `minecraft:crafting_table` в TFC-мире выпадает из стилистики — 20 TFC-вариантов верстака (`tfc:wood/workbench/<wood>`), объединённых в `tfc:workbenches`, естественно заменяют его. По запросу пользователя vanilla crafting_table в этом рецепте использоваться не должен (только TFC workbenches). `show_notification: false` (конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `#tfc:workbenches` — стандартный tag из датапака TFC (20 пород). Recipe-id `create:crafting/kinetics/mechanical_crafter` сохраняется, advancement Create засчитывается без правок |
| `data/simulated/recipe/sequenced_assembly/engine_assembly.json` | Simulated `create:sequenced_assembly` (8 циклов): `create:iron_sheet` (вход) + 2 шага (`create:cutting` → `create:pressing`); results: `simulated:engine_assembly` chance=50, `create:iron_sheet`=16, `minecraft:iron_nugget`=15, `create:industrial_iron_block`=10, `minecraft:iron_bars`=8, `minecraft:iron_helmet` (no-chance fallback) | тот же `create:sequenced_assembly` (8 циклов): `tfc_aeronautics:metal/tight_sheet/steel` (вход); results: `simulated:engine_assembly` chance=75, `tfc_aeronautics:metal/tight_sheet/steel` chance=15 (возврат входа при неудаче), `create:industrial_iron_block` chance=10. Мусорные выходы `iron_nugget`/`iron_bars`/`iron_helmet` удалены. Мотивация: TFC-интеграция через tight_sheet/steel (наш аэронавтический стальной лист); сумма chance-весов 100 → ровно 75% успеха; при неудаче возвращается входной материал (semantic match с оригиналом, где `iron_sheet` был «возвратом входа»). `show_notification: false` (конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `simulated`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: все id — прямые item-id. Recipe-id `simulated:sequenced_assembly/engine_assembly` сохраняется |
| `data/simulated/recipe/sequenced_assembly/gyroscopic_mechanism.json` | Simulated `create:sequenced_assembly` (5 циклов): `create:iron_sheet` (вход) + 3 шага деплоера (cogwheel → shaft → `create:brass_nugget`); results: `simulated:gyroscopic_mechanism` chance=200, `create:iron_sheet`=8, `create:andesite_alloy`=8, `create:brass_nugget`=3, `create:crushed_raw_iron`=2, `minecraft:compass` (no-chance fallback) | тот же `create:sequenced_assembly` (3 цикла): `tfc_aeronautics:metal/tight_sheet/wrought_iron` (вход); sequence: cogwheel → shaft → `tfc:metal/chain/copper` (шаг 3 заменён с `brass_nugget`); results: только `simulated:gyroscopic_mechanism` chance=200, побочный дроп полностью убран. Мотивация: `create:iron_sheet` и `create:brass_nugget` — Create-only металлы, недостижимые в TFC-мире (`c:nuggets/iron` пуст по TFC-конвенции); `tfc_aeronautics:metal/tight_sheet/wrought_iron` — кованый железный лист из TFC anvil/pressing; `tfc:metal/chain/copper` — нативный TFC-предмет (базовый TFC-металл). Сокращение 5 → 3 циклов убирает два лишних круга cogwheel/shaft/chain-copper, побочный дроп убран (gyroscopic_mechanism = точный механизм, лишний мусор не нужен). `show_notification: false` (конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `simulated`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `tfc_aeronautics:metal/tight_sheet/wrought_iron` — наш прямой item-id (`src/main/java/ru/tfc_aeronautics/metal/TightSheet.java`), `tfc:metal/chain/copper` — TFC-форма `chain` для меди (literal item, не тег). Recipe-id `simulated:sequenced_assembly/gyroscopic_mechanism` сохраняется |
| `data/simulated/recipe/optical_sensor.json` | Simulated shaped 3×3 `[" A "," C "," B "]`: 1× `minecraft:amethyst_shard` (A, верх-середина) + 1× `create:electron_tube` (C, центр) + 1× `create:brass_casing` (B, низ-середина) → 1 `simulated:optical_sensor` | тот же pattern, ключ `A = #tfc_aeronautics:gem` + `C = create:electron_tube` + `B = create:brass_casing` → 1 `simulated:optical_sensor`. Мотивация: `minecraft:amethyst_shard` в TFC-мире труднодоступен (ванильные аметистовые блоки растут только в `amethyst_geode` биомах, которых нет в TFC progression); замена на любой TFC-гем через наш umbrella-тег даёт реальный craft-путь через TFC-металлургию. 9 TFC gem item-id'ов в теге — все из `Ore.Type.GEM` enum: amethyst/diamond/emerald/lapis_lazuli/opal/pyrite/ruby/sapphire/topaz. `show_notification: false` (конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `simulated`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: тег `tfc_aeronautics:gem` создан в нашем namespace — `src/main/resources/data/tfc_aeronautics/tags/item/gem.json` (9 TFC gem item-id'ов, по запросу пользователя «пусть тег лежит в нашем namespace»). Recipe-id `simulated:optical_sensor` сохраняется, advancement Simulated (если есть) ссылается на тот же id — засчитывается без правок |
| `data/simulated/recipe/laser_sensor.json` | Simulated shaped 1×3 `["G","A","C"]` с `minecraft:tinted_glass` (G) + `#simulated:laser_point_lens` (A, сводится к `#c:gems/amethyst` — единственный item в теге) + `create:andesite_casing` (C) → 1 `simulated:laser_sensor` | тот же pattern, ключ `A = #tfc_aeronautics:gem` → 1 `simulated:laser_sensor`. Мотивация: `#simulated:laser_point_lens` фактически сводится к аметисту — в TFC-сборке аметист труднодоступен (нет `amethyst_geode`); замена на `#tfc_aeronautics:gem` (9 TFC-гемов) открывает craft-путь через TFC-металлургию (anvil). По образцу `optical_sensor.json` (тот же свап). `show_notification: false` (конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `simulated`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `#tfc_aeronautics:gem` уже создан в нашем namespace. Recipe-id `simulated:laser_sensor` сохраняется, advancement `data/simulated/advancement/recipes/misc/laser_sensor.json` ссылается на тот же id — засчитывается без правок |
| `data/simulated/recipe/laser_pointer.json` | Simulated shaped 1×3 `["A","T","C"]`: 1× `simulated:laser_point_lens` (A, тег → `#c:gems/amethyst` → `tfc:gem/amethyst` через TFC-шадow common-тега) + 1× `minecraft:redstone_torch` (T) + 1× `create:andesite_casing` (C) → 1 `simulated:laser_pointer` | тот же pattern, ключ `A = #tfc_aeronautics:gem` + `T = minecraft:redstone_torch` + `C = create:andesite_casing` → 1 `simulated:laser_pointer`. Мотивация: расширить пул линз с одного аметиста до всех 9 TFC-гемов (тег `tfc_aeronautics:gem` уже в нашем namespace, прецедент — `optical_sensor.json` / `laser_sensor.json` с той же подстановкой). В отличие от `optical_sensor.json` / `laser_sensor.json` оригинальный рецепт **не** мёртв в TFC-сборке — аметист достижим через shadow `c:gems/amethyst` (TFC подменяет common-тег на `tfc:gem/amethyst`); override здесь — улучшение доступности, а не фикс. `show_notification: false` (конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `simulated`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: тег `tfc_aeronautics:gem` уже создан в нашем namespace. Recipe-id `simulated:laser_pointer` сохраняется, advancement `data/simulated/advancement/recipes/misc/laser_pointer.json` ссылается на тот же id — засчитывается без правок. Тег `simulated:laser_point_lens` намеренно не трогаем (может использоваться в других местах Simulated; удалять чужой namespace-тег не вправе) |
| `data/simulated/recipe/velocity_sensor.json` | Simulated shaped 3×1 `["P","B","A"]`: 1× `create:propeller` (P) + 1× `minecraft:barrel` (B) + 1× `create:andesite_casing` (A) → 1 `simulated:velocity_sensor` (recipe-id `simulated:velocity_sensor`) | TFC-style shaped 3×3 `["l l","lpl","l l"]`: 8× `#tfc:lumber` (любой из 20 TFC-пород; углы с пустым центром) + 1× `create:propeller` (центр) → 1 `simulated:velocity_sensor`. Мотивация: выкидываем ванильный barrel и `create:andesite_casing` из крафта датчика скорости; TFC-lumber и Create-propeller — естественные ранне-игровые ТФЦ-материалы (прецедент `water_wheel.json` с тем же подходом). `show_notification: false`. **Ветка 1** скилла `recipe-override` (recipe-id в namespace `simulated`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `#tfc:lumber` — стандартный тег TFC, `create:propeller` — прямой item-id. Caveat: рецепт физически в bundled sub-jar; в проекте уже есть рабочие прецеденты ветки 1 для симулейтед, но если JEI всё ещё показывает исходный P/B/A — потребуется переход на ветку 2 + `BANNED_RECIPES`. Recipe-id `simulated:velocity_sensor` сохраняется |
| `data/create/recipe/crafting/kinetics/controller_rail.json` | Create shaped `["A A","ASA","AEA"]`: 6× `c:ingots/gold` (A) + 1× `c:rods/wooden` (S) + 1× `create:electron_tube` (E) → 6 `create:controller_rail` | тот же pattern, ключ `A = tfc:metal/rod/gold` (TFC-стержень золота, первая стадия TFC-металлургии через anvil) → 16 `create:controller_rail`. Мотивация: в TFC-мире золотые слитки — не базовая форма золота (стержень → слиток → двойной слиток → лист); `tfc:metal/rod/gold` — прямой результат anvil-work первого этапа, естественная замена `c:ingots/gold` без «пропуска» стадии стержня. count 6 → 16 стимулирует использование стандартного TFC-металлургического цикла и даёт ощутимый запас рельсов для постройки путей. `show_notification: false` (конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `tfc:metal/rod/gold` — прямой item-id (подтверждён в `code_references/TerraFirmaCraft/src/generated/resources/data/c/tags/item/rods/gold.json`). Recipe-id `create:crafting/kinetics/controller_rail` сохраняется, advancement Create засчитывается без правок |
| `data/create/recipe/crafting/kinetics/smart_fluid_pipe.json` | Create shaped 1×3 `["I","S","P"]`: 1× tag `c:plates/brass` (I) + 1× `create:fluid_pipe` (S) + 1× `create:electron_tube` (P) → 1 (recipe-id `create:crafting/kinetics/smart_fluid_pipe`). В TFC-сборке мёртв: `c:plates/brass` сводится к `create:brass_sheet` (Create-only латунная пластина, требует mechanical press — недостижимо в TFC) | TFC-style shaped 3×3 `[" B ","PPP"," E "]`: 1× `tfc_aeronautics:metal/tight_sheet/brass` (B, верх-середина) + 3× `create:fluid_pipe` (P, средний ряд) + 1× `create:electron_tube` (E, низ-середина) → 3 `create:smart_fluid_pipe`. Мотивация: `c:plates/brass` в TFC-сборке содержит только `create:brass_sheet` (Create-only латунная пластина, требует mechanical press); `tfc_aeronautics:metal/tight_sheet/brass` — кованый латунный лист из TFC anvil `data/tfc/recipe/anvil/metal/sheet/brass.json` (латунь tier 2, доступна после welding brass из меди + цинка). Паттерн центрального столбца `B / P / E` отражает устройство smart fluid pipe: лист-обшивка → 3 трубы-сегмента → электронная лампа. Выход ×3 — симметрия с `fluid_valve.json` (логика «1 труба-сегмент = 1 готовый smart-pipe»). `show_notification: false` (structural reshape, конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: все три ingredient'а — прямые item-id. Recipe-id `create:crafting/kinetics/smart_fluid_pipe` сохраняется, advancement Create засчитывается без правок. Пустой слот — пробел `" "`, не `.` (1.21.1 парсер требует именно `' '`, прецедент `goggles.json` / `whisk.json` / `rope_pulley.json` / `fluid_valve.json` / `mechanical_piston.json`) |
| `data/minecraft/recipe/repeater.json` | vanilla shaped 3×3 `["R R","RTR","SSS"]`: 2× `minecraft:redstone` + 1× `minecraft:redstone_torch` + 3× `minecraft:stone` → 3 (recipe-id `minecraft:repeater`) | TFC-style shaped 3×2 `["TRT"," P "]` (` " "` — пробел, 1.21.1 парсер): 1× `minecraft:redstone_torch` (T, верх-середина) + 2× `minecraft:redstone` (R, верх-углы) + 3× `tfc_aeronautics:redstone_plate` (P, низ полностью — заменяет 3× `minecraft:stone`) → 1 `minecraft:repeater`. count 3 → 1 — `redstone_plate` реже ванильного булыжника. Первый override в проекте в namespace `minecraft` (datapack merge для ванили работает идентично). `show_notification: false` (structural reshape). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `minecraft`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: все 3 ingredient'а — прямые item-id |
| `data/minecraft/recipe/comparator.json` | vanilla shaped 3×3 `[" R","RQR","SSS"]`: 3× `minecraft:redstone` + 1× `minecraft:nether_quartz` + 3× `minecraft:stone` → 1 (recipe-id `minecraft:comparator`) | TFC-style shaped 3×3 `[" T ","TRT"," P "]`: 2× `minecraft:redstone_torch` (T, центр столбца 1 и 3) + 4× `minecraft:redstone` (R, углы столбца 2) + 3× `tfc_aeronautics:redstone_plate` (P, низ полностью — заменяет 3× `minecraft:stone`) → 1 `minecraft:comparator`. `minecraft:nether_quartz` удалён из рецепта — в TFC-сборке компаратор это редстоун-схема без кварца (кварц в TFC = `tfc:gem/amethyst` через tag `tfc_aeronautics:gem`, но не вписывается в «схему на платах»). `show_notification: false` (structural reshape). **Ветка 1** (recipe-id `minecraft:comparator`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется |
| `data/create/recipe/crafting/logistics/pulse_repeater.json` | Create shaped 3×3 `["RCT","SSS"]`: 1× tag `c:plates/brass` (C) + 1× tag `c:dusts/redstone` (R) + 3× tag `c:stones` (S) + 1× `minecraft:redstone_torch` (T) → 1 (recipe-id `create:crafting/logistics/pulse_repeater`) | TFC-style shaped 3×2 `["RBT","PPP"]`: 1× `minecraft:redstone` (R, верх-левый) + 1× `tfc_aeronautics:metal/tight_sheet/brass` (B, верх-середина — заменяет `c:plates/brass` → `create:brass_sheet`, Create-only) + 1× `minecraft:redstone_torch` (T, верх-правый) + 3× `tfc_aeronautics:redstone_plate` (P, низ полностью — заменяет 3× `c:stones`) → 3 `create:pulse_repeater`. count 1 → 3 — `redstone_plate` реже ванильного камня, увеличение выхода компенсирует. `show_notification: false` (structural reshape). **Ветка 1** (recipe-id `create:crafting/logistics/pulse_repeater`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `tfc_aeronautics:metal/tight_sheet/brass` — прямой item-id (прецедент `smart_fluid_pipe.json`) |
| `data/create/recipe/crafting/logistics/pulse_extender.json` | Create shaped 3×3 `["  T","RCT","SSS"]` с теми же ингредиентами, что и `pulse_repeater` → 1 (recipe-id `create:crafting/logistics/pulse_extender`) | TFC-style shaped 3×3 `["  T","RBT","PPP"]`: 1× `minecraft:redstone_torch` (T, верх-правый) + 1× `minecraft:redstone` (R, средний-левый) + 1× `tfc_aeronautics:metal/tight_sheet/brass` (B, средний-середина — заменяет `c:plates/brass`) + 3× `tfc_aeronautics:redstone_plate` (P, низ полностью — заменяет 3× `c:stones`) → 3 `create:pulse_extender`. `show_notification: false`. **Ветка 1** (recipe-id `create:crafting/logistics/pulse_extender`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется |
| `data/create/recipe/crafting/logistics/pulse_timer.json` | Create shaped 3×3 `["RCT","SSS"]` с `minecraft:amethyst_shard` (R) вместо redstone → 1 (recipe-id `create:crafting/logistics/pulse_timer`) | TFC-style shaped 3×2 `["GBT","PPP"]`: 1× tag `tfc_aeronautics:gem` (G, верх-левый — расширяет с 1 аметиста до 9 TFC-гемов из `Ore.Type.GEM`: amethyst/diamond/emerald/lapis_lazuli/opal/pyrite/ruby/sapphire/topaz, прецедент `optical_sensor.json` / `laser_sensor.json` / `laser_pointer.json`) + 1× `tfc_aeronautics:metal/tight_sheet/brass` (B, верх-середина — заменяет `c:plates/brass`) + 1× `minecraft:redstone_torch` (T, верх-правый) + 3× `tfc_aeronautics:redstone_plate` (P, низ полностью — заменяет 3× `c:stones`) → 3 `create:pulse_timer`. count 1 → 3, `minecraft:amethyst_shard` → `#tfc_aeronautics:gem`. `show_notification: false`. **Ветка 1** (recipe-id `create:crafting/logistics/pulse_timer`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `#tfc_aeronautics:gem` уже создан в нашем namespace (`src/main/resources/data/tfc_aeronautics/tags/item/gem.json`) |
| `data/create/recipe/crafting/logistics/item_hatch.json` | Create shapeless `create:andesite_alloy + minecraft:iron_trapdoor` → 1 (recipe-id `create:crafting/logistics/item_hatch`) | тот же `minecraft:crafting_shapeless`: array `[{tag: tfc_aeronautics:iron_sheet}]` (любой из 3: `create:iron_sheet`, `tfc:metal/sheet/wrought_iron`, `tfc_aeronautics:metal/tight_sheet/steel` — см. [§35](#35-тег-tfc_aeronauticsiron_sheet)) + array из 9 TFC металлических люков `[tfc:metal/trapdoor/bismuth_bronze, tfc:metal/trapdoor/black_bronze, tfc:metal/trapdoor/black_steel, tfc:metal/trapdoor/blue_steel, tfc:metal/trapdoor/bronze, tfc:metal/trapdoor/copper, tfc:metal/trapdoor/red_steel, tfc:metal/trapdoor/steel, tfc:metal/trapdoor/wrought_iron]` (любой) → 1 `create:item_hatch`. Мотивация: в TFC-сборке оригинал мёртв — `andesite_alloy` Create-only сплав (требует mechanical mixer), `minecraft:iron_trapdoor` заблокирован TFC через `neoforge:false` (`code_references/TerraFirmaCraft/src/generated/resources/data/minecraft/recipe/iron_trapdoor.json`). inline-array — синтаксис vanilla 1.21.1 «любой из» (прецедент: `tree_fertilizer.json` в самом Create). `show_notification: false` (конвенция). **Ветка 1** (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `#tfc_aeronautics:iron_sheet` — common-тег из нашего namespace (`src/main/resources/data/tfc_aeronautics/tags/item/iron_sheet.json`), 9 `tfc:metal/trapdoor/<metal>` имеют модели и `tfc/item_heat/<metal>/trapdoor.json` entries. Recipe-id `create:crafting/logistics/item_hatch` сохраняется, advancement Create (если есть) засчитывается без правок |
| `data/create/recipe/crafting/logistics/powered_latch.json` | Create shaped 3×3 `[" T ","RCR","SSS"]` с `minecraft:lever` (C) + tag `c:dusts/redstone` (R) + tag `c:stones` (S) + `minecraft:redstone_torch` (T) → 1 (recipe-id `create:crafting/logistics/powered_latch`) | TFC-style shaped 3×3 `[" T ","RLR"," P "]`: 1× `minecraft:redstone_torch` (T, верх-середина) + 2× `minecraft:redstone` (R, средний-углы) + 1× `minecraft:lever` (L, средний-середина) + 3× `tfc_aeronautics:redstone_plate` (P, низ полностью — заменяет 3× `c:stones`) → 1 `create:powered_latch`. `minecraft:lever` сохранён как ингредиент (у него нет TFC-аналога). `show_notification: false`. **Ветка 1** (recipe-id `create:crafting/logistics/powered_latch`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется |
| `data/create/recipe/crafting/logistics/powered_toggle_latch.json` | Create shaped 3×3 `[" T "," C ","SSS"]` с `minecraft:redstone_torch` (T) + `minecraft:lever` (C) + tag `c:stones` (S) → 1 (recipe-id `create:crafting/logistics/powered_toggle_latch`) | TFC-style shaped 3×1 `["T","L","P"]`: 1× `minecraft:redstone_torch` (T) + 1× `minecraft:lever` (L) + 1× `tfc_aeronautics:redstone_plate` (P, заменяет 3× `c:stones`) → 1 `create:powered_toggle_latch`. Паттерн сжат с 3-строчного `T/C/SSS` до 3 однострочных букв — `redstone_plate` 1-юнитовый заменитель 3-юнитового `c:stones`. `show_notification: false`. **Ветка 1** (recipe-id `create:crafting/logistics/powered_toggle_latch`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется |
| `data/simulated/recipe/redstone_accumulator.json` | Simulated shaped 3×3 `[" Q ","RBT","SSS"]` с `create:polished_rose_quartz` (Q) + `create:brass_sheet` (B) + tag `c:dusts/redstone` (R) + tag `c:stones` (S) + `minecraft:redstone_torch` (T) → 1 (recipe-id `simulated:redstone_accumulator`) | TFC-style shaped 3×3 `["RRR","RBT","PPP"]`: 4× `minecraft:redstone` (R, 3 в верхнем ряду + 1 средний-левый — `create:polished_rose_quartz` заменён 3× redstone, т.к. `polished_rose_quartz` недостижим в TFC, а accum-контекст избыточен редстоуном) + 1× `tfc_aeronautics:metal/tight_sheet/brass` (B, средний-середина — заменяет `create:brass_sheet` Create-only) + 1× `minecraft:redstone_torch` (T, средний-правый) + 3× `tfc_aeronautics:redstone_plate` (P, низ полностью — заменяет 3× `c:stones`) → 3 `simulated:redstone_accumulator`. count 1 → 3. `show_notification: false` (structural reshape). **Ветка 1** (recipe-id `simulated:redstone_accumulator`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется |
| `data/simulated/recipe/redstone_inductor.json` | Simulated shaped 3×3 `[" C ","RBT","SSS"]` с `create:copper_sheet` (C) + `create:brass_sheet` (B) + tag `c:dusts/redstone` (R) + tag `c:stones` (S) + `minecraft:redstone_torch` (T) → 1 (recipe-id `simulated:redstone_inductor`) | TFC-style shaped 3×3 `[" C ","RBT","PPP"]`: 1× `tfc:metal/sheet/copper` (C, верх-середина — заменяет `create:copper_sheet` Create-only) + 1× `minecraft:redstone` (R, средний-левый) + 1× `tfc_aeronautics:metal/tight_sheet/brass` (B, средний-середина — заменяет `create:brass_sheet`) + 1× `minecraft:redstone_torch` (T, средний-правый) + 3× `tfc_aeronautics:redstone_plate` (P, низ полностью — заменяет 3× `c:stones`) → 3 `simulated:redstone_inductor`. count 1 → 3. `show_notification: false` (structural reshape). **Ветка 1** (recipe-id `simulated:redstone_inductor`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `tfc:metal/sheet/copper` — прямой item-id (прецедент `crushing/copper_sheet.json` и др.) |
| `data/create/recipe/sequenced_assembly/track.json` | Create `create:sequenced_assembly` (1 цикл): tag `create:sleepers` (вход) + 2 шага деплоера (`c:nuggets/iron` \| `c:nuggets/zinc`, по 1 нугте за шаг) + 1 шаг прессования → 1 `create:track`, transitional_item `create:incomplete_track` | тот же `create:sequenced_assembly` (1 цикл): tag `c:stones/smooth_slabs` (вход — любая TFC-каменная плита, 22 шт `tfc:rock/smooth/{rock}_slab`) + 2 шага деплоера (по 1× `tfc:metal/rod/steel` за шаг — итого 2 стержня) + 1 шаг прессования → 4 `create:track`, transitional_item `create:incomplete_track`. Мотивация: `create:sleepers` в TFC-сборке мёртв (Create-only деревянные шпалы, производятся через `create:item_application` с `create:andesite_alloy`); `c:stones/smooth_slabs` — common-тег TFC-каменных плит (через rock-cutting → stonecutting → smooth slab), естественный TFC-аналог шпалы как «опоры рельса». `c:nuggets/iron` / `c:nuggets/zinc` пусты в TFC (per TFC convention — металл через `c:ingots/<metal>`), заменены на `tfc:metal/rod/steel` (стальной стержень, tier 4 steel через TFC anvil) — сталь семантически точна как рельсовый металл. count 1 → 4: рельс — дешёвый расходник при постройке путей, два стержня × прессование дают 4 сегмента за один цикл. `show_notification: false`. **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `c:stones/smooth_slabs` — common-тег TFC (22 плиты), `tfc:metal/rod/steel` — прямой item-id. Recipe-id `create:sequenced_assembly/track` сохраняется, advancement Create (если есть) ссылается на тот же id — засчитывается без правок |
| `data/simulated/recipe/rope_winch.json` | Simulated shaped 3×1 `["I","H","S"]` с `create:iron_sheet` (I) + `create:shaft` (H) + `create:industrial_iron_block` (S) → 1 (recipe-id `simulated:rope_winch`). `create:iron_sheet` — это переименованный `create:iron_plate` в Create 6+ (тот же предмет) | TFC-style shaped 2×1 `["H","S"]`: 1× `create:shaft` + 1× `create:industrial_iron_block` → 1 `simulated:rope_winch`. Ключ `I` (`create:iron_sheet`, бывш. `iron_plate`) удалён без замены — pattern сжат с 3-х до 2-х слотов, лебёдка стала дешевле. `show_notification: false`. **Ветка 1** скилла `recipe-override` (recipe-id в namespace `simulated`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: оба ingredient'а — прямые item-id. Recipe-id сохраняется, advancement Simulated засчитывается без правок |
| `data/create/recipe/crafting/kinetics/sticker.json` | Create shaped 2×3 `["ISI","CRC"]` с `create:andesite_alloy` (I, 2 шт.) + `#c:slimeballs` (S) + `#c:cobblestones` (C, 2 шт.) + `#c:dusts/redstone` (R) → 1 (recipe-id `create:crafting/kinetics/sticker`). В TFC-сборке оригинал мёртв: `create:andesite_alloy` — Create-only сплав, циклически требует mechanical mixer | shaped 2×3 `[" S ","CRC"]`: 1× `#c:slimeballs` (S, верх-середина) + 2× `#c:cobblestones` (C, низ-углы) + 1× `#c:dusts/redstone` (R, низ-середина) → 1 `create:sticker`. Ключ `I` (`create:andesite_alloy`) удалён без замены — pattern сжат с `ISI/CRC` до `" "/S/" "/CRC` (верхние углы пустые); slimeballs/булыжник/редстоун остаются нативными для TFC-мира. `show_notification: false`. **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `#c:cobblestones` покрыт TFC-подагами (`code_references/TerraFirmaCraft/.../tags/item/cobblestones/normal.json`, 21 TFC-камень), `#c:slimeballs` / `#c:dusts/redstone` — common-теги. Recipe-id сохраняется, advancement Create засчитывается без правок |
| `data/create/recipe/crafting/kinetics/smart_chute.json` | Create shaped 1×3 `["I","S","P"]`: 1× tag `c:plates/brass` (I) + 1× `create:chute` (S) + 1× `create:electron_tube` (P) → 1 (recipe-id `create:crafting/kinetics/smart_chute`). В TFC-сборке мёртв: `c:plates/brass` сводится к `create:brass_sheet` (Create-only латунная пластина, требует mechanical press — недостижимо в TFC) | тот же shaped 1×3 `["I","S","P"]` — заменён **только** ключ `I`: 1× `tfc_aeronautics:metal/tight_sheet/brass` (верх) + 1× `create:chute` (S, середина) + 1× `create:electron_tube` (P, низ) → 1 `create:smart_chute`. Мотивация: `tfc_aeronautics:metal/tight_sheet/brass` — кованый латунный лист из TFC anvil `data/tfc/recipe/anvil/metal/sheet/brass.json` (латунь tier 2, доступна после welding brass из меди + цинка); седьмой случай того же свапа (`smart_fluid_pipe` / `pulse_repeater` / `pulse_extender` / `pulse_timer` / `redstone_accumulator` / `redstone_inductor`). Паттерн, `category: "misc"` и count 1 не тронуты — pure ingredient swap, без reshape. `show_notification: false` (конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `tfc_aeronautics:metal/tight_sheet/brass` — прямой item-id. Recipe-id сохраняется, advancement Create засчитывается без правок |
| `data/aeronautics/recipe/adjustable_burner.json` | Simulated/Aeronautics shaped `["S S","SCS","ARA"]` с `create:iron_sheet` (S) + `aeronautics:burner_fire` (C) + `create:andesite_alloy` (A) + `minecraft:redstone` (R) → 1 (recipe-id `aeronautics:adjustable_burner`). В TFC-сборке мёртв: `create:iron_sheet` и `create:andesite_alloy` — Create-only металл/сплав, циклически требует mechanical mixer | TFC-style shaped 3×2 `["ScS","CRC"]`: ключ `S` = `#tfc_aeronautics:iron_sheet` (тег покрывает `create:iron_sheet`, `tfc:metal/sheet/wrought_iron`, `tfc_aeronautics:metal/tight_sheet/steel` — см. [§35](#35-тег-tfc_aeronauticsiron_sheet)) + `c` = `#minecraft:coals` (ванильный тег угля; в TFC ForgeFuel — прецедент `code_references/TerraFirmaCraft/.../tfc/tags/item/forge_fuel.json`) + `C` = `tfc_aeronautics:composite` (Industrial Composite, наш аналог андезитового сплава — barrel-рецепт `data/tfc_aeronautics/recipe/barrel/dry_composite.json`) + `R` = `minecraft:redstone` → 1 `aeronautics:adjustable_burner`. Мотивация: hot air burner — TFC-style нагреватель с редстоун-управлением (`HotAirBurnerBlock.updateSignal` в code_references), уголь как топливо (TFC forge_fuel-конвенция), композит как корпус/рама (тот же свап, что у `hand_crank.json` / `piston_extension_pole.json` / `linear_chassis.json` / `radial_chassis.json` / `crushing_wheel.json`), кованый лист как каркас (тот же подход, что у `rope_pulley.json` / `chute.json`). `show_notification: false` (конвенция проекта). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `aeronautics`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: все 4 ingredient'а — прямые item-id или ванильные/common-теги. Recipe-id `aeronautics:adjustable_burner` сохраняется, advancement `data/aeronautics/advancement/recipes/misc/adjustable_burner.json` засчитывается без правок |
| `data/aeronautics/recipe/steam_vent.json` | Aeronautics shaped 2×1 `["G","C"]` с `#c:plates/gold` (G) + `minecraft:copper_block` (C) → 1 (recipe-id `aeronautics:steam_vent`). В TFC-сборке мёртв: `#c:plates/gold` сводится к Create-only `golden_sheet` (требует mechanical press); `minecraft:copper_block` — ванильный блок мимо TFC-металлургии | TFC-style shaped 2×3 `[" b ","CcC"]` (`" "` — пробел, 1.21.1 парсер): 1× `tfc_aeronautics:metal/tight_sheet/brass` (b, верх-середина — кованый латунный лист из TFC anvil `data/tfc/recipe/anvil/metal/sheet/brass.json`) + 2× `tfc_aeronautics:metal/tight_sheet/copper` (c, средний ряд — аэронавтический медный лист 100 мБ, tier 1) + 2× `tfc_aeronautics:composite` (C, нижние углы — промкомпозит, barrel-рецепт `data/tfc_aeronautics/recipe/barrel/dry_composite.json`) → 1 `aeronautics:steam_vent`. Мотивация: steam_vent — паровой клапан, семантически «корпус из композита с медными уплотнителями и латунным штоком сверху». Латунный лист через TFC anvil — естественный ТФЦ-металлургический путь (прецедент `smart_fluid_pipe` / `smart_chute` / `pulse_extender` с тем же ингредиентом). tight_sheet/copper — точный ТФЦ-аналог медной пластины (tier 1). composite — базовый корпусной материал (прецедент `hand_crank` / `piston_extension_pole` / `linear_chassis` / `radial_chassis`). `show_notification: false` (конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `aeronautics`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: все три ingredient'а — прямые item-id. Recipe-id `aeronautics:steam_vent` сохраняется |
| `data/create/recipe/crafting/kinetics/steam_engine.json` | Create shaped 1×3 `["P", "A", "C"]` с `c:plates/gold` (P) + `create:andesite_alloy` (A) + tag `c:storage_blocks/copper` (C) → 1 (recipe-id `create:crafting/kinetics/steam_engine`). В TFC-сборке мёртв: `c:plates/gold` сводится к Create-only `golden_sheet` (требует mechanical press), `create:andesite_alloy` — Create-only сплав, циклически требует mechanical mixer; `c:storage_blocks/copper` — common-тег, в TFC-сборке содержит `minecraft:copper_block` (ванильный блок мимо TFC-металлургии) | `create:sequenced_assembly` (1 цикл): 1× `tfc:metal/double_sheet/copper` (вход — welding-результат из двух `c:sheets/copper` через TFC welding, tier 1) + 5 шагов: deploying(`create:shaft`) → deploying(`tfc:metal/rod/steel`) → pressing → deploying(`tfc:brass_mechanisms`) → pressing → 1 `create:steam_engine`, transitional_item `tfc:metal/double_sheet/copper`. Мотивация: steam_engine — механика с медным корпусом, стальной осью и латунным интерфейсом, естественно собирается через sequence — двойной медный лист как заготовка, shaft впрессовывается в ось, стальной стержень фиксирует ось, прессование формует корпус, латунные механизмы впрессовываются как точные интерфейсы (прецедент `clutch.json` / `mechanical_piston.json`), финальное прессование закрывает сборку. Все материалы — прямые item-id, достижимые через TFC-металлургию (copper tier 1, rod/steel tier 4, brass_mechanisms tier 2 через anvil-recipe). Промежуточный предмет = TFC item `tfc:metal/double_sheet/copper` (по запросу пользователя — без отдельного `*incomplete_*`); визуально JEI отображает двойной медный лист как transitional, что допустимо. `show_notification: false` (конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: все 5 ингредиентов sequence — прямые item-id. Recipe-id `create:crafting/kinetics/steam_engine` сохраняется, advancement Create (если есть) ссылается на тот же id — засчитывается без правок |
| `data/create/recipe/crafting/kinetics/mechanical_arm.json` | Create shaped 3×3 `["LLA","L  ","IC "]`: 2× `#c:plates/brass` (L) + 1× `create:andesite_alloy` (A) + 1× `create:precision_mechanism` (I) + 1× `create:brass_casing` (C) → 1 `create:mechanical_arm`. В TFC-сборке `andesite_alloy` недоступен (Create-only сплав, циклически требует mechanical mixer) | TFC-style shaped 3×3 `[" RH","R  ","PC "]`: 2× `tfc:metal/rod/steel` (R, позиции (0,1) и (1,0)) + 1× `create:brass_hand` (H, (0,2)) + 1× `create:precision_mechanism` (P, (2,0)) + 1× `create:brass_casing` (C, (2,1)) → 1 `create:mechanical_arm`. Паттерн визуально читается как «схват манипулятора»: вертикальная штанга слева (P-R), горизонтальная рука с хватом справа (R-H), основание с механизмом внизу (P-C). Мотивация: `tfc:metal/rod/steel` — стальной стержень TFC (tier 4, anvil/pressing-путь, уже использован в `steam_engine.json`, `track.json`, `steel_propeller.json`); `create:brass_hand` сам производится через TFC-наковальню (`data/tfc_aeronautics/recipe/anvil/brass_hand.json`, tier 2) — замыкает TFC-контур: латунный слиток → anvil (HIT/DRAW/BEND) → brass_hand → mechanical_arm. `precision_mechanism` и `brass_casing` уже overridden в этом проекте (sequenced_assembly/item_application). `show_notification: false` (конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: все 4 ingredient'а — прямые item-id. Recipe-id `create:crafting/kinetics/mechanical_arm` сохраняется, advancement Create (если есть) засчитывается без правок. Пустой слот — пробел `" "`, не `.` (1.21.1 парсер требует именно `' '`) |
| `data/create/recipe/crafting/kinetics/speedometer.json` | Create shaped 1×2 `["C","A"]`: 1× `minecraft:compass` (C) + 1× `create:andesite_casing` (A) → 1 `create:speedometer` (recipe-id `create:speedometer`). Слишком простой — не использует `tfc:brass_mechanisms` | TFC-style shaped 3×2 `["BRB", " C "]`: 2× `tfc:brass_mechanisms` (B, углы верхнего ряда) + 1× tag `c:dusts/redstone` (R, верх-середина) + 1× `create:andesite_casing` (C, низ-середина) → 1 `create:speedometer`. Раскладка «крест»: латунные механизмы + редстоун в верхнем ряду, касинг снизу по центру. Мотивация: compass не имеет TFC-аналога; `tfc:brass_mechanisms` — ключевая промежуточная стадия TFC-металлургии (3-шаговый anvil-recipe из латунных слитков), уже используется в `clutch.json` / `mechanical_piston.json` / `steam_engine.json`. Shapeless `data/create/recipe/crafting/kinetics/speedometer_from_conversion.json` (recipe-id `create:speedometer_from_conversion`, stressometer → speedometer) остаётся живым параллельно как конверсионный путь. `show_notification: false`. **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `c:dusts/redstone` идёт с Create, остальные id — прямые item-id. Recipe-id `create:speedometer` сохраняется |
| `data/tfc_aeronautics/recipe/anvil/copper_handle.json` | Simulated shapeless: 1× `simulated:iron_handle` + 1× `create:copper_nugget` → 1 `simulated:copper_handle` (recipe-id `simulated:copper_handle`). Обходит TFC-металлургию — медный нугет поверх готовой железной ручки | TFC-наковальня tier 1: `tfc:metal/rod/copper` → 1 `simulated:copper_handle`. Rules `["bend_last","bend_not_last"]` — последний удар BEND и среди предыдущих ещё один BEND: два сгиба формируют скобу-ручку. `apply_bonus: false`. Мотивация: ручка — простое кованое изделие из медного прутка, тот же путь, что у соседнего `anvil/copper_valve_handle.json` (tier 1, `tfc:metal/rod/copper`). **Ветка 2** скилла `recipe-override` — оригинал `simulated:copper_handle` запрещён через `BANNED_RECIPES` в `src/main/java/ru/tfc_aeronautics/recipe/RecipeRemoval.java`. Шейдинг-тегов не требуется: `tfc:metal/rod/copper` — прямой item-id. Recipe-id **новый** (`tfc_aeronautics:anvil/copper_handle`), advancement Simulated по этому пути не засчитывается |
| `data/tfc_aeronautics/recipe/anvil/iron_handle_{wrought_iron,steel}.json` (×2) | Simulated shaped 1×2 `["N","A"]`: 1× `minecraft:iron_nugget` (N) + 1× `create:andesite_alloy` (A) → 1 `simulated:iron_handle` (recipe-id `simulated:iron_handle`). В TFC-сборке мёртв: `create:andesite_alloy` — Create-only сплав в обход TFC-металлургии | TFC-наковальня, два тира: `tfc:metal/rod/wrought_iron` при tier 3 → 1 ручка; `tfc:metal/rod/steel` при tier 4 → **2** ручки (награда за более высокий тир металлургии). Rules `["bend_last","bend_not_last"]` — те же два сгиба, что у соседнего `anvil/copper_handle.json`. `apply_bonus: false`. Второй ванильный рецепт `simulated:handle_undye` (shapeless из тега `simulated:handle_variants`) оставлен живым — это смывка краски с цветной ручки, а не источник железа. **Ветка 2** скилла `recipe-override` — оригинал `simulated:iron_handle` запрещён через `BANNED_RECIPES`. Шейдинг-тегов не требуется: оба прутка — прямые item-id TFC. Recipe-id **новые** (`tfc_aeronautics:anvil/iron_handle_wrought_iron` / `..._steel`) |
| `data/tfc_aeronautics/recipe/anvil/spring.json` | Simulated shaped `["S","N","S"]`: 2× `create:iron_sheet` (S) + 1× `minecraft:iron_nugget` (N) → 2 `simulated:spring` (recipe-id `simulated:spring`). В TFC-сборке мёртв: `create:iron_sheet` — Create-only лист, требует mechanical press | TFC-наковальня tier 4: `tfc:metal/rod/steel` → 2 `simulated:spring`. Rules `["bend_last","bend_not_last","bend_not_last"]` — три сгиба (последний BEND + два предыдущих BEND), пружина требует ещё одного сгиба по сравнению с `iron_handle_steel.json` (`["bend_last","bend_not_last"]`). `apply_bonus: false`. Прецедент — соседние `anvil/iron_handle_steel.json` (тот же стержень, тот же tier 4, выход 2). **Ветка 2** скилла `recipe-override` — оригинал `simulated:spring` запрещён через `BANNED_RECIPES` в `src/main/java/ru/tfc_aeronautics/recipe/RecipeRemoval.java`. Шейдинг-тегов не требуется: `tfc:metal/rod/steel` — прямой item-id. Recipe-id **новый** (`tfc_aeronautics:anvil/spring`), advancement Simulated по этому пути не засчитывается |
| `data/create/recipe/mechanical_crafting/potato_cannon.json` | Create `create:mechanical_crafting` 5×2 `["LRSSS","CC   "]` с `accept_mirrored: true`: 1× `create:andesite_alloy` (L, (0,0)) + 1× `create:precision_mechanism` (R, (0,2)) + 3× `create:fluid_pipe` (S, (0,3)/(0,4)/(1,2)) + 2× tag `c:ingots/copper` (C, (1,0)/(1,1)) → 1 (recipe-id `create:mechanical_crafting/potato_cannon`, `category: "misc"`). В TFC-сборке `create:andesite_alloy` недостижим (Create-only сплав, циклически требует mechanical mixer) | тот же `mechanical_crafting` 5×2 — заменён **только** ключ `L`: 1× tag `c:ingots/brass` (L, (0,0)) + 1× `create:precision_mechanism` (R, (0,2)) + 3× `create:fluid_pipe` (S, (0,3)/(0,4)/(1,2)) + 2× tag `c:ingots/copper` (C, (1,0)/(1,1)) → 1 `create:potato_cannon`. Мотивация: латунь — alloy меди и цинка через TFC-alloy (`data/tfc/recipe/alloy/brass.json`), естественна для ТФК-контура (прецедент: `brass_funnel.json` / `brass_tunnel.json` / `brass_hand.json` / `steam_vent.json` с тем же свапом на латунь). Тег `c:ingots/brass` — общий Neo/Forge-тег, содержит и `tfc:metal/ingot/brass`, и `create:brass_ingot` (подтверждено в `code_references/TerraFirmaCraft/.../c/tags/item/ingots/brass.json`); игрок выбирает доступный слиток. Pattern, count, recipe-id, `accept_mirrored`, `category` не тронуты — pure ingredient swap, без reshape. `show_notification: false` (конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется. Recipe-id `create:mechanical_crafting/potato_cannon` сохраняется, advancement Create (если есть) ссылается на тот же id — засчитывается без правок. Прецедент той же директории: `crushing_wheel.json` |
| `data/create/recipe/crafting/schematics/schematic_table.json` | Create shaped 3×3 `["WWW"," S "," S "]` с 3× tag `#minecraft:wooden_slabs` (W) + 2× `minecraft:smooth_stone` (S) → 1 (recipe-id `create:crafting/schematics/schematic_table`, `category: "misc"`). В TFC-сборке мёртв: ванильный smooth_stone недобываем, TFC заменяет каменную прогрессию на породы + knapping | тот же shaped 3×3 — заменён **только** ключ `S`: 2× tag `#c:stones/smooth` — 21 гладкая порода TFC (`tfc:rock/smooth/granite` … `tfc:rock/smooth/marble`), тег задан самим TFC (`code_references/TerraFirmaCraft/src/generated/resources/data/c/tags/item/stones/smooth.json`); ванильный smooth_stone в тег не входит, так что стол схем привязывается к TFC-камню. Ключ `W` не тронут: TFC переопределяет `#minecraft:wooden_slabs` под свои 20 пород (`data/minecraft/tags/item/wooden_slabs.json` в датапаке TFC), тег уже эффективно TFC-only. Pattern, count, `category` не тронуты — pure ingredient swap, без reshape. `show_notification: false` (конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тега не требуется: `c:stones/smooth` — common-тег из датапаке TFC (прецедент `c:stones/smooth_slabs` в `redstone_plate.json` и `sequenced_assembly/track.json`). Recipe-id сохраняется, advancement Create засчитывается без правок. Пустой слот в паттерне — пробел `" "`, не `.` |
| `data/simulated/recipe/mechanical_crafting/linked_typewriter.json` | Simulated `create:mechanical_crafting` 5×3 `BBBBT/BBBBB/" GPG "` (`accept_mirrored: true`, `category: "misc"`): 9× tag `minecraft:buttons` (B) + 2× `create:golden_sheet` (G, (2,1)/(2,3)) + 1× `create:precision_mechanism` (P, (2,2)) + 1× `create:transmitter` (T, (0,4)) → 1 `simulated:linked_typewriter` (recipe-id `simulated:mechanical_crafting/linked_typewriter`) | тот же `mechanical_crafting` — ключ `G` расщеплён на `L` = `tfc_aeronautics:metal/tight_sheet/brass` (left, (2,1)) и `R` = `tfc:metal/sheet/gold` (right, (2,3)). Pattern `" GPG "` → `" LPR "`. `accept_mirrored: true` сохранён (с разными L/R зеркалирование автоматически не сматчится — LPR ≠ RPL; формат оригинала сохранён). Мотивация: `create:golden_sheet` — Create-only золотой лист (требует mechanical press, недостижимо в TFC); `tfc_aeronautics:metal/tight_sheet/brass` (латунь tier 2) и `tfc:metal/sheet/gold` (золото через TFC anvil) — оба прямые TFC-предметы из естественного металлургического пути. Асимметричная раскладка подчёркивает назначение механизма (linked_typewriter — сетевая пишущая машинка, два разных металла по сторонам — визуальный сигнал о двух разных интерфейсах). `show_notification: false` (конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `simulated`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: оба `tfc:metal/sheet/*` — прямые item-id (модели и текстуры в `code_references/TerraFirmaCraft/.../assets/tfc/models/item/metal/sheet/{brass,gold}.json`). Recipe-id сохраняется |
| `data/simulated/recipe/modulating_linked_receiver.json` | Simulated `minecraft:crafting_shaped` 1×3 `["A","B","C"]`: 1× `create:transmitter` (A) + 1× `create:golden_sheet` (B) + 1× `create:brass_casing` (C) → 1 `simulated:modulating_linked_receiver` (recipe-id `simulated:modulating_linked_receiver`) | тот же `crafting_shaped` 1×3 — заменён **только** ключ `B`: `create:golden_sheet` → `tfc:metal/sheet/gold`. Остальные ключи/слоты без изменений. Pattern, count, recipe-id, `category` не тронуты — pure ingredient swap, без reshape. Мотивация: `create:golden_sheet` — Create-only золотой лист (требует mechanical press, недостижимо в TFC); `tfc:metal/sheet/gold` — прямой TFC-предмет из естественного металлургического пути (золото через TFC anvil). Прецедент — соседний `linked_typewriter.json` с тем же свапом (правый ключ R) и `directional_linked_receiver.json` с тем же pattern `["A","B","C"]` (другой средний ингредиент). `show_notification: false` (конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `simulated`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `tfc:metal/sheet/gold` — прямой item-id. Recipe-id сохраняется, advancement Simulated по этому пути засчитывается без правок |
| `data/simulated/recipe/directional_linked_receiver.json` | Simulated shaped 1×3 `["A","B","C"]`: 1× `create:transmitter` (A) + 1× `create:iron_sheet` (B, Create-only железный лист через mechanical press) + 1× `create:brass_casing` (C) → 1 `simulated:directional_linked_receiver` | тот же pattern, ключ `B = tfc_aeronautics:metal/tight_sheet/wrought_iron` → 1 `simulated:directional_linked_receiver`. Мотивация: `create:iron_sheet` в TFC-сборке недостижим (Create-only лист, требует mechanical press); `tfc_aeronautics:metal/tight_sheet/wrought_iron` — кованый железный лист (100 мБ vs 200 мБ для `tfc:metal/sheet/*`), естественно ложится в TFC-металлургический путь (tier 3 wrought_iron через TFC anvil или pressing). Прецедент — `data/create/recipe/crafting/kinetics/chute.json` / `fluid_valve.json` / `propeller.json` и `data/simulated/recipe/sequenced_assembly/gyroscopic_mechanism.json` с тем же свапом. `show_notification: false` (конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `simulated`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `tfc_aeronautics:metal/tight_sheet/wrought_iron` — прямой item-id. Recipe-id `simulated:directional_linked_receiver` сохраняется, advancement Simulated засчитывается без правок |
| `data/simulated/recipe/altitude_sensor.json` | Simulated shaped 1×3 `["P","S","A"]`: 1× `minecraft:paper` (P) + 1× `create:iron_sheet` (S, Create-only железный лист через mechanical press) + 1× `create:andesite_casing` (A) → 1 `simulated:altitude_sensor` (recipe-id `simulated:altitude_sensor`) | тот же pattern, ключ `S = tfc_aeronautics:metal/tight_sheet/wrought_iron` → 1 `simulated:altitude_sensor`. Мотивация: `create:iron_sheet` в TFC-сборке недостижим (Create-only лист, требует mechanical press); `tfc_aeronautics:metal/tight_sheet/wrought_iron` — кованый железный лист (100 мБ vs 200 мБ для `tfc:metal/sheet/*`), tier 3 через TFC anvil `data/tfc_aeronautics/recipe/anvil/tight_sheet_wrought_iron.json` или pressing. Прецедент — соседний `directional_linked_receiver.json` с тем же свапом `create:iron_sheet → tight_sheet/wrought_iron` (другая раскладка `P/S/A` vs `A/B/C`, другой средний ингредиент). `show_notification: false` (конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `simulated`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: все 3 ингредиента — прямые item-id. Recipe-id `simulated:altitude_sensor` сохраняется, advancement `data/simulated/advancement/recipes/misc/altitude_sensor.json` (recipe-trigger + recipe reward) ссылается на тот же id — засчитывается без правок |
| `data/simulated/recipe/redstone_magnet.json` | Simulated shapeless: 1× `minecraft:redstone` + 1× `create:copper_sheet` (Create-only медный лист, в TFC-сборке недобываем после бана `create:pressing/copper_ingot`) + 1× `create:industrial_iron_block` → 1 `simulated:redstone_magnet` | shapeless: ключевая замена `create:copper_sheet` → `tfc_aeronautics:metal/tight_sheet/copper`. Остальные ингредиенты и аутпут не тронуты. Мотивация: после бана `create:pressing/copper_ingot` `create:copper_sheet` недобываем в TFC-сборке (см. побочный эффект ниже); `tfc_aeronautics:metal/tight_sheet/copper` — точный ТФЦ-аналог медной пластины (tier 1, 100 мБ, прессование в `data/create/recipe/pressing/tight_sheet_copper.json` или ковка в `data/tfc_aeronautics/recipe/anvil/tight_sheet_copper.json`). Прецедент — `fluid_tank.json` / `transmitter.json` / `steam_vent.json` и 15+ других override'ов с тем же свапом. `show_notification: false` (конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `simulated`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `tfc_aeronautics:metal/tight_sheet/copper` — прямой item-id из `src/main/java/ru/tfc_aeronautics/metal/TightSheet.java:35,55`. Recipe-id `simulated:redstone_magnet` сохраняется, advancement `data/simulated/advancement/recipes/misc/redstone_magnet.json` засчитывается без правок |
| `create:pressing/copper_ingot` (**удалён**, replacement-JSON нет) | Create `create:pressing`: тег `c:ingots/copper` → 1 `create:copper_sheet` (датаген Create, `CreatePressingRecipeGen.java`; в `src/main/resources` файла нет — только в `src/generated/resources/data/create/recipe/pressing/copper_ingot.json`) | ничего — recipe-id `create:pressing/copper_ingot` вырезан через `BANNED_RECIPES` в `src/main/java/ru/tfc_aeronautics/recipe/RecipeRemoval.java` (по образцу `encased_chain_drive_from_zinc`). Мотивация: на том же входе `c:ingots/copper` уже висит наш `create:pressing/tight_sheet_copper` (`data/create/recipe/pressing/tight_sheet_copper.json` → `tfc_aeronautics:metal/tight_sheet/copper`), и Create выбирал первый подошедший — результат прессования медного слитка был недетерминирован. `create:copper_sheet` в TFC-сборке лишний: Create-only лист, дублирующий tight sheet. Datapack-тень тут не годится — тень переопределяет, а не удаляет. **Побочный эффект (осознанный):** `create:copper_sheet` — единственный производитель во всей сборке, после бана предмет недобываем, поэтому ломаются два ещё не переопределённых потребителя: `create:crafting/kinetics/hose_pulley` (тег `c:plates/copper`; и так мёртв — требует `minecraft:dried_kelp_block`) и `aeronautics:mounted_potato_cannon`. Их перевод на `tight_sheet/copper` — отдельная задача. Уже переопределённые потребители в порядке: `fluid_tank.json` / `transmitter.json` (tight_sheet/copper), `redstone_inductor.json` (`tfc:metal/sheet/copper`); `redstone_magnet.json` переведён на `tight_sheet/copper` этой строкой выше; `fluid_pipe*` и `copper_valve_handle` уже в `BANNED_RECIPES`. Рецепты `pressing/tight_sheet_{copper,steel,wrought_iron}.json` не тронуты — другие recipe-id |
| `data/create/recipe/crafting/kinetics/spout.json` | Create shaped 2×1 `["T","P"]`: 1× `create:copper_casing` (T, верх) + 1× `minecraft:dried_kelp` (P, низ) → 1 `create:spout` | тот же pattern, ключ `P = create:fluid_pipe` → 1 `create:spout`. Мотивация: `minecraft:dried_kelp` — пищевой ресурс, семантически неуместный как «выходной патрубок»; `create:fluid_pipe` — базовая медная труба (уже ингредиент в `fluid_valve.json` / `smart_fluid_pipe.json`), отражает устройство spout (направляет жидкость из трубы). Pattern и аутпут неизменны — pure ingredient swap, без reshape. `show_notification: false`. **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `create:fluid_pipe` — прямой item-id. Recipe-id `create:crafting/kinetics/spout` сохраняется, advancement Create засчитывается без правок |
| `data/create/recipe/crafting/kinetics/item_drain.json` | Create shaped 1×2 `["P","S"]`: 1× `minecraft:iron_bars` (P) + 1× `create:copper_casing` (S) → 1 `create:item_drain` | тот же pattern, ключ `P = #tfc_aeronautics:bars` → 1 `create:item_drain`. Мотивация: `minecraft:iron_bars` в TFC-сборке стилистически чужеродны — железо приходит через per-metal TFC-цепочку кованых оградок (`tfc:metal/bars/<metal>`). Наш собственный тег `tfc_aeronautics:bars` (`src/main/resources/data/tfc_aeronautics/tags/item/bars.json`: 9 металлов — bismuth_bronze/black_bronze/black_steel/blue_steel/bronze/copper/red_steel/steel/wrought_iron). Pattern и аутпут не тронуты — pure ingredient swap, без reshape. `show_notification: false` (конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Свой тег в нашем namespace — прецедент `tfc_aeronautics:gem` для `optical_sensor`. Recipe-id `create:crafting/kinetics/item_drain` сохраняется, advancement Create засчитывается без правок |
| `data/create/recipe/crafting/kinetics/gantry_shaft.json` | Create shaped 1×3 `["A","R","A"]`: 1× `create:andesite_alloy` (A) + tag `c:dusts/redstone` (R) → 8 `create:gantry_shaft`. В TFC-сборке фактически мёртв — `create:andesite_alloy` Create-only | shapeless: 8× `create:shaft` + 1× `minecraft:redstone` → 8 `create:gantry_shaft`. Мотивация: gantry_shaft — усиленный вал с редстоун-начинкой; в TFC-мире естественно получать его из обычных валов + ванильного редстоуна (redstone в TFC — стандартный пылевидный материал через quern/barrel, а не Create-only `c:dusts/redstone`). Без `create:andesite_alloy` (Create-only сплав), без tag-шейдинга — оба ингредиента — прямые item-id. Выход ×8 сохранён. `show_notification: false` (конвенция). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `create:shaft` и `minecraft:redstone` — прямые item-id. Recipe-id `create:crafting/kinetics/gantry_shaft` сохраняется, advancement `data/create/advancement/recipes/misc/crafting/kinetics/gantry_shaft.json` засчитывается без правок |
| `data/create/recipe/crafting/kinetics/elevator_pulley.json` | Create shaped 1×3 `["B","C","I"]`: 1× `create:brass_casing` (B) + 1× `minecraft:dried_kelp_block` (C) + 1× tag `#c:plates/iron` (I) → 1 `create:elevator_pulley` (recipe-id `create:crafting/kinetics/elevator_pulley`). В TFC-сборке мёртв: `minecraft:dried_kelp_block` без естественного источника, `c:plates/iron` пуст по TFC-конвенции | TFC-style shaped 3×3 `["RBR","RRR","RSR"]`: 1× `create:brass_casing` (B, верх-середина) + 1× `tfc:metal/sheet/wrought_iron` (S, низ-середина) + 7× `tfc:rope` (R, остальные) → 1 `create:elevator_pulley`. Мотивация: точная структурная копия `rope_pulley.json` с заменой `C` (andesite_casing) → `B` (brass_casing) — оба «грузоподъёмных» кинематических блока разделяют одну раскладку `R?R/RRR/RSR`. В TFC `tfc:rope` — естественный заменитель dried_kelp/wool для «подвеса»; `create:brass_casing` легален (item_application `data/create/recipe/item_application/tfc_aeronautics_brass_casing.json`); `tfc:metal/sheet/wrought_iron` — кованый металл вместо Create-only iron plate. `show_notification: false`. **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: все три ingredient'а — прямые item-id (brass_casing уже зашаден; rope — стандартный TFC-предмет, уже использован в `rope_pulley.json` / `white_envelope.json` / `nozzle.json`; sheet — из TFC anvil). Recipe-id `create:crafting/kinetics/elevator_pulley` сохраняется, advancement Create засчитывается без правок |
| `data/create/recipe/crafting/logistics/{white,light_gray,gray,black,brown,red,orange,yellow,lime,green,cyan,light_blue,blue,purple,magenta,pink}_postbox.json` (16 файлов) | Create shaped 3×1 `["D","B","A"]`: 1× `create:andesite_alloy` (A) + 1× `minecraft:barrel` (B) + tag `c:dyes/<color>` (D, 1×) → 1 `create:<color>_postbox` (recipe-id `create:crafting/logistics/<color>_postbox`). В TFC-сборке мёртв: `andesite_alloy` — Create-only сплав (требует mechanical mixer), `minecraft:barrel` — ванильная бочка вне TFC-контекста | тот же pattern `["D","B","A"]`, ключи `A = tfc_aeronautics:composite` + `B = #c:chests/wooden` (готовый common-тег: 20 TFC chest + 20 TFC trapped chest + ванильные сундуки — прецедент `item_vault.json` в нашем моде) + `D = c:dyes/<color>` → 1 `create:<color>_postbox`. Pattern, count, recipe-id, `category` не тронуты — pure ingredient swap, без reshape. Мотивация: `create:andesite_alloy` в TFC-сборке недоступен (Create-only сплав, циклически требует mechanical mixer); `minecraft:barrel` — ванильная бочка, в мире TFC естественнее TFC-суnдук как «корпус почтового ящика». Замены: `tfc_aeronautics:composite` (Industrial Composite) — аналог andesite_alloy (TFC barrel-рецепт `data/tfc_aeronautics/recipe/barrel/dry_composite.json`, тот же свап, что у `hand_crank.json` / `piston_extension_pole.json` / `linear_chassis.json` / `radial_chassis.json` / `crushing_wheel.json` / `cart_assembler.json`). `show_notification: false` (конвенция проекта). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`) — 16 файлов по тому же пути затеняют Create-овские рецепты автоматически. Шейдинг-тегов не требуется: `#c:chests/wooden` и `c:dyes/<color>` — common-теги, `tfc_aeronautics:composite` — прямой item-id из `composite/CompositeRegistration.java`. Recipe-id'ы `create:crafting/logistics/<color>_postbox` сохраняются (16 шт.), advancement Create (если есть для postbox'ов) ссылается на те же id — засчитывается без правок. Shapeless-варианты `<color>_postbox_from_other_postbox.json` (16 файлов) **не трогаем** — там нет ни barrel, ни andesite |
| `data/create/recipe/crafting/logistics/package_frogport.json` | Create shaped 3×1 `["B","A","C"]`: 1× `create:item_vault` (A) + tag `c:slimeballs` (B) + 1× `create:andesite_alloy` (C) → 1 `create:package_frogport` (recipe-id `create:crafting/logistics/package_frogport`). В TFC-сборке мёртв: `andesite_alloy` — Create-only сплав (требует mechanical mixer) | тот же pattern `["B","A","C"]`, ключи `A = create:item_vault` (в TFC-сборке доступен — у нас уже есть override `data/create/recipe/crafting/kinetics/item_vault.json`: `#tfc_aeronautics:iron_sheet` + `#c:chests/wooden`) + `B = c:slimeballs` (common-тег, затенён нашим `data/c/tags/item/slimeballs.json` → `tfc:glue`, см. [раздел 20](#20-замена-slimeball-на-tfcglue)) + `C = tfc_aeronautics:composite` → 1 `create:package_frogport`. Pattern, count, recipe-id, `category` не тронуты — pure ingredient swap, без reshape. Мотивация: `create:andesite_alloy` в TFC-сборке недоступен; `tfc_aeronautics:composite` (Industrial Composite) — его аналог (TFC-путь: `tfc_aeronautics:powder/cast_iron` + `#tfc_aeronautics:igneous_gravels` → `dry_composite` → бочка с 25 mB `tfc:limewater` → `composite`), тот же свап, что у postbox'ов / `hand_crank.json` / `piston_extension_pole.json` / `linear_chassis.json` / `radial_chassis.json` / `crushing_wheel.json` / `cart_assembler.json`. `show_notification: false` (конвенция проекта). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`) — файл по тому же пути затеняет Create-овский рецепт автоматически. Шейдинг-тегов не требуется: `tfc_aeronautics:composite` — прямой item-id из `composite/CompositeRegistration.java`. Recipe-id `create:crafting/logistics/package_frogport` сохраняется, advancement Create (`data/create/advancement/recipes/misc/crafting/logistics/package_frogport.json`) ссылается на тот же id — засчитывается без правок |
| `data/tfc/tags/fluid/usable_in_jug.json` (tag-override, не recipe) | TFC-тег `tfc:usable_in_jug` pull'ит `#tfc:drinkables` (транзитивно `#tfc:alcohols` — TFC-водка/виски/ром и т.д.) — это whitelist для `JugItem` (`code_references/TerraFirmaCraft/.../JugItem.java:36`) и 4-х glass bottles (`code_references/TerraFirmaCraft/.../TFCItems.java:201-204`). Ethanol в TFC-сборке не наливается в jug/бутылки — он не в этом теге | shadow-тег в namespace `tfc`: те же `values` + `tfc_aeronautics:ethanol` (прямой fluid-id). Ethanol попадает в whitelist jug/бутылок → ПКМ по источнику набирает fluid, shift+ПКМ сливает обратно. **Без drinkable-поведения:** ethanol не добавлен в `tfc:drinkables` / `tfc:alcohols`, `Drinkable` JSON не создан → правый клик по воздуху с наполненным jug — no-op, пить нельзя (jug трактует ethanol как «не-питьё» через `Drinkable.get(fluid) → null` в `JugItem.afterEmptyFailed()`). Мотивация: ethanol уже в `tfc:ingredients`, поэтому barrel/wooden_bucket/blue_steel_bucket/red_steel_bucket/pot его принимают; jug и 4 glass bottles идут через отдельную ветку `tfc:usable_in_jug`. Ethanol — химикат, не напиток (по запросу пользователя «возможность налить»); alcohol-механика не запускается. **Ветка 1** override (shadow в namespace источника `tfc`, без `BANNED_RECIPES` — это override тега, не рецепта). Шейдинг-тегов не требуется: `tfc_aeronautics:ethanol` — прямой fluid-id из `src/main/java/ru/tfc_aeronautics/fluid/Fluids.java:43-54`. Подробный план: `/home/danila/.claude/plans/ethanol-spicy-dijkstra.md`, статус прочих контейнеров — в таблице там же |
| `data/create/recipe/mixing/brass_ingot.json` (recipe-id забанен) | Create `create:mixing` (heated): tag `c:ingots/copper` + tag `c:ingots/zinc` → 2× `create:brass_ingot` (recipe-id `create:mixing/brass_ingot`) | рецепт забанен через `BANNED_RECIPES` в `src/main/java/ru/tfc_aeronautics/recipe/RecipeRemoval.java`. Pure removal — замены нет. Латунь остаётся доступной через `create:pressing/brass_ingot` и другие мод-пути (TFC anvil, TFC workings, Create crushing). Шейдинг-тегов не требуется: `c:ingots/copper` / `c:ingots/zinc` — common-теги |
| `data/create/recipe/pressing/brass_ingot.json` | Create `create:pressing`: tag `c:ingots/brass` → 1 `create:brass_sheet` (recipe-id `create:pressing/brass_ingot`). Апстрим — стандартный путь к Create-латунной пластине (требует mechanical press, в TFC-сборке недостижимо) | тот же `create:pressing`, аутпут заменён `create:brass_sheet` → `tfc_aeronautics:metal/tight_sheet/brass`, `show_notification: false` (конвенция override'ов). Мотивация: TFC-наковальня — естественный TFC-металлургический путь к латуни (латунь tier 2 через `data/tfc_aeronautics/recipe/anvil/tight_sheet_brass.json`), а mechanical press в TFC-сборке остаётся для параллельного craft-пути; tight_sheet/brass — наш аэронавтический тонкий лист (100 мB vs 200 мБ для обычного `tfc:metal/sheet/brass`), естественно ложится в контур «создать наковальней → прокатать прессом». Параллельно введён новый предмет `tfc_aeronautics:metal/tight_sheet/brass` (enum `BRASS` в `src/main/java/ru/tfc_aeronautics/metal/TightSheet.java`) и проектный umbrella-тег `tfc_aeronautics:sheets/brass` (`data/tfc_aeronautics/tags/item/sheets/brass.json`), объединяющий `create:brass_sheet` + `tfc_aeronautics:metal/tight_sheet/brass` + новый tight_sheet. **NB**: tight_sheet/brass намеренно **не** включён в common `c:sheets/brass`, потому что TFC ванильный heating-рецепт `tfc/recipe/heating/metal/sheet/brass.json` использует тот же тег и возвращает 200 мB — иначе наш 100-мB heating-reцепт `data/tfc_aeronautics/recipe/heating/brass_tight_sheet.json` проиграет, и tight_sheet будет плавиться в 200 мB (см. §6 «Нагрев»). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES` — альтернативный путь через ban+новый recipe-id эквивалентен по результату, но требует лишней записи; override выбран первым по `feedback_trust_recipe_override_convention.md`). Шейдинг-тегов не требуется: `c:ingots/brass` — common-тег (в TFC-сборке включает `tfc:metal/ingot/brass` + `create:brass_ingot`). Recipe-id `create:pressing/brass_ingot` сохраняется |
| `data/tfc_aeronautics/recipe/crafting/white_table_cloth.json` (новый recipe-id, 16 оригиналов забанены) | Create shapeless `create:crafting/logistics/<color>_table_cloth` (16 файлов): 1× `<color>_wool` + 1× `create:andesite_alloy` → 2 `create:<color>_table_cloth`. В TFC-сборке мёртв: `andesite_alloy` — Create-only сплав (требует mechanical mixer), ванильная шерсть — вне TFC-контекста | новый shaped 1×3 `["cCc"]`: 2× `#tfc:cloths` (c) + 1× `tfc_aeronautics:composite` (C) → 1 `create:white_table_cloth` (recipe-id `tfc_aeronautics:crafting/white_table_cloth`). Остальные 15 цветов получаются перекраской белой скатерти: Create-рецепты `<color>_table_cloth_from_other_table_cloth.json` (16 файлов) **оставлены**, тег `create:dyed_table_cloths` содержит `create:white_table_cloth`. `show_notification: false`. **Ветка 2** скилла `recipe-override` (новый recipe-id в namespace `tfc_aeronautics` + 16 записей в `BANNED_RECIPES`: `create:crafting/logistics/{white,orange,magenta,light_blue,yellow,lime,pink,gray,light_gray,cyan,purple,blue,brown,green,red,black}_table_cloth`). Шейдинг-тегов не требуется: `#tfc:cloths` — наш shadow `data/tfc/tags/item/cloths.json` (burlap/wool/silk cloth; в датапаке TFC такого тега нет), `tfc_aeronautics:composite` — прямой item-id из `composite/CompositeRegistration.java`. Файлы `*_table_cloth_clear.json` (16 no-op'ов «снятие краски») и stonecutting-рецепты для andesite/brass/copper не тронуты. **NB**: Create-овские advancement'ы `create:advancement/recipes/building_blocks/crafting/logistics/<color>_table_cloth.json` (критерий `minecraft:recipe_unlocked`) больше не срабатывают — рецептов с такими id не осталось |
| `data/create/recipe/crafting/kinetics/placard.json` | Create shapeless `minecraft:item_frame` + tag `c:plates/brass` → 1 `create:placard` (recipe-id `create:crafting/kinetics/placard`) | тот же `minecraft:crafting_shapeless`, заменён только второй ингредиент: `tfc_aeronautics:metal/tight_sheet/brass` → 1 `create:placard`. Мотивация: в TFC-сборке тег `c:plates/brass` содержит только `create:brass_sheet`, а тот потерял путь получения после override'а `data/create/recipe/pressing/brass_ingot.json` (латунь прессуется в tight sheet) — рецепт placard был фактически мёртв. Serializer, `category`, count и recipe-id не тронуты — pure ingredient swap, без reshape. `show_notification: false`. **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется: `minecraft:item_frame` (TFC item frame'ы не трогает) и `tfc_aeronautics:metal/tight_sheet/brass` — прямые item-id. Recipe-id `create:crafting/kinetics/placard` сохраняется, advancement Create (`data/create/advancement/recipes/misc/crafting/kinetics/placard.json`, критерий `has_item` на `#c:ingots/brass`) засчитывается без правок |
| `data/create/recipe/crafting/logistics/desk_bell.json` | Create shapeless: 1× `create:andesite_casing` + 1× tag `c:plates/gold` → 1 `create:desk_bell` (recipe-id `create:crafting/logistics/desk_bell`). В TFC-сборке `c:plates/gold` содержит только `create:golden_sheet` (Create-only пресс), а TFC-золото в тег не входит — оригинал мёртв | TFC-style shaped 2×3 `[" G ","CCC"]`: 1× `tfc:metal/sheet/gold` (G) + 3× `create:andesite_casing` (C) → 3 `create:desk_bell`. Мотивация: `create:andesite_casing` уже переведён на TFC-путь (`data/create/recipe/item_application/andesite_casing.json`: `#tfc_aeronautics:stripped_logs` + `tfc_aeronautics:composite`), а золото берётся из TFC-ковки вместо Create-пресса. Выход ×3. `show_notification: false` (конвенция проекта). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `create`, без `BANNED_RECIPES`). Шейдинг-тегов не требуется. Recipe-id `create:crafting/logistics/desk_bell` сохраняется, advancement Create (`data/create/advancement/recipes/misc/crafting/logistics/desk_bell.json`) засчитывается без правок |

Для sail/funnel/tunnel потребовался shadow-тег `tfc:cloths`
(`data/tfc/tags/item/cloths.json`): burlap + wool + silk (других cloth items TFC не имеет).
Для `encased_chain_drive` ничего не понадобилось: `c:chains` уже определён в датапаке TFC и закрывает все нужные металлы.
Для `optical_sensor` потребовался наш собственный тег `tfc_aeronautics:gem`
(`src/main/resources/data/tfc_aeronautics/tags/item/gem.json`): 9 TFC-гемов из
`Ore.Type.GEM` enum (amethyst/diamond/emerald/lapis_lazuli/opal/pyrite/ruby/sapphire/topaz).

| **Блиц по 8 предметам из `list.md` (2026-09-21)** — пять override-рецептов в namespace `create`, ветка 1 (recipe-id сохранён, `BANNED_RECIPES` не трогается). Skip/«оставить как есть»: `hose_pulley`, `stock_ticker`, `stock_link`. `_clear`-варианты (`clipboard_clear`, `stock_ticker_clear`, `stock_link_clear`, `redstone_requester_clear`) не трогаем — стандартный shapeless «1× → 1×» для снятия красителя, не зависит от основного recipe-id. Подробности — в `plans/recipe-overrides.md` (запись «Блиц по 8 предметам из list.md (2026-09-21)»); ниже — короткие bullets
  - `data/create/recipe/crafting/kinetics/weighted_ejector.json` — `c:plates/gold` (A) → `tfc:metal/sheet/brass`. Мотивация: `c:plates/gold` в TFC-сборке сводится к `create:golden_sheet` (Create-only золотый лист, требует mechanical press); `tfc:metal/sheet/brass` — кованый латунный лист через TFC anvil. Pattern и остальные ключи без изменений. `show_notification: false`. Recipe-id `create:crafting/kinetics/weighted_ejector` сохраняется, advancement Create засчитывается без правок
  - `data/create/recipe/crafting/curiosities/peculiar_bell.json` — structural reshape 2×1 `["I","P"]` (brass block + brass plate) → `["S","S"]` (двойной латунный лист). Мотивация: `c:storage_blocks/brass` и `c:plates/brass` в TFC-сборке дают Create-only варианты (`create:brass_block` через mechanical mixing, `create:brass_sheet` через mechanical press); 2× `tfc:metal/sheet/brass` через TFC-металлургию. `show_notification: false`. Recipe-id `create:crafting/curiosities/peculiar_bell` сохраняется, advancement Create засчитывается без правок
  - `data/create/recipe/crafting/appliances/clipboard.json` — structural reshape 3×1 `["A","P","G"]` (`create:andesite_alloy` + paper + `#minecraft:planks`) → 2×1 `["P","L"]` (paper + `#tfc:lumber`). Мотивация: `andesite_alloy` Create-only, `#minecraft:planks` в TFC-сборке — TFC-плахи (blocks), а не lumber-items; `#tfc:lumber` — тег из 20 пород обработанных досок (прецедент `clutch.json` / `water_wheel.json`). `show_notification: false`. Recipe-id `create:crafting/appliances/clipboard` сохраняется, advancement Create засчитывается без правок
  - `data/create/recipe/crafting/logistics/redstone_requester.json` — sub-recipe shaped, ключ `A` (был `#c:ingots/iron`) → массив `[tfc:metal/double_ingot/wrought_iron, tfc:metal/ingot/steel]`. Мотивация: `#c:ingots/iron` пуст по TFC-конвенции; wrought-iron double ingot (tier 3) и steel ingot (tier 4) — оба дают рабочий redstone_requester. Синтаксис shaped-ключа как массива — vanilla 1.21.1 inline «любой из» (прецедент `item_hatch.json` для shapeless). `show_notification: false`. Recipe-id `create:crafting/logistics/redstone_requester` сохраняется, advancement Create засчитывается без правок
  - `data/create/recipe/crafting/appliances/crafting_blueprint.json` — structural reshape shapeless (`painting` + `crafting_table`) → shaped 3×3 `["PPP","PWP","PPP"]` (8× paper по периметру + 1× `#tfc:workbenches` в центре). Мотивация: blueprint — «чертёж», в TFC-мире = бумага + рабочий стол; `#tfc:workbenches` — нативный тег TFC из 20 пород (`code_references/TerraFirmaCraft/.../tfc/tags/item/workbenches.json`). `show_notification: false`. Recipe-id `create:crafting/appliances/crafting_blueprint` сохраняется, advancement Create засчитывается без правок
  - **проверено**: JSON валиден × 5 (`python3 -c "import json; json.load(...)"` OK), `./gradlew compileJava` BUILD SUCCESSFUL

### Серия «первые 10 пунктов list.md» (2026-11-08)

Шесть верстачных override'ов (ветка 1 — recipe-id сохранён, advancement'ы Create
засчитываются) и два наковальных (ветка 2 — новый recipe-id в `tfc_aeronautics`
+ запись в `BANNED_RECIPES`). Подробности — в `plans/recipe-overrides.md`, секция
«Серия „первые 10 пунктов list.md“».

| Override | Заменено | На |
|---|---|---|
| `data/create/recipe/crafting/curiosities/brown_toolbox.json` | Create shaped `[" C ","SWS"," L "]` с `#c:plates/gold` — в TFC-сборке мёртв (в теге только `create:golden_sheet`, Create-only пресс) | тот же паттерн, ключ `S` → `tfc_aeronautics:metal/tight_sheet/brass` (тонкий латунный лист, 100 мБ). `create:cogwheel`, `#c:chests/wooden` (40 TFC-сундуков) и `#c:leathers` (TFC-дубильня) живые — не тронуты. Остальные 15 цветов — через спец-рецепт покраски `create:toolbox_dyeing` (не тронут). `show_notification: false`. **Ветка 1** |
| `data/tfc_aeronautics/recipe/anvil/crafter_slot_cover.json` | Create shaped `["AAA"]` с `#c:nuggets/brass` — мёртв (нугетов в TFC нет, `create:brass_nugget` Create-only) | `tfc:anvil`, tier 2: `tfc:metal/rod/brass`, rules `["draw_not_last","punch_last"]` → 3 `create:crafter_slot_cover`. Крышечка — мелкая латунная деталь, в TFC-мире нугетов нет, а латунный стержень — 1-я стадия ковки. `apply_bonus: false`. **Ветка 2** — оригинал `create:crafting/kinetics/crafter_slot_cover` забанен; recipe-id новый (`tfc_aeronautics:anvil/crafter_slot_cover`), advancement Create по этому пути не засчитывается |
| `data/tfc_aeronautics/recipe/anvil/minecart_coupling.json` | Create shaped `["  E"," O ","E  "]` с `create:andesite_alloy` + `#c:plates/iron` — мёртв целиком (Create-only сплав; `c:plates/iron` = только `create:iron_sheet`, а `c:ingots/iron` в TFC пуст) | `tfc:anvil`, tier 3: `tfc:metal/rod/wrought_iron`, rules `["draw_not_last","bend_last"]` → 2 `create:minecart_coupling`. Муфта = загнутый крюк из кованого стержня (прецедент `anvil/copper_valve_handle.json`). `apply_bonus: false`. **Ветка 2** — оригинал `create:crafting/curiosities/minecart_coupling` забанен; recipe-id новый, advancement Create по этому пути не засчитывался и раньше (его `has_item` требует `create:andesite_alloy`) |
| `data/create/recipe/crafting/appliances/copper_diving_helmet.json` | Create shaped `["PPP","PGP"]` с 5× `#c:ingots/copper` + `#c:glass_blocks` (стеклянный **блок** в иллюминаторе) | shapeless: 1× `tfc:metal/helmet/copper` (готовая TFC-броня: `tfc:welding` из `tfc:metal/unfinished_helmet/copper` + медного листа) + 1× `tfc:lens` (линза из TFC-стекловарения) → 1 `create:copper_diving_helmet`. Мотивация: TFC-броня — единственный «медный шлем» в мире, линза — точный иллюминатор; shapeless снимает вопрос раскладки. Smithing-рецепты апгрейда до незерита не тронуты. `show_notification: false`. **Ветка 1** |
| `data/create/recipe/crafting/appliances/copper_diving_boots.json` | Create shaped `["P P","P P","G G"]` с 4× `#c:ingots/copper` + 2× `create:andesite_alloy` (подошва) — Create-only сплав | shapeless: 1× `tfc:metal/boots/copper` (готовая TFC-броня: `tfc:welding` из `tfc:metal/unfinished_boots/copper` + медного листа) + 2× `tfc_aeronautics:composite` (двухслойная подошва) → 1 `create:copper_diving_boots`. Мотивация: композит — универсальный TFC-аналог андезитового сплава; медь берётся из готовых TFC-ботинок, а не из слитков. Примечание: в моде есть `data/tfc_aeronautics/recipe/crushing/copper_boots.json` (`tfc:metal/boots/copper` → 80 × `tfc_aeronautics:powder/copper`) — переработка ботинок обратно в порошок. `show_notification: false`. **Ветка 1** |
| `data/create/recipe/crafting/kinetics/filter.json` (List Filter) | Create shaped `["ASA"]` с `#c:nuggets/iron` + `#minecraft:wool` — мёртв целиком (железных нугетов в TFC нет, ванильная шерсть недостижима) | тот же паттерн, ключ `A` → `tfc:metal/rod/wrought_iron`, ключ `S` → tag `tfc:cloths` (наш shadow-тег: burlap/wool/silk cloth) → 2 `create:filter`. `show_notification: false`. **Ветка 1**. `filter_clear.json` не тронут |
| `data/create/recipe/crafting/kinetics/attribute_filter.json` | Create shaped `["ASA"]` с `#c:nuggets/brass` + `#minecraft:wool` — мёртв целиком | тот же паттерн, ключ `A` → `tfc:metal/rod/brass`, ключ `S` → tag `tfc:cloths` → 2 `create:attribute_filter`. Металловая иерархия Create (iron → brass → zinc) сохранена по TFC-тирам (wrought_iron 3 / brass 2 / zinc 1). `show_notification: false`. **Ветка 1**. `attribute_filter_clear.json` не тронут |
| `data/create/recipe/crafting/kinetics/package_filter.json` | Create shaped `["ASA"]` с `#c:nuggets/zinc` + `#minecraft:wool` — мёртв целиком | тот же паттерн, ключ `A` → `tfc:metal/rod/zinc`, ключ `S` → tag `tfc:cloths` → 2 `create:package_filter`. `show_notification: false`. **Ветка 1**. `package_filter_clear.json` не тронут |
| `data/create/recipe/crafting/appliances/copper_backtank.json` | Create shaped `["AGA","PBP"," P "]` с 2× `create:andesite_alloy` (A) + `create:shaft` (G) + тег `c:storage_blocks/copper` (B) + тег `c:ingots/copper` (P, ×3) → 1. В TFC-сборке мёртв `create:andesite_alloy` (Create-only сплав, циклически требует mechanical mixer) | тот же паттерн: `A` → `tfc_aeronautics:composite` (композитный каркас/крепление), `B` → `create:fluid_tank` (переносной бак = уменьшенный стационарный бак; в TFC-сборке доступен, т.к. у нас переопределён `data/create/recipe/crafting/kinetics/fluid_tank.json` → `tight_sheet/copper` + `tfc:barrels`), `G` и `P` без изменений (в TFC это `tfc:metal/ingot/copper`). Smithing-апгрейд `create:netherite_backtank` не тронут. `show_notification: false`. **Ветка 1** |
| `data/create/recipe/crafting/schematics/schematicannon.json` | Create shaped `[" I ","LIL","SDS"]` с 2× `minecraft:iron_block` (I) + тег `minecraft:logs` (L, ×2) + `minecraft:dispenser` (D) + 2× `minecraft:smooth_stone` (S) → 1. В TFC-сборке мёртвы все четыре вида ингредиентов (ванильного железа и камня нет, диспенсер требует булыжника) | тот же паттерн: `I` → `create:industrial_iron_block` (×2; наш anvil-путь `tfc_aeronautics:anvil/industrial_iron_block_{cast_iron,steel}`, апстримный stonecutting забанен), `L` → `#tfc:lumber` (20 пород TFC), `S` → `#c:stones/smooth` (21 порода TFC), `D` → `tfc_aeronautics:composite` (корпус/затвор — аналога диспенсера в TFC нет). `show_notification: false`. **Ветка 1** |
| `data/simulated/recipe/rope_connector.json` | Simulated shaped 1×2 `["I","S"]` с тегом `c:plates/iron` (I) + `create:industrial_iron_block` (S) → 1. В TFC-сборке `c:plates/iron` мёртв (в теге только `create:iron_sheet`, Create-only лист) | тот же паттерн, ключ `I` → `#tfc_aeronautics:iron_sheet` (umbrella-тег на 3 железных листа: `create:iron_sheet`, `tfc:metal/sheet/wrought_iron`, `tfc_aeronautics:metal/tight_sheet/steel`), `S` без изменений. **Выход ×1 → ×4**: лист и блок — крупные заготовки, четыре небольших соединителя из одной заготовки ложится в логику «одна заготовка → N деталей» (как `tfc_aeronautics:anvil/*`: 1 слиток → 2–8 деталей). `show_notification: false`. **Ветка 1** |
| `data/simulated/recipe/auger_shaft.json` | Simulated shapeless `create:chute` + `create:shaft` + тег `c:plates/iron` → 2. В TFC-сборке `c:plates/iron` мёртв | чистый свап одного ингредиента: `create:chute` + `create:shaft` + `tfc_aeronautics:metal/tight_sheet/wrought_iron` → 2. Формат (shapeless), count и recipe-id без изменений. `simulated:auger_cog` отдельного override'а не требует — апстримные своп-рецепты `auger_cog_from_auger_shaft.json` / `auger_shaft_from_auger_cogwheel.json` делают его доступным автоматически. `show_notification: false`. **Ветка 1** |
| `data/simulated/recipe/red_portable_engine.json` | Simulated shaped 1×3 `["G","E","B"]` с тегом `c:plates/iron` (G) + `simulated:engine_assembly` (E) + `minecraft:blast_furnace` (B) → 1. В TFC-сборке мёртвы оба крайних ключа (`c:plates/iron` и ванильная доменная печь) | TFC-style shaped 3×3 `[" B ","MEM"," S "]`: `B` = `tfc:brass_mechanisms` (клапанный механизм / головка блока — замена `minecraft:blast_furnace`; **угля в рецепте нет**, топливо подаётся в движок в рантайме, см. [раздел 17](#17-топливо-tfc-в-simulatedportable_engine)), `E` = `simulated:engine_assembly` (апстрим), `M` = `tfc_aeronautics:metal/tight_sheet/copper` (×2 — медные трубки/колбы), `S` = `tfc_aeronautics:composite` (опора/рама). Остальные 15 цветов — через `simulated:portable_engine_dyeing` (любой движок + краска), не трогаем. `show_notification: false`. **Ветка 1** |
| `data/simulated/recipe/mechanical_crafting/docking_connector.json` | Simulated `create:mechanical_crafting` 4×4 `["ICI"," C ","PAP","BEB"]` (`accept_mirrored: true`) с 2× тег `c:plates/iron` (I) + 2× тег `c:plates/brass` (B) + 2× `minecraft:piston` (P) + `create:chute` (C) + `create:brass_casing` (A) + `create:electron_tube` (E) → 2. В TFC-сборке мёртвы оба тега `c:plates/*` | тот же паттерн и та же машина: `I` → `tfc_aeronautics:metal/tight_sheet/wrought_iron` (×2), `B` → `tfc_aeronautics:metal/tight_sheet/brass` (×2), `P` = `minecraft:piston` **остаётся как есть** — TFC переопределяет ванильный рецепт пистона на TFC-материалы (`data/minecraft/recipe/piston.json`: `tfc:lumber` + `c:cobblestones/normal` + `tfc:brass_mechanisms` + `c:dusts/redstone`), т.е. поршень в TFC-сборке крафтится и является натуральным «выдвижным приводом» стыковки. `C`, `A`, `E` без изменений. `show_notification: false`. **Ветка 1** |
| `data/tfc_aeronautics/recipe/crafting/mounted_potato_cannon.json` (новый recipe-id, оригинал забанен) | Create Aeronautics `create:mechanical_crafting` 3×4 `["SR  ","KCPP","SR  "]` с 2× тег `c:plates/copper` (S) + 2× тег `c:dusts/redstone` (R) + `minecraft:dried_kelp_block` (K) + `create:cogwheel` (C) + 2× `create:fluid_pipe` (P) → 1. В TFC-сборке мёртвы `c:plates/copper` (после бана `create:pressing/copper_ingot` в теге остался только недостижимый `create:copper_sheet`), `minecraft:dried_kelp_block` и umbrella-тег `c:dusts/redstone` | тот же паттерн: `S` → `tfc_aeronautics:metal/tight_sheet/copper` (×2 — медная обшивка), `K` → `tfc_aeronautics:rubber` (резиновая камера; `tfc_aeronautics:recipe/mixing/rubber.json` — латекс + уголь + уксус; прецедент — `hose_pulley.json` и серия шин offroad), `R` → `minecraft:redstone` (прямой item-id вместо umbrella-тега), `C` и `P` без изменений. Закрывает TODO плана про потребителей `c:plates/copper`. `show_notification: false`. **Ветка 2** (новый recipe-id `tfc_aeronautics:crafting/mounted_potato_cannon` + BAN `aeronautics:mechanical_crafting/mounted_potato_cannon`) — ветка 1 не годится: `aeronautics` лежит jarjar-подмодом внутри `create-aeronautics-bundled` и его датапак выигрывает коллизию namespace'ов (как у шин offroad) |
| `data/tfc_aeronautics/recipe/crafting/propeller_bearing.json` (новый recipe-id, оригинал забанен) | Create Aeronautics shaped 3×3 `[" A "," S "," B "]` с тегом `minecraft:wooden_slabs` (A) + тегом `c:plates/iron` (S) + `create:brass_casing` (B) → 1. В TFC-сборке `c:plates/iron` мёртв | форма апстрима сохранена, меняется **только** ключ `S` → `#tfc_aeronautics:iron_sheet` (тот же umbrella-тег на 3 железных листа). `A` и `B` без изменений — в TFC живые (TFC переопределяет `minecraft:wooden_slabs` под 20 пород; `create:brass_casing` крафтится через наш item_application-путь). `show_notification: false`. **Ветка 2** (новый recipe-id `tfc_aeronautics:crafting/propeller_bearing` + BAN `aeronautics:propeller_bearing`) — по причине приоритета jarjar-датапака |
| `data/tfc_aeronautics/recipe/crafting/gyroscopic_propeller_bearing.json` (новый recipe-id, оригинал забанен) | Create Aeronautics shaped 3×3 `[" A "," G "," B "]` с тегом `minecraft:wooden_slabs` (A) + `simulated:gyroscopic_mechanism` (G) + `create:brass_casing` (B) → 1. В TFC-сборке мёртв `c:plates/iron` (тот же тег, что в апстримном `propeller_bearing.json`) | форма апстрима сохранена, `S` → `#tfc_aeronautics:iron_sheet` (тот же umbrella-тег), `A`, `G`, `B` без изменений (`simulated:gyroscopic_mechanism` у нас переопределён через `simulated:sequenced_assembly/gyroscopic_mechanism.json`). `show_notification: false`. **Ветка 2** (новый recipe-id `tfc_aeronautics:crafting/gyroscopic_propeller_bearing` + BAN `aeronautics:gyroscopic_propeller_bearing`) |
| `data/tfc_aeronautics/recipe/crafting/wheel_mount.json` (новый recipe-id, оригинал забанен) | Create Offroad shaped 1×3 `["C","S","P"]` с `create:andesite_casing` (C) + `simulated:spring` (S) + `create:iron_sheet` (P) → 1. В TFC-сборке `create:iron_sheet` мёртв (Create-only лист, требует mechanical press) | форма апстрима сохранена, меняется **только** ключ `P` → `#tfc_aeronautics:iron_sheet` (тот же umbrella-тег). `C` и `S` без изменений — в TFC живые (`create:andesite_casing` через наш item_application-путь; `simulated:spring` — апстримный рецепт забанен, у нас `tfc_aeronautics:anvil/spring.json`, стальной стержень tier 4 → 2 пружины). `show_notification: false`. **Ветка 2** (новый recipe-id `tfc_aeronautics:crafting/wheel_mount` + BAN `offroad:wheel_mount`) — по причине приоритета jarjar-датапака |
| `data/simulated/recipe/mechanical_crafting/plunger_launcher.json` | Simulated `create:mechanical_crafting` 3×4 `["   P","AMFR","CC P"]` (`accept_mirrored: true`): `create:andesite_alloy` (A) + `minecraft:copper_ingot` (C, ×2) + `create:fluid_pipe` (F) + `create:precision_mechanism` (M) + тег `c:slimeballs` (P, ×2) + `simulated:rope_coupling` (R) → 1 `simulated:plunger_launcher`. В TFC-сборке мёртвы `create:andesite_alloy` (Create-only сплав, циклически требует mechanical mixer) и `minecraft:copper_ingot` (в TFC медь — только `tfc:metal/ingot/copper`) | тот же паттерн и та же машина, меняются **только** два ключа: `A` → `tfc_aeronautics:composite` (композитный корпус — тот же свап, что в `physics_assembler.json` / `package_frogport.json` / `red_portable_engine.json`), `C` → `tfc:metal/ingot/copper` (×2 — медные трубки/гильзы). `F` = `create:fluid_pipe` (наш anvil-путь `tfc_aeronautics:anvil/fluid_pipe.json`), `M` = `create:precision_mechanism` (наш `data/create/recipe/sequenced_assembly/precision_mechanism.json`), `P` = тег `c:slimeballs` (наш shadow → `tfc:glue`, см. [раздел 20](#20-замена-slimeball-на-tfcglue)), `R` = `simulated:rope_coupling` (свопная конвертация с `tfc:rope`, см. [раздел 26](#26-бесплатная-конвертация-tfcrope--simulatedrope_coupling)) — без изменений. `show_notification` не добавляем (как и в апстриме, файл без него). **Ветка 1** скилла `recipe-override` (recipe-id в namespace `simulated`, без `BANNED_RECIPES`) — recipe-id `simulated:mechanical_crafting/plunger_launcher` сохраняется, advancement Simulated засчитывается без правок |
| `data/tfc_aeronautics/recipe/crafting/rockcutting_wheel.json` (новый recipe-id, оригинал забанен) | Create Offroad shaped 1×3 `["C","G","S"]` с `create:crushing_wheel` (C) + `create:industrial_iron_block` (G) + `create:iron_sheet` (S) → 1 `offroad:rockcutting_wheel`. В TFC-сборке мёртв `create:iron_sheet` (Create-only лист, требует mechanical press) | форма апстрима сохранена, меняется **только** ключ `S` → `#tfc_aeronautics:iron_sheet` (тот же umbrella-тег на 3 железных листа: `create:iron_sheet`, `tfc:metal/sheet/wrought_iron`, `tfc_aeronautics:metal/tight_sheet/steel`). `C` и `G` без изменений — в TFC живые (`create:crushing_wheel` — наш override `data/create/recipe/mechanical_crafting/crushing_wheel.json`; `create:industrial_iron_block` — наш anvil-путь `tfc_aeronautics:anvil/industrial_iron_block_{cast_iron,steel}.json`). `show_notification: false`. **Ветка 2** (новый recipe-id `tfc_aeronautics:crafting/rockcutting_wheel` + BAN `offroad:rockcutting_wheel`) — по причине приоритета jarjar-датапака, как у `offroad:wheel_mount`. Побочный эффект: advancement Offroad `data/offroad/advancement/recipes/misc/rockcutting_wheel.json` больше не засчитывается (он привязан к старому recipe-id) — прецедент `wheel_mount` |

**Схематики (`empty schematic`, `schematic and quill`) — переопределение отменено.** Оригинальные Create-рецепты (`create:crafting/schematics/empty_schematic` — shapeless `minecraft:paper` + `#c:dyes/light_blue`; `create:crafting/schematics/schematic_and_quill` — shapeless `create:empty_schematic` + `#c:feathers`) полностью рабочие в TFC-сборке: бумага — `tfc/recipe/scraping/paper.json`, все 16 ванильных красок — TFC-quern, перо — павлин (`c:feathers` используется самим TFC для стрел и scribing table). Наши версии (`tfc:unrefined_paper` / `tfc:papyrus`) удалены как лишние — в `list.md` эти пункты снова `[ ]`.

Сюда же добавлять новые простые замены (зеркально — в `plans/recipe-overrides.md`).

---

## 20. Замена slimeball на `tfc:glue`

TFC регистрирует собственный клей — `tfc:glue` (`TFCItems.java:223`, простой `Item` без capability и без fluid-формы). Тематически это аналог ванильного slimeball: клейкий ингредиент для клейки, склеивания и пропитки. В Create и Simulated slimeball встречается во многих местах, и эта механика делает `tfc:glue` полностью взаимозаменяемым с ним — везде, где slimeball принимается сейчас, клей тоже будет принят.

Подробный дизайн: `docs/superpowers/specs/2026-08-15-tfc-glue-slimeball-substitution-design.md`. Реализация — план `plans/glue-substitution.md`.

### Подход

Большинство контекстов, где Create и Simulated принимают slimeball, уже фильтруют по тегу, а не по конкретному предмету. Поэтому основной путь — **расширить slimeball-теги** клеем. Исключения:

- Один рецепт Simulated (`plunger_launcher`) использует хардкод `minecraft:slime_ball` в JSON и не покрывается тегом — для него сделан shadow-override.
- Рецепт `create:super_glue` формально фильтрует по `c:slimeballs` (то есть подстановка тега работает), но **второй и третий ингредиенты** (`c:nuggets/iron`, `c:plates/iron`) в TFC-сборке пусты — TFC заменяет железо на wrought iron и не публикует `c:`-теги для nuggets/plates. Поэтому весь рецепт переписан на shapeless из двух TFC-шных предметов: `tfc_aeronautics:metal/tight_sheet/steel` + `tfc:glue`.

### Что покрывается

| Контекст | Где | Покрытие |
|----------|-----|----------|
| Create recipe `super_glue` | `data/create/recipe/crafting/kinetics/super_glue.json` | **полная замена** на shapeless `tight_sheet/steel + tfc:glue` (исходный recipe невозможен в TFC) |
| Create recipe `sticker` | `data/create/recipe/crafting/kinetics/sticker.json` | фильтр по `c:slimeballs` |
| Create recipe `sticky_mechanical_piston` | `data/create/recipe/crafting/kinetics/sticky_mechanical_piston.json` | фильтр по `c:slimeballs` |
| Create recipe `package_frogport` | `data/create/recipe/crafting/logistics/package_frogport.json` | фильтр по `c:slimeballs` |
| Create runtime: нанесение клея на chassis | `AbstractChassisBlock#useItemOn` | `Tags.Items.SLIMEBALLS` |
| Create runtime: конверсия механического поршня в sticky | `MechanicalPistonBlock#useItemOn` | `Tags.Items.SLIMEBALLS` |
| Simulated logic: merging glue | `simulated:merging_glue` item tag | `#c:slime_balls` (с подчёркиванием) |
| Simulated recipe `plunger_launcher` | `data/simulated/recipe/mechanical_crafting/plunger_launcher.json` | хардкод slimeball → shadow-override |
| Simulated recipe `honey_glue` (басин) | `data/simulated/recipe/filling/honey_glue.json` | **тень-отключение** (см. ниже) |

### Файлы

| Файл | Действие | Назначение |
|------|----------|------------|
| `src/main/resources/data/c/tags/item/slimeballs.json` | создать | добавить `tfc:glue` в `c:slimeballs` (Create-тег, без подчёркивания) |
| `src/main/resources/data/c/tags/item/slime_balls.json` | создать | добавить `tfc:glue` в `c:slime_balls` (Simulated-тег, с подчёркиванием) |
| `src/main/resources/data/simulated/recipe/mechanical_crafting/plunger_launcher.json` | создать | shadow оригинального рецепта; ключ `P`: `"item": "minecraft:slime_ball"` → `"tag": "c:slimeballs"` |
| `src/main/resources/data/create/recipe/crafting/kinetics/super_glue.json` | создать | полная замена: вместо `["AS","NA"]` (slimeball + iron nugget + iron plate) — shapeless `tfc_aeronautics:metal/tight_sheet/steel + tfc:glue`. Исходный рецепт в TFC-сборке невозможно скрафтить: `c:nuggets/iron` и `c:plates/iron` пусты, так как TFC заменяет железо на wrought iron и не публикует `c:`-теги для nuggets/plates |
| `src/main/resources/data/simulated/recipe/filling/honey_glue.json` | создать | тень, отключающая исходный басин-рецепт `create:filling`. Исходный рецепт требует `create:iron_sheet` (нет в TFC) + 500 мБ `c:honey` (тег пуст в TFC) → `simulated:honey_glue`. Новая тень требует `minecraft:bedrock` + несуществующий fluid-тег → `minecraft:stick`: никогда не сматчится, но остаётся валидным datapack-JSON, чтобы datapack-загрузчик не ругался |

### Что НЕ меняется

- **Java-код** — ни одного изменения, всё data-only.
- **Рецепт `simulated:honey_glue` через басин** — исходный `create:filling`-рецепт отключён, потому что в TFC-сборке он невозможен (`create:iron_sheet` не существует, `c:honey` пуст). Альтернативный путь к `simulated:honey_glue` — это наш собственный shapeless-рецепт `tfc:glue + tfc_aeronautics:resin_clump + tfc_aeronautics:metal/tight_sheet/steel` (`data/simulated/recipe/crafting/honey_glue.json`); сам предмет переименован в «Смоляной клей» (`Resin Glue`).
- **`SuperGlueItem.java:63`** — там формируется return-стек `minecraft:slime_ball`, это косметика, на поведение клея-как-ингредиента не влияет.
- **Ponder-сцены Simulated** — там slimeball используется только как визуальная подсказка.
- **Поведение slimeball** — slimeball по-прежнему работает во всех исходных рецептах без изменений; добавление `tfc:glue` аддитивно.

### Почему два тега, а не один

Create и Simulated исторически используют разные slimeball-теги:

- `c:slimeballs` (без подчёркивания) — NeoForge common tag, разрешается в `Tags.Items.SLIMEBALLS`. Create использует именно его.
- `c:slime_balls` (с подчёркиванием) — Simulated вводит свой tag и подключает его к `simulated:merging_glue` через `addTag`.

Оба тега нужно расширить, чтобы покрыть все контексты. Для shadow-override рецепта используется `c:slimeballs` как более распространённый и идиоматичный для Create.

### Smoke-проверка в игре

- [x] Скрафтить `super_glue` через новый shapeless-рецепт `tight_sheet/steel + tfc:glue` — должно сработать.
- [x] Скрафтить `sticker`, `sticky_mechanical_piston`, `package_frogport` — должны принимать `tfc:glue` (через тег `c:slimeballs`).
- [x] ПКМ по chassis с клеем в руке — должно приклеить.
- [x] ПКМ по механическому поршню с клеем — должно превратить в sticky.
- [x] Использовать клей на блоке merging glue — должно сработать.
- [x] Собрать `plunger_launcher` через Create mechanical craft с клеем вместо slimeball — должно сработать.

---

## 21. Наковальни для остальных металлов (Tier-1 Anvils)

TFC регистрирует наковальню только для металлов с `toolTier` (медь, бронзы, кованое железо, стали). Остальные 19 металлов — висмут, латунь, золото, никель, розовое золото, серебро, олово, цинк, стерлинговое серебро, чугун, кричное железо, слабые стали, высокоуглеродистые стали, неизвестный сплав — наковальни не имеют. Эта подсистема добавляет для каждого из них tier-1 наковальню: «даунгрейд»-вариант с полной функциональностью TFC-Forge, но с тиром ниже «настоящих» наковален из тех металлов, где они есть. Подробный дизайн: [`plans/anvil.md`](../plans/anvil.md).

### Регистрация

Точка входа: `ru.tfc_aeronautics.anvil.AnvilRegistration`. На статической инициализации перебирает `Metal.values()`, фильтрует металлы, у которых TFC уже регистрирует наковальню (`Metal.BlockType.ANVIL.has(metal)`), и для оставшихся 19 регистрирует блок + BlockItem.

- Блок: TFC-овский `net.dries007.tfc.common.blocks.devices.AnvilBlock` напрямую (без подкласса). Тир жёстко зашит как `1` в конструкторе. Это работает, потому что мы цепляем блок к `TFCBlockEntities.ANVIL` — его `static interactWithAnvil` хелпер и `AnvilContainer` меню-фабрика ожидают именно этот BE-тип.
- BlockEntity: TFC-овский `AnvilBlockEntity`, без подкласса. Его 2-arg конструктор хардкодит `TFCBlockEntities.ANVIL.get()` как `this.type`, поэтому `getType()` совпадает с тем, что меню-фабрика TFC передаёт в `level.getBlockEntity(pos, type)` — иначе открытие меню падает с `NoSuchElementException`.
- Свойства блока: `ExtendedProperties.of().mapColor(metal.mapColor()).noOcclusion().sound(SoundType.ANVIL).strength(10F, 10F).requiresCorrectToolForDrops().blockEntity(TFCBlockEntities.ANVIL)` — тот же набор, что в TFC-фабрике `Metal.BlockType.ANVIL`.
- Имя: `tfc_aeronautics:metal/anvil/<металл>` (например, `metal/anvil/bismuth`, `metal/anvil/high_carbon_red_steel`, `metal/anvil/unknown`). Совпадает с TFC-овским `tfc:metal/anvil/<металл>` по структуре — мы идём тем же путём, чтобы в логах и табе группа «metal/anvil» визуально стояла рядом.
- Карта `Map<Metal, DeferredHolder<...>>` в публичных полях `ANVILS` / `ANVIL_ITEMS` — для итерирования в креатив-табе и будущих рецептах.

`AnvilRegistration.register(modEventBus)` вызывается в `TFCAeronautics#TFCAeronautics` после `BurlapRegistration` и до `CreativeTabs`. Внутри регистрирует два `DeferredRegister`: `BLOCKS` и `ITEMS`. Также подписывается на `RegisterEvent` для реестра `BLOCK_ENTITY_TYPE` — когда TFC забиндит свой `TFCBlockEntities.ANVIL`, мы расширяем его `validBlocks` через рефлексию (см. ниже). Раньше расширение делалось жадно из supplier'а регистрации блока — это приводило к NPE при запуске, потому что `TFCBlockEntities.ANVIL` ещё не был забинден. Креатив-таб пополняется через `AnvilRegistration.ANVIL_ITEMS.values().forEach(i -> output.accept(i.get()))`.

### Расширение `TFCBlockEntities.ANVIL.validBlocks`

У TFC-овского `TFCBlockEntities.ANVIL.get().validBlocks` нет наших 19 блоков, и `BlockEntityType.create(pos, state)` валится с `IllegalStateException`, если в `validBlocks` нет блока, который пытаются поставить. Подменить BE-тип на свой — нельзя: TFC-овская меню-фабрика `AnvilContainer` хардкодит `TFCBlockEntities.ANVIL.get()` при поиске BE (см. `RegistrationHelpers.registerBlockEntityContainer`), поэтому иначе клиент не откроет меню.

Решение — рефлексивно дополнить `validBlocks` нашими 19 блоками в `extendTfcAnvilTypeValidBlocks()`. Метод вызывается из `RegisterEvent` для `BLOCK_ENTITY_TYPE` (т.е. когда TFC уже забиндил свой `ANVIL`-тип, а наши блоки уже зарегистрированы в `BLOCKS`):

- `BlockEntityType.validBlocks` — `private final Set<Block>`. В Minecraft 1.21.1 — `ObjectLinkedOpenHashSet` (мутабельный), `addAll(ours)` обычно работает. Если это всё же `ImmutableSet` (на каком-нибудь форке Mojang-а) — `UnsupportedOperationException` ловится, и поле подменяется новой мутабельной копией через рефлексию.
- Метод `synchronized` + `extendedTfcAnvilType` флаг, чтобы не прогонять рефлексию 19 раз подряд при cold-start.

Альтернатива через mixin рассматривалась, но отвергнута: `validBlocks = final`, mixin-ом не переопределить, а перезапись сеттера слишком хрупкая.

### Получение

Крафт из слитков (3×3 с пустым центром, 8 слитков на наковальню):

- `data/tfc_aeronautics/recipe/crafting/metal/anvil/<металл>.json` (×19) — shaped `minecraft:crafting_shaped`, паттерн `###` / ` # ` / `###`, ключ `#` → `c:double_ingots/<металл>` для 10 металлов с покрытием (bismuth, brass, cast_iron, gold, nickel, rose_gold, silver, sterling_silver, tin, zinc) или `c:ingots/<металл>` для 9 без покрытия (pig_iron, weak_*, high_carbon_*, unknown). Результат — блок наковальни, count 1.
- Зеркалит форму TFC-овского рецепта для собственных наковален (`data/tfc/recipe/crafting/metal/anvil/<металл>.json` — те же 3×3 с полой серединой), но для 10 покрытых металлов — `c:double_ingots/<металл>` (8 двойных слитков, паттерн тот же), для 9 непокрытых — `c:ingots/<металл>` (8 одинарных). Для непокрытых добавлены `tfc:heating` рецепты на 700 mB жидкого металла (см. ниже).

### Модель и текстура

Полностью TFC-овские ассеты, ничего нового не рисуем:

- `assets/tfc_aeronautics/blockstates/metal/anvil/<металл>.json` — 4 facing-варианта, повороты `y=90/180/270/0` (как у TFC-овской `metal/anvil/<металл>.json`).
- `assets/tfc_aeronautics/models/block/metal/anvil/<металл>.json` — `parent: tfc:block/anvil`, `textures.all = tfc:block/metal/smooth/<металл>`, `textures.particle = tfc:block/metal/smooth/<металл>`.
- `assets/tfc_aeronautics/models/item/metal/anvil/<металл>.json` — однострочный `parent: tfc_aeronautics:block/metal/anvil/<металл>` (текстура `#all` наследуется через блок-модель, как и в TFC).

`UNKNOWN` — единственный специальный случай: `tfc:block/metal/smooth/unknown.png` существует (серый placeholder), так что рецепт и текстура работают штатно.

### Конвенции

- Имя блока: `metal/anvil/<металл>` (английское TFC-овское имя через `Metal.getSerializedName()`). Тот же путь, что у TFC-овских наковален (`tfc:metal/anvil/<металл>`), чтобы в логах/табе было визуальное соседство.
- Lang-ключ: `block.tfc_aeronautics.metal.anvil.<металл>` (с точками — слеши в путях конвертируются в точки по TFC-овской конвенции).
- Все 19 блоков — tier-1, без исключений. Tier передаётся вторым аргументом в конструктор `AnvilBlock`. Tier=0 не используется: TFC-овский `AnvilBlockEntityRenderer` имеет мёртвую ветку `tier == 0 ? 0.875f : 0.6875f` для Y-offset рендера предметов, из-за чего предметы «парят» над поверхностью. Rock anvil TFC использует другой `BlockEntity` и этот рендерер не вызывает, поэтому аналогия с rock anvil не работает.
- Подклассы `TierZeroAnvilBlock` и `CustomAnvilBlockEntity` НЕ нужны: `TFCBlockEntities.ANVIL.get()` принимается меню-фабрикой TFC, а 19 наших блоков мы добавляем в её `validBlocks` через рефлексию. Альтернативный путь (свой BE-тип) ломает клиентское открытие меню — подробнее см. секцию «Расширение `TFCBlockEntities.ANVIL.validBlocks`» выше.
- Рецепт `minecraft:crafting_shaped`, не `tfc:anvil`: tier-1 наковальня доступна с самого начала, не требуется наковальня-же для крафта наковальни.
- Lang-ключи: `block.tfc_aeronautics.metal.anvil.<металл>` → «<Metal> Anvil» (`en_us.json`, например «Bismuth Anvil») / «<металл-по-русски> наковальня» или «Наковальня из <металл-по-русски>» (`ru_ru.json`, по TFC-овской конвенции: «Висмутовая наковальня», «Наковальня из слабой синей стали»).

### Совместимость с TFC-овскими `tfc:anvil`-рецептами

`AnvilRecipe.getAll(level, input, MAX_TIER)` фильтрует рецепты по `minTier <= tier`. У всех металлических `tfc:anvil`-рецептов `minTier = metal.tier() >= 1`. С tier=1 наши наковальни автоматически принимают любые `tfc:anvil`-рецепты с `minTier = 1` (например, для олова или розового золота, если такие рецепты есть). Это by design: downgrade-наковальня должна быть совместима с низкотировыми рецептами.

### Чего НЕ делать

- **Не добавлять варианты tier≥2** для этих металлов. Идея подсистемы — единый tier-1 даунгрейд. Если понадобится «настоящая» наковальня из этих металлов — пусть это делает TFC.
- **Не использовать tier=0.** TFC-овский `AnvilBlockEntityRenderer` рисует предметы выше на `tier == 0` (мёртвая ветка `0.875f` vs `0.6875f`), и в vanilla TFC tier=0 для `AnvilBlockEntity` не используется — он зарезервирован для rock anvil, который использует другой BE.
- **Не модифицировать TFC-овские наковальни.** 9 «настоящих» TFC-наковален (`copper, wrought_iron, bronze, bismuth_bronze, black_bronze, steel, black_steel, blue_steel, red_steel`) живут как жили, фильтрация через `Metal.BlockType.ANVIL.has(metal)` их не затрагивает.
- **Не подменять BE-тип на свой.** TFC-овская `AnvilContainer` меню-фабрика хардкодит `TFCBlockEntities.ANVIL.get()` при поиске BE, поэтому свой BE-тип (`tfc_aeronautics:anvil`) приводит к крашу при открытии меню (`NoSuchElementException`). Используем TFC-овский BE-тип и расширяем его `validBlocks` через рефлексию — единственный способ сохранить совместимость с TFC-меню.
- **Не добавлять `c:double_ingots/<металл>` tag-shadow и casting для 9 непокрытых.** Эти металлы (`pig_iron, weak_*, high_carbon_*, unknown`) не имеют подтега в TFC; tag-shadow потребует регистрации `metal/double_ingot/<металл>` + casting-рецептов — за рамками задачи. Anvil-крафт для них остаётся на `c:ingots/<металл>` (8 одинарных), а переплавка наковальни — сниженные 700 mB.

---

## 22. Цепи TFC в `chain_conveyor` (TFC-aware Chain Conveyor)

`create:chain_conveyor` жёстко зашит на `Items.CHAIN` в пяти местах Java-кода (`ChainConveyorConnectionHandler.isChain`, `ChainConveyorBlock.useItemOn`, `ChainConveyorBlock.onSneakWrenched`, `ChainConveyorBlockEntity.chainDestroyed` × 2, `ChainConveyorRenderer.renderChain`). Ни одно из них не сверяется с тегом — datapack-тени бесполезны. TFC поставляет 9 металлических цепей (`bismuth_bronze, black_bronze, bronze, copper, wrought_iron, steel, black_steel, blue_steel, red_steel`), все объединены в `c:chains`. Игрок не может построить `chain_conveyor` из стальной цепи.

Решение — **полный source-copy** исходников Create в наш пакет `ru.tfc_aeronautics.chain` под id `tfc_aeronautics:chain_conveyor`. Никаких mixin-ов: 16 verbatim-копий + 2 frogport-файла + 3 инфраструктурных файла регистрации. Старый `create:chain_conveyor` остаётся в мире (забанен по рецепту и убран из creative-таба `create:base`); миграция не делается.

> **Disclaimer по устаревшей спеке:** документ
> `docs/superpowers/specs/2026-08-16-chain-conveyor-tfc-chains-design.md`
> описывает провалившийся mixin-подход (см.
> `InvalidMixinException ... contains non-private static method
> aeronautics$renderChainWithTexture`). **Не использовать как референс.**
> Актуальный план реализации — [`plans/chain-conveyor.md`](plans/chain-conveyor.md).

### Решение: source-copy

Полностью скопированы 16 Java-классов из
`code_references/Create/src/main/java/com/simibubi/create/content/kinetics/chainConveyor/`
в наш пакет `ru.tfc_aeronautics.chain` (общие) и `ru.aeronautics.client.chain`
(клиентские). Имена короткие (без префикса `ChainConveyor`):
`Block`, `BlockEntity`, `ConnectionHandler`, `ConnectionPacket`,
`InteractionHandler`, `Package`, `Shape`, `RoutingTable`,
`ChainPackageInteractionPacket`, `ServerboundRidingPacket`,
`ClientboundRidingPacket` — плюс клиентские `Renderer`, `Visual`,
`RidingHandler`, `PackageInteractionHandler`. Префикс остаётся только там,
где он исторически устоялся и его трогать вредно (`ChainPackageInteractionPacket`,
`ClientboundRidingPacket`).

Классы Create (`com.simibubi.create.content.kinetics.chainConveyor.*`)
импортировать нельзя — нигде в наших файлах. Базовые публичные классы Create
(`KineticBlock`, `KineticBlockEntity`, `AllTags`, `AllPartialModels`,
`FrogportBlockEntity`, `PackagePortTarget`, `CreateRegistries`) импортируются
свободно. Сеттеры `Items.CHAIN` / `Blocks.CHAIN` заменены на per-connection
lookup (см. ниже).

### Per-connection тип цепи

Публичное поле в `ChainConveyorBlockEntity` (рядом с `connections: Set<BlockPos>`):

```java
public Map<BlockPos, ResourceLocation> connectionChains = new HashMap<>();
```

Ключ — относительный `BlockPos` (как у `connections`); значение — `ResourceLocation`
предмета-цепи. Карта сериализуется под NBT-ключом `ConnectionChains` в
`write(...)` и `writeSafe(...)` (две точки — синк клиент/сервер). `read(...)`
десериализует обратно. **Lazy-fallback** на `Items.CHAIN.getKey()` для соединений
из `connections`, отсутствующих в `connectionChains` (старые чанки без нового
NBT-ключа).

#### Жизненный цикл `connectionChains`

| Действие | Что делается |
|---|---|
| `addConnectionTo(BlockPos target, ResourceLocation chainItemId)` | Новая двухпараметровая сигнатура: `connectionChains.put(localTarget, chainItemId)` сразу после `connections.add(...)`. |
| `removeConnectionTo(BlockPos target)` | `connectionChains.remove(localTarget)` параллельно `connectionStats.remove(localTarget)`. |
| `chainDestroyed(BlockPos, boolean, boolean)` | Оба места `new ItemStack(Items.CHAIN, ...)` и `new ItemStack(Blocks.CHAIN.asItem(), ...)` → `new ItemStack(getChainItemForConnection(target), ...)`. |
| `transform(BlockEntity, StructureTransform)` (контрапции) | Перенести записи map по новым относительным смещениям вместе с `connections`. |

### Хелперы на BE

```java
public Item getChainItemForConnection(BlockPos localTarget) {
    ResourceLocation rl = connectionChains.getOrDefault(localTarget,
                                                        Items.CHAIN.getKey());
    return BuiltInRegistries.ITEM.get(rl);
}

public ResourceLocation getChainTextureForConnection(BlockPos localTarget) {
    ResourceLocation rl = connectionChains.getOrDefault(localTarget,
                                                        Items.CHAIN.getKey());
    if (rl.getNamespace().equals("minecraft")) {
        return ResourceLocation.withDefaultNamespace("block/chain");
    }
    // TFC: tfc:metal/chain/<metal> → tfc:item/metal/chain/<metal>
    String last = rl.getPath().substring(rl.getPath().lastIndexOf('/') + 1);
    return ResourceLocation.fromNamespaceAndPath(rl.getNamespace(),
                                                 "item/metal/chain/" + last);
}
```

Маппинг item → текстура:

| Цепь | Текстура |
|---|---|
| `minecraft:chain` | `minecraft:block/chain` |
| `tfc:metal/chain/wrought_iron` | `tfc:item/metal/chain/wrought_iron` (атлас предмета!) |
| остальные 8 TFC-металлов | `tfc:item/metal/chain/<metal>` |
| Любая другая цепь из `c:chains` | fallback на vanilla |

> В TFC атлас предмета (`item/metal/chain/...`) отличается от атласа блока
> (`block/metal/chain/...`) — это разные `.png`. Используем именно item-атлас,
> как в tooltip и в руке.

### API

```java
// Новая сигнатура — id цепи передаётся в BE:
void addConnectionTo(BlockPos target, ResourceLocation chainItemId);

// Чтение для рендера / дропа:
Item getChainItemForConnection(BlockPos localTarget);
ResourceLocation getChainTextureForConnection(BlockPos localTarget);
```

Снаружи `addConnectionTo` зовётся из `ChainConveyorConnectionPacket.applySettings`
на `connect=true`: после успешного `addConnectionTo` на обеих сторонах пишем
`chain.getItem().builtInRegistryHolder().key().location()` в `connectionChains`
на обеих BE (с относительными смещениями — `localTargetForSource = targetPos - be.pos`,
`localSourceForTarget = be.pos - targetPos`). На `connect=false` refund через
`getChainsFromInventory` подменяется на lookup типа из BE и
`placeItemBackInInventory` правильного предмета — игрок получает обратно ровно
ту же цепь, которую потратил.

### Frogport-интеграция

`PackagePortTarget` в Create фильтрует по типу `BlockEntity` — поэтому
`create:chain_conveyor` и наш — две независимые сети. Чтобы фрогпорт мог
стрелять пакетами **в обе** сети, регистрируем собственный target:

- `chain/ChainConveyorFrogportTarget.java` — подкласс
  `com.simibubi.create.content.logistics.packagePort.PackagePortTarget`.
  Логика тела скопирована из `PackagePortTarget.ChainConveyorFrogportTarget`
  (`code_references/Create/.../packagePort/PackagePortTarget.java:69-203`):
  CODEC, STREAM_CODEC, поля `chainPos`/`connection`/`flipped`,
  методы `setup`/`getIcon`/`export`/`register`/`deregister`/
  `getExactTargetLocation`/`canSupport`/`getType` + вложенный `Type`.
  Замены: импорты `ChainConveyorBlockEntity`/`ChainConveyorPackage` → наши;
  `getIcon()` возвращает `new ItemStack(ChainConveyorRegistration.CHAIN_CONVEYOR.get())`.
- `chain/ChainConveyorPackagePortTargets.java` — аналог Create'
  `AllPackagePortTargetTypes`. Использует
  `DeferredRegister.create(CreateRegistries.PACKAGE_PORT_TARGET_TYPE,
  "tfc_aeronautics")` (публичный API Create, см.
  `code_references/Create/.../api/registry/CreateRegistries.java:36`),
  регистрирует entry `tfc_aeronautics:chain_conveyor` под
  `ChainConveyorFrogportTarget.Type::new`. Вызов
  `register(IEventBus)` из `ChainConveyorRegistration.register()`.

`ChainConveyorBlockEntity.tick()` уже обходит `connections` и стреляет в
`FrogportBlockEntity` (`ppbe.startAnimation(box.item, false)`) — это логика
скопирована verbatim, и наша BE импортирует
`com.simibubi.create.content.logistics.packagePort.frogport.FrogportBlockEntity`,
поэтому работает без правок.

### Скрытие оригинала

- **Recipe:** `create:crafting/kinetics/chain_conveyor` → `BANNED_RECIPES` в
  `src/main/java/ru/tfc_aeronautics/recipe/RecipeRemoval.java`.
- **Creative tab:** `src/client/java/ru/aeronautics/client/ChainConveyorCreativeTabFilter.java`
  подписан на `BuildCreativeModeTabContentsEvent` и удаляет
  `create:chain_conveyor` из `create:base`. ResourceKey —
  `ResourceKey.create(Registries.CREATIVE_MODE_TAB,
  ResourceLocation.fromNamespaceAndPath("create", "base"))`.

### Рецепт

Новый файл `src/main/resources/data/tfc_aeronautics/recipe/crafting/kinetics/chain_conveyor.json`
— shaped crafting по образцу Create, выход ×2:

```json
{ "type": "minecraft:crafting_shaped",
  "category": "misc",
  "key": { "A": { "item": "create:large_cogwheel" },
            "C": { "item": "create:andesite_casing" } },
  "pattern": [ " C ", "CAC", " C " ],
  "result": { "count": 2, "id": "tfc_aeronautics:chain_conveyor" } }
```

Под нашим неймспейсом (`tfc_aeronautics/recipe/...`), **не** под `create/...` —
recipe-id должен отличаться от забаненного `create:crafting/kinetics/chain_conveyor`.
Прецедент `data/create/recipe/crafting/kinetics/encased_chain_drive.json` (см.
раздел 19) переопределяет рецепт под исходным id; здесь не переопределение, а
**новый** рецепт.

В паре — advancement:
`src/main/resources/data/tfc_aeronautics/advancement/recipes/misc/crafting/kinetics/chain_conveyor.json`.

### Ограничения (явно)

- **Авто-миграция** `create:chain_conveyor` → `tfc_aeronautics:chain_conveyor`
  в существующих мирах **не делается**. Старые блоки остаются как есть, образуют
  отдельную сеть (разные `BlockEntityType`).
- **Две независимые сети:** `create:chain_conveyor` и наш — два отдельных
  контура. Frogport умеет стрелять в обе (две независимые target-записи), но
  пакеты не «протекают» между сетями.
- **Display Link / Smart Observer** адреса нашего конвейера — **не
  поддерживаются** (out of scope; требует копирования
  `PackageAddressDisplaySource` + `SmartObserverBlockEntity` или mixin).
- **Ponder-сцены** под наш блок — out of scope (стандартные сцены Create для
  `create:chain_conveyor` работают как есть; тип цепи — чисто визуальная
  деталь).
- **Звуки, специфичные для металла цепи** — out of scope (для всех цепей
  используется vanilla-звук `Blocks.CHAIN.defaultBlockState().getSoundType()`).
- **Display Link / Smart Observer** — out of scope.
- **Цепи модов вне TFC** — работают через тег `c:chains`, никакого
  спец-обработчика.
- **chainCost** — distance-based стоимость (`max(round(d / 2.5), 1)`) не
  меняется; тип металла в cost не учитывается.

### Файловое дерево

#### Java (21 файл)

**Общие (16 классов из Create + 3 инфраструктурных + 2 frogport = 21):**

| Путь | Назначение |
|---|---|
| `src/main/java/ru/tfc_aeronautics/chain/Registration.java` | `DeferredRegister`-ы `BLOCKS`/`ITEMS`/`BLOCK_ENTITY_TYPES`. `CHAINS_CONVEYOR`, `CHAIN_CONVEYOR_ITEM`, `CHAIN_CONVEYOR_BE`. `register(IEventBus)` дополнительно вызывает `ChainConveyorPackagePortTargets.register(bus)`. |
| `src/main/java/ru/tfc_aeronautics/chain/Packets.java` | Регистрация 5 payload-ов через `CatnipServices.NETWORK` (catnip-platform — публичный API из Create-инфраструктуры). |
| `src/main/java/ru/tfc_aeronautics/chain/Block.java` | Копия `ChainConveyorBlock`; `Items.CHAIN` → тег `c:chains`; refund в `onSneakWrenched` через BE-lookup; ссылки на `AllBlocks.CHAIN_CONVEYOR`/`AllBlockEntityTypes.CHAIN_CONVEYOR` → наши. |
| `src/main/java/ru/tfc_aeronautics/chain/BlockEntity.java` | Per-connection `connectionChains`, write/read/writeSafe под ключом `ConnectionChains`, lazy-fallback на vanilla chain, хелперы `getChainItemForConnection`/`getChainTextureForConnection`. |
| `src/main/java/ru/tfc_aeronautics/chain/ConnectionHandler.java` | `instanceof ChainConveyorBlock`/`ChainConveyorBlockEntity` → наши; `isChain` → тег `c:chains`. |
| `src/main/java/ru/tfc_aeronautics/chain/ConnectionPacket.java` | Наш packet id; refund через per-connection type; пишет `chain.getItem().builtInRegistryHolder().key().location()` в обе BE на `connect=true`. |
| `src/main/java/ru/tfc_aeronautics/chain/InteractionHandler.java` | Только замена `instanceof` и перенос `loadedChains` статика. |
| `src/main/java/ru/tfc_aeronautics/chain/ChainPackageInteractionPacket.java` | Наш packet id; тип BE → наш. |
| `src/main/java/ru/tfc_aeronautics/chain/ServerboundRidingPacket.java` | Только packet id. |
| `src/main/java/ru/tfc_aeronautics/chain/ClientboundRidingPacket.java` | Только packet id. |
| `src/main/java/ru/tfc_aeronautics/chain/ServerChainConveyorHandler.java` | Замена ссылок на наши packet-классы. |
| `src/main/java/ru/tfc_aeronautics/chain/Shape.java` | Копия без правок. |
| `src/main/java/ru/tfc_aeronautics/chain/RoutingTable.java` | Копия без правок. |
| `src/main/java/ru/tfc_aeronautics/chain/Package.java` | Внутренняя ссылка на BE тип → наш. |
| `src/main/java/ru/tfc_aeronautics/chain/FrogportTarget.java` | Подкласс `PackagePortTarget`; см. §Frogport-интеграция. |
| `src/main/java/ru/tfc_aeronautics/chain/PackagePortTargets.java` | `DeferredRegister` в `CreateRegistries.PACKAGE_PORT_TARGET_TYPE` под id `tfc_aeronautics:chain_conveyor`. |

**Клиентские (5 файлов):**

| Путь | Назначение |
|---|---|
| `src/client/java/ru/aeronautics/client/chain/Renderer.java` | `RenderTypes.chain(CHAIN_LOCATION)` → `RenderTypes.chain(be.getChainTextureForConnection(localPos))`. `renderChain` принимает дополнительный параметр `ResourceLocation chainTex`. |
| `src/client/java/ru/aeronautics/client/chain/Visual.java` | Только `instanceof`. |
| `src/client/java/ru/aeronautics/client/chain/RidingHandler.java` | Только `instanceof`. |
| `src/client/java/ru/aeronautics/client/chain/PackageInteractionHandler.java` | Только `instanceof`. |
| `src/client/java/ru/aeronautics/client/chain/ClientSetup.java` | `RegisterRenderersEvent` для BER. |

**Creative-tab фильтр (1 файл):**

| Путь | Назначение |
|---|---|
| `src/client/java/ru/aeronautics/client/ChainConveyorCreativeTabFilter.java` | Подписчик `BuildCreativeModeTabContentsEvent` для скрытия `create:chain_conveyor` из `create:base`. |

#### Ассеты (9 файлов)

| Путь | Назначение |
|---|---|
| `src/main/resources/data/tfc_aeronautics/recipe/crafting/kinetics/chain_conveyor.json` | Новый recipe (см. §Рецепт). |
| `src/main/resources/data/tfc_aeronautics/advancement/recipes/misc/crafting/kinetics/chain_conveyor.json` | Recipe-unlock advancement. |
| `src/main/resources/assets/tfc_aeronautics/blockstates/chain_conveyor.json` | `{ "variants": { "": { "model": "tfc_aeronautics:block/chain_conveyor/block" } } }`. |
| `src/main/resources/assets/tfc_aeronautics/models/item/chain_conveyor.json` | `{ "parent": "tfc_aeronautics:block/chain_conveyor/item" }`. |
| `src/main/resources/assets/tfc_aeronautics/models/block/chain_conveyor/block.json` | `{ "parent": "create:block/chain_conveyor/block" }`. |
| `src/main/resources/assets/tfc_aeronautics/models/block/chain_conveyor/item.json` | `{ "parent": "create:block/chain_conveyor/item" }`. |
| `src/main/resources/assets/tfc_aeronautics/models/block/chain_conveyor/guard.json` | `{ "parent": "create:block/chain_conveyor/guard" }`. |
| `src/main/resources/assets/tfc_aeronautics/models/block/chain_conveyor/shaft.json` | `{ "parent": "create:block/chain_conveyor/shaft" }`. |
| `src/main/resources/assets/tfc_aeronautics/models/block/chain_conveyor/wheel.json` | `{ "parent": "create:block/chain_conveyor/wheel" }`. |
| `src/main/resources/data/tfc_aeronautics/loot_table/blocks/chain_conveyor.json` | Self-drop loot table. |
| `src/main/resources/assets/tfc_aeronautics/lang/en_us.json` | `"block.tfc_aeronautics.chain_conveyor": "Chain Conveyor"` + ключи ошибок подключения. |
| `src/main/resources/assets/tfc_aeronautics/lang/ru_ru.json` | Те же ключи по-русски. |

> Модель `chain.json` в Create отсутствует — поэтому в нашем дереве её нет.
> Текстуры не копируем — подтягиваются через `parent`-ссылку на
> `create:block/chain_conveyor/...`.

### Существующие файлы — что меняется

| Файл | Изменение |
|---|---|
| `src/main/java/ru/tfc_aeronautics/TFCAeronautics.java` | Добавить `ChainConveyorRegistration.register(modEventBus);` рядом с другими `.register(...)`. |
| `src/main/java/ru/tfc_aeronautics/CreativeTabs.java` | `output.accept(ChainConveyorRegistration.CHAIN_CONVEYOR_ITEM.get());` в `displayItems`. |
| `src/main/java/ru/tfc_aeronautics/recipe/RecipeRemoval.java` | Добавить `ResourceLocation.fromNamespaceAndPath("create", "crafting/kinetics/chain_conveyor")` в `BANNED_RECIPES`. |

### Совместимость и edge-cases

- **TFC не загружен** — `c:chains` содержит только `minecraft:chain` (TFC — единственный источник тега). Поведение совпадает с vanilla.
- **Create не загружен** — мод бездействует, никакие регистрации не активируются.
- **Цепь удалена из реестра другим модом** — `getChainItemForConnection` падает на `Items.CHAIN.getKey()` через fallback; текстура — vanilla; NPE нет.
- **Legacy-чанк без `ConnectionChains` NBT** — `connectionChains` пустая; lazy-fallback на vanilla chain в каждом хелпере.
- **TFC цепь без `Blocks.CHAIN`-эквивалента** — `Blocks.CHAIN.defaultBlockState().getSoundType()` всё равно используется для звука/частиц (частицы декоративные).
- **Контрапция (SContraption)** — `transform(...)` обязан перенести `connectionChains` вместе с `connections`. Без этого тип цепи теряется при перемещении конструкции.
- **Old-world с `create:chain_conveyor`** — остаётся как есть, не соединяется с нашим (разные `BlockEntityType`). Сети независимы.

### Верификация (статическая)

Рантайм-проверка запрещена `CLAUDE.md`; только статически:

```bash
# Должно быть пусто (все Items.CHAIN и Blocks.CHAIN заменены на per-connection lookup):
grep -rn "Items\.CHAIN\|Blocks\.CHAIN" src/main/java/ru/tfc_aeronautics/chain/ src/client/java/ru/aeronautics/client/chain/

# Должно быть пусто (не импортим Create'овские chain-conveyor классы):
grep -rn "import com\.simibubi\.create\.content\.kinetics\.chainConveyor" src/main/java/ru/tfc_aeronautics/chain/ src/client/java/ru/aeronautics/client/chain/

# Должно быть пусто (статик CHAIN_LOCATION больше не используется):
grep -rn "CHAIN_LOCATION" src/main/java/ru/tfc_aeronautics/chain/ src/client/java/ru/aeronautics/client/chain/

# Должно быть пусто (не импортим чужой ChainConveyorBlockEntity):
grep -rn "com\.simibubi\.create\.content\.kinetics\.chainConveyor\.ChainConveyorBlockEntity" src/main/java/ru/tfc_aeronautics/chain/ src/client/java/ru/aeronautics/client/chain/

./gradlew compileJava        # main sources
./gradlew compileClientJava  # клиент-рендер
./gradlew build              # полная сборка + datagen + jar
```

### Smoke-проверка в игре

Без рантайма — передать пользователю для прогона в Prism-лаунчере:

- [ ] Подключить два `chain_conveyor` (наших) ванильной цепью — связь работает.
- [ ] Подключить `tfc:metal/chain/wrought_iron` — работает.
- [ ] Подключить `tfc:metal/chain/steel` — работает (любой из 9 TFC-металлов).
- [ ] Sneak+wrench disconnect — возврат той же цепи, которой подключал.
- [ ] Уничтожить `chain_conveyor` — drop той же цепи по каждому подключению.
- [ ] Multi-segment BE: одно подключение бронзой, другое сталью — разные текстуры на сегментах, drop правильного типа.
- [ ] Frogport в нашу сеть — принимает и стреляет пакеты в обе стороны.
- [ ] Frogport из `create:chain_conveyor` в наш — НЕ работает (разные сети); наоборот — тоже не работает.
- [ ] В creative-табе `create:base` нет иконки `create:chain_conveyor`.
- [ ] Recipe `create:crafting/kinetics/chain_conveyor` отсутствует в recipe manager.
- [ ] Перезайти в мир / перезагрузить чанк — типы цепей сохраняются, рендер совпадает.
- [ ] Save → load — типы цепей сохраняются через серверный restart.



## 22. Деревянные кронштейны по породе (TFC Wooden Brackets)

Create регистрирует единственный `create:wooden_bracket` — vanilla-style, один предмет и один блок. В мире TFC это означало бы, что любой кронштейн выглядит одинаково, независимо от того, из какого дерева стол или обшивка дома. Подсистема заменяет это на 20 per-wood вариантов, привязанных к TFC-овскому списку пород: `tfc_aeronautics:wood/bracket/<wood>` для каждого `<wood>` из 20.

Поведение ПКМ по shaft/cog/pipe полностью наследуется от Create-овских `BracketBlock` / `BracketBlockItem` — никакой своей логики не пишем, нужен только тон.

### Регистрация блоков и предметов

Точка входа: `ru.tfc_aeronautics.bracket.WoodenBracketRegistration`. На статической инициализации по списку WOODS цикл делает:

- `BLOCKS.register("wood/bracket/" + wood, () -> new WoodenBracket(...))` — подкласс `BracketBlock` без переопределений (всё уже объявлено в родителе: `AXIS_ALONG_FIRST_COORDINATE`, `TYPE`).
- `ITEMS.register("wood/bracket/" + wood, () -> new WoodenBracketItem(block, new Item.Properties()))` — подкласс `BracketBlockItem`, тоже без логики, нужен только для типа.

Публичные `BRACKETS` / `BRACKET_ITEMS` (`Map<String, DeferredHolder<...>>`) — для креатив-таба и будущих рецептов.

Свойства: `BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(0.5F, 0.5F).noOcclusion().sound(SoundType.WOOD)` — дерево-материал, без occlusion (полупрозрачный для рендера).

`WoodenBracketRegistration.register(modEventBus)` подключается в `TFCAeronautics#TFCAeronautics` после `ChainConveyorRegistration`. `CreativeTabs.MAIN.displayItems` добавляет все 20 предметов через `BRACKETS.keySet().forEach(wood -> output.accept(BRACKET_ITEMS.get(wood).get()))`.

### Геометрия и текстурирование

- Геометрия — `create:block/bracket/{cog|pipe|shaft}/{ground|wall}` (Blockbench в коде Create), 6 базовых моделей родителей, которые `WoodenBracketBlockStateProvider` ребиндит по текстурам. На каждый wood получается 6 per-wood моделей (×20 = 120), каждая — `withExistingParent("wood/bracket/<type>/<ground|wall>_<wood>", "create:block/bracket/<type>/<ground|wall>").texture("bracket", tfc_aeronautics:block/wood/bracket/bracket_<wood>).texture("plate", tfc_aeronautics:block/wood/bracket/bracket_plate_<wood>)`.
- Blockstate: 36 вариантов на wood (= 2 `axis_along_first` × 6 `facing` × 3 `type`: cog/pipe/shaft). Rotation-таблица взята один-в-один из Create-овского `wooden_bracket.json` (per-type поворот не меняется) — реализована в `WoodenBracketBlockStateProvider.rotation(facing, alongFirst)`.
- Item-модель: `withExistingParent("wood/bracket/<wood>", "create:block/bracket/item").texture("bracket", ...).texture("plate", ...)` — родительская Blockbench-геометрия та же, что у Create.

### Текстуры

40 PNG (20 × 2: `bracket_<wood>.png` + `bracket_plate_<wood>.png`) генерируются скриптом `generate/generate_wooden_bracket_textures.py` на основе двух Create-овских эталонов (`bracket_wooden.png`, `bracket_plate_wooden.png`). Алгоритм:

1. Берётся медиана RGB центральной 50% TFC-овской планки (`assets/tfc/textures/block/wood/planks/<wood>.png`) — это целевой wood-тон.
2. Каждый пиксель Create-эталона обесцвечивается до ЧБ по luminance-формуле с premultiply-alpha: `gray = round((0.299·R + 0.587·G + 0.114·B) · α/255)`. Затем `gray` рескейлится пропорционально так, чтобы самый яркий непрозрачный пиксель стал ровно `#FFFFFF` (`scale = 255 / max_gray`). Тёмное зерно остаётся тёмным, но динамический диапазон растягивается до полного.
3. Финальный цвет: `R = round(gray' / 255 · wood_r)` (то же для G, B), α — как у Create. То есть самый яркий пиксель читается как **полный** wood-тон породы, а не его тёмная доля.
4. Пишется под `src/generated/resources/assets/tfc_aeronautics/textures/block/wood/bracket/` — datagen видит их как обычные ассеты мода.

Скрипт идемпотентен: перезапуск переписывает 40 PNG одними и теми же значениями.

### Рецепты крафта

20 per-wood рецептов в `data/tfc_aeronautics/recipe/crafting/wood/bracket/<wood>.json`:

```json
{
  "type": "minecraft:crafting_shaped",
  "category": "misc",
  "show_notification": false,
  "key": { "P": { "item": "tfc:wood/lumber/<wood>" } },
  "pattern": [ "PPP", "P P" ],
  "result": { "count": 1, "id": "tfc_aeronautics:wood/bracket/<wood>" }
}
```

Шаблон шлема: 5 lumber в форме перевёрнутой U. Генерируются скриптом `generate/generate_wooden_bracket_recipes.py`.

Per-wood item-id выбран потому, что TFC не даёт per-wood tag для lumber — общий `tfc:lumber` сломал бы per-wood идентичность результата (через крафт из ольхи получался бы «дубовый» кронштейн).

### Бан vanilla рецепта

`create:crafting/kinetics/wooden_bracket` добавляется 7-м аргументом в `RecipeRemoval.BANNED_RECIPES` (`ImmutableSet.of(...)`). Миксин `RecipeManagerMixin` стрипает его из `byName` / `byType` после каждого reload, поэтому в JEI он не виден, а в верстаке — крафт-чек даёт «no recipe». Замена через per-wood crafting-рецепты выше.

### Что НЕ делается

- Нет осмысленного аналога для `tfc:metal/chain/<металл>` — кронштейны декоративно-функциональные, не металлические; эту нишу закрывает Create-овский `metal_bracket`, который тоже запрещён через `RecipeRemoval.BANNED_RECIPES` и не покрывается per-wood версиями.
- Текстуры — статические, не генерируются в момент сборки как часть `runData`. Скрипт `generate/generate_wooden_bracket_textures.py` нужно прогнать вручную до `runData` (или до игры), иначе datagen упадёт на missing textures.
- Lang-строки для предметов и блоков не добавлены — TODO, появится в подсистеме Localization.

### Верификация (статическая)

```bash
./gradlew compileJava                                          # main sources
python3 generate/generate_wooden_bracket_textures.py           # 40 PNG под src/generated
python3 generate/verify_wooden_bracket_textures.py             # spot-check: 40 OK rows (brightest pixel = wood median)
./gradlew runData                                              # 20 blockstate + 120 model + 20 item под src/generated
# Альтернатива runData: Python-эмиттер даёт тот же набор 160 JSON, но без JVM-стартапа.
python3 generate/generate_wooden_bracket_assets.py             # 20 blockstate + 120 model + 20 item под src/generated
python3 generate/generate_wooden_bracket_recipes.py            # 20 recipe JSON под src/main/resources

# Должно быть 0 (никаких упоминаний wooden_bracket без per-wood шага):
grep -rn "WoodType\|woodType" src/main/java/ru/tfc_aeronautics/bracket/

# После runData в src/generated должны появиться (per-wood × штук):
ls src/generated/resources/assets/tfc_aeronautics/blockstates/wood/bracket/   # 20 .json
ls src/generated/resources/assets/tfc_aeronautics/models/block/wood/bracket/  # 120 .json
ls src/generated/resources/assets/tfc_aeronautics/models/item/wood/bracket/   # 20 .json
```

### Smoke-проверка в игре

Без рантайма — передать пользователю для прогона в Prism-лаунчере:

- [ ] `/give @s tfc_aeronautics:wood/bracket/oak` появляется в инвентаре и в creative-табе мода.
- [ ] ПКМ по `create:shaft` разными кронштейнами — ставятся, цвет соответствует породе.
- [ ] ПКМ по `create:large_cogwheel` и `create:fluid_pipe` — тоже работает, переключается в нужный `type` (cog / pipe / shaft) автоматически.
- [ ] Крафт: 5 oak-lumber в шлем-форме `["PPP", "P P"]` → 1 `tfc_aeronautics:wood/bracket/oak`. Тот же рецепт для каждой породы, ингредиент — соответствующий lumber.
- [ ] Крафт: 5 `tfc:wood/planks/oak` в той же форме → рецепт НЕ срабатывает (lumber ≠ planks).
- [ ] JEI: 20 per-wood рецептов видны. Create-овский `create:wooden_bracket` рецепт не виден.
- [ ] В creative-табе — все 20 предметов рядом, в алфавитном порядке.

## 23. Depot: крафт молотком по андезитовому корпусу (Hammer-craft Depot)

**Mechanic:** кликнуть любым молотком (`c:tools/hammer`) по верхней грани блока `create:andesite_casing` (андезитовый корпус, при условии, что блок над ним — воздух), чтобы превратить его в `create:depot`.

**Аналогия:** копия TFC-механики создания каменной наковальни — `code_references/TerraFirmaCraft/.../blocks/rock/RockConvertableToAnvilBlock.java` (per-block override `useItemOn`). У нас `андезитовый корпус` — не наш блок, поэтому та же логика перенесена в event-listener.

**Реализация:** `src/main/java/ru/tfc_aeronautics/depot/DepotCraftHandler.java`.
- common bus `@EventBusSubscriber(modid = TFCAeronautics.MOD_ID)`
- слушает `PlayerInteractEvent.RightClickBlock`
- проверяет `event.getHitVec().getDirection() == Direction.UP`, `level.getBlockState(pos.above()).isAir()`, `state.getBlock() == AllBlocks.ANDESITE_CASING.get()`, `held.is(HAMMERS)` (TagKey `c:tools/hammer`)
- на сервере: `level.setBlockAndUpdate(pos, AllBlocks.DEPOT.get().defaultBlockState())`
- на обеих сторонах: `event.setCanceled(true)` + `setCancellationResult(InteractionResult.CONSUME)` — стандартное использование блока не срабатывает (андезитовый корпус не открывает GUI/не ставится).

**Запрет оригинала:** `create:crafting/kinetics/depot` (recipe-id из `data/create/recipe/crafting/kinetics/depot.json`) добавлен в `BANNED_RECIPES` в `src/main/java/ru/tfc_aeronautics/recipe/RecipeRemoval.java`.

---

## 25. Сверло через TFC-сварку (Drill Head)

Механический бур Create — кинематически `drill_head + andesite_casing + shaft`.
В ванильном рецепте `[" A ","AIA"," C "]` используются `#c:ingots/iron` и
`create:andesite_alloy`, и в TFC-сборке оба недоступны (тег железа пуст по
TFC-конвенции «металл через per-metal subtag», а андезитовый сплав —
Create-only материал, циклически требующий `mechanical_mixer`, который
сам собирается из андезитового сплава). Заменяем на двухступенчатую
металлургическую цепочку:

1. **Шаг 1** — сварить головку сверла на TFC-наковальне (любой из двух
   рецептов ниже).
2. **Шаг 2** — заверстать 3-символьный pattern `["D","C","S"]` на верстаке:
   drill_head (верх) + andesite_casing (центр) + shaft (низ) → `create:mechanical_drill`.

Подробный чек-лист задачи и заметки про 3D-модель — в
[`plans/drill-head.md`](plans/drill-head.md).

### Регистрация предмета

Пакет `src/main/java/ru/tfc_aeronautics/drill_head/`. По образцу
`SawBladeRegistration` — один `DeferredHolder<Item, Item>` `DRILL_HEAD`
(`tfc_aeronautics:drill_head`) с vanilla `Item.Properties()`. Подключён
в `TFCAeronautics` через `DrillHeadRegistration.register(modEventBus)`
рядом с saw/wrench, добавлен в `CreativeTabs.MAIN.displayItems` рядом с
ними же. Локализация — `item.tfc_aeronautics.drill_head` =
«Drill Head» / «Сверло».

### Модель

Placeholder 16×16 `item/generated` поверх существующей текстуры
`assets/tfc_aeronautics/textures/item/drill_head.png` (494 байта, leftover
с прошлой попытки; пользователь предоставит настоящую 3D-модель позже).
Прецедентов item-only 3D в моде нет (все «3D» — Block+BER); варианты
для будущего моделирования (Block+BE / ISTER / multi-layer handheld) — в
`plans/drill-head.md`.

### Welding-рецепты

Два рецепта в `data/tfc/recipe/welding/`, **первая запись в этой директории
всего проекта** (ранее директория была пустой — в моде не было модовых
предметов, производимых через TFC-сварку):

```json
// drill_head_cast_iron.json — tier 3, «дешёвая» ветка
{
  "type": "tfc:welding",
  "first_input":  { "item": "tfc:metal/double_ingot/cast_iron" },
  "second_input": { "item": "tfc:metal/sheet/wrought_iron" },
  "result":       { "count": 1, "id": "tfc_aeronautics:drill_head" },
  "tier": 3
}
```

```json
// drill_head_steel.json — tier 4, «продвинутая» ветка
{
  "type": "tfc:welding",
  "first_input":  { "tag":  "c:ingots/steel" },
  "second_input": { "item": "tfc_aeronautics:metal/tight_sheet/steel" },
  "result":       { "count": 1, "id": "tfc_aeronautics:drill_head" },
  "tier": 4
}
```

`tfc:metal/double_ingot/cast_iron` сам является результатом TFC-сварки
(`data/tfc/recipe/welding/metal/double_ingot/cast_iron.json`, tier −1) —
то есть полный путь получения drill_head в cast-ветке:

> cast_iron ingot × 2 → [tier −1] → cast_iron double ingot →
> + wrought_iron sheet → [tier 3] → drill_head.

Аналогично стальная ветка замыкается на `tight_sheet/steel`, который
производится через TFC-наковальню из `c:double_ingots/steel` (tier 4,
см. `data/tfc_aeronautics/recipe/anvil/tight_sheet_steel.json`) или
через Create-пресс (`data/tfc_aeronautics/recipe/pressing/tight_sheet_steel.json`).
Оба welding-рецепта доступны параллельно — игрок выбирает, исходя из
текущей стадии прогресса.

`bonus: copy_worst` здесь **намеренно не задан** — у готового drill_head
нет ни heat-трека, ни «материала-изготовления», поэтому наследовать
худшее из двух металлов TFC некуда. Если потом потребуется, чтобы
готовая головка запоминала металл (для будущих механик — например,
разная износостойкость cast vs steel), это добавляется через
`bonus: copy_worst` + `data/tfc_aeronautics/tfc/item_heat/drill_head.json`
по прецеденту `tfc:metal/shears/wrought_iron` welding-рецепта (см.
`code_references/TerraFirmaCraft/src/generated/resources/data/tfc/recipe/welding/metal/shears/wrought_iron.json`).

### Shadow crafting-рецепта

Файл `data/create/recipe/crafting/kinetics/mechanical_drill.json` лежит
под тем же путём, что ванильный Create-рецепт
(`code_references/Create/src/generated/resources/data/create/recipe/crafting/kinetics/mechanical_drill.json`),
поэтому datapack-merge автоматически заменяет его без правки
`BANNED_RECIPES` (конвенция: `feedback_recipe_override_convention.md`,
ветка 1 скилла `recipe-override`):

```json
{
  "type": "minecraft:crafting_shaped",
  "category": "misc",
  "show_notification": false,
  "key": {
    "D": { "item": "tfc_aeronautics:drill_head" },
    "C": { "item": "create:andesite_casing" },
    "S": { "item": "create:shaft" }
  },
  "pattern": [ "D", "C", "S" ],
  "result": { "count": 1, "id": "create:mechanical_drill" }
}
```

Recipe-id остаётся `create:crafting/kinetics/mechanical_drill`, advancement
Create (если он ссылается на этот id) засчитывается без правок.
`show_notification: false` — структурный reshape (3×3 «крест» оригинала
→ 3×1 «столбик»), конвенция для всех override-рецептов мода
(`feedback_show_notification_false.md`).

### Что НЕ сделано и почему

* **`tfc/item_heat/drill_head.json`** отсутствует — намеренно: головка
  сваривается из разных металлов и единого «материала» у неё нет. Если
  позже появится механика износа/плавки — добавляется отдельный item_heat
  или per-материал через bonus (см. выше).
* **Реальная 3D-модель** — placeholder `item/generated`; пользователь
  выберет вариант рендера, когда придёт арт (см. `plans/drill-head.md`
  раздел «Моделирование 3D»).
* **В JEI — два рецепта `create:mechanical_drill`** в двух разных
  категориях (сварочный станок не имеет своего станка-рецепта, его
  категория — `tfc:recipe/welding`). Это нормально: weld-рецепты и
  crafting-table не конфликтуют по станку.

### Верификация (статическая)

```bash
python3 -c "import json; [json.load(open(p)) for p in [
    'src/main/resources/data/create/recipe/crafting/kinetics/mechanical_drill.json',
    'src/main/resources/data/tfc/recipe/welding/drill_head_cast_iron.json',
    'src/main/resources/data/tfc/recipe/welding/drill_head_steel.json',
    'src/main/resources/assets/tfc_aeronautics/models/item/drill_head.json'
]]"
# all 4 JSON files valid

./gradlew compileJava
# BUILD SUCCESSFUL (recipes — JSON-only, Java не менялся)
```

### Smoke-проверка в игре

Без рантайма — пользователь прогоняет в Prism-инстансе:

- [ ] `/give @s tfc_aeronautics:drill_head` → предмет появляется в
  инвентаре, имя «Drill Head» / «Сверло», отображается плоская
  placeholder-текстура.
- [ ] `data/tfc/recipe/welding/` содержит два файла `drill_head_*.json` —
  новых welding-рецептов в датапаке не было раньше.
- [ ] `JEI` → категория `TFC Welding` → две записи `drill_head`: tier 3
  (cast_iron + wrought_iron) и tier 4 (steel + tight_sheet_steel).
- [ ] Наковальня TFC **tier ≥ 3**, двойной слиток cast_iron + лист
  wrought_iron → 1 `drill_head`. Хит-трек head'а в инвентаре пустой
  (намеренно: bonus не задан).
- [ ] Наковальня TFC **tier ≥ 4**, steel ingot + `tfc_aeronautics:metal/tight_sheet/steel`
  → 1 `drill_head`.
- [ ] Верстак: drill_head (верх) + andesite_casing (центр) + shaft
  (низ) → 1 `create:mechanical_drill`. В JEI только один рецепт
  получения бура (ванильный `[" A ","AIA"," C "]` заменён).
- [ ] В creative-табе `TFC Aeronautics` присутствует `Drill Head` рядом
  с `Saw Blade` и `Wrench Head`.

---

## 26. Бесплатная конвертация `tfc:rope` ↔ `simulated:rope_coupling`

В Simulated есть модовый предмет `simulated:rope_coupling` —
«узел на верёвке», используется как компонент механического крафта
(`simulated:plunger_launcher` через наш override в
`src/main/resources/data/simulated/recipe/mechanical_crafting/plunger_launcher.json`).
Апстрим-рецепт (`data/simulated/recipe/rope_coupling.json`,
`minecraft:crafting_shaped` `[" S ","NSN"," S "]` с `c:nuggets/iron`
+ `c:strings`) в TFC-сборке фактически мёртв: `c:nuggets/iron` пуст
по TFC-конвенции, `c:strings` содержит только `tfc:wool_yarn`.
Железо + шерстяная нить для узла на верёвке — неестественный путь.

### Что сделано

| Изменение | Где |
|---|---|
| Оригинальный `simulated:rope_coupling` рецепт забанен | `BANNED_RECIPES` в `src/main/java/ru/tfc_aeronautics/recipe/RecipeRemoval.java` |
| Новая shapeless-конвертация `tfc:rope` → `simulated:rope_coupling` | `src/main/resources/data/tfc_aeronautics/recipe/crafting/rope_to_rope_coupling.json` |
| Новая shapeless-конвертация `simulated:rope_coupling` → `tfc:rope` | `src/main/resources/data/tfc_aeronautics/recipe/crafting/rope_coupling_to_rope.json` |

### Мотивация

`simulated:rope_coupling` — это «узел на верёвке», и в TFC-мире
естественно завязывать узел на самой верёвке. `tfc:rope` производится
из джута через `data/tfc/recipe/crafting/rope.json` (2× `tfc:jute_fiber`
→ 2× `tfc:rope`), это базовый TFC-ресурс. Бесплатная конвертация
позволяет игроку:

- не тратить железные самородки (в TFC железо через per-metal subtag,
  `c:nuggets/iron` пуст);
- не спорить с тематикой (rope_yarn vs wool_yarn — обе «нити», но rope
  семантически ближе к coupling);
- использовать `rope_coupling` как переходный компонент: получил из
  верёвки → поставил в механизм → размонтировал обратно в верёвку
  через обратный рецепт.

Обратная конвертация (`coupling → rope`) нужна не часто, но не должна
терять материал при разборке. Это симметрично шейплесс-паре из
recipe-make.

### Как это устроено

**БАН** оригинала. Один из вариантов recipe-override (ветка 2 — смена
или удаление recipe через `BANNED_RECIPES`):

```java
// src/main/java/ru/tfc_aeronautics/recipe/RecipeRemoval.java
ResourceLocation.fromNamespaceAndPath("simulated", "rope_coupling"),
```

Recipe-id формируется из пути JSON-файла под `recipe/` —
`simulated:rope_coupling` (без поддиректорий). Это **recipe-id**, не
item-id: `simulated:rope_coupling` совпадает с обоими, но
`BANNED_RECIPES` тихо пропускает неверный формат, поэтому
важно свериться с Javadoc над полем.

**Новые shapeless-рецепты.** В namespace `tfc_aeronautics` (конвенция
`recipe-make`):

```json
// rope_to_rope_coupling.json
{
  "type": "minecraft:crafting_shapeless",
  "category": "misc",
  "ingredients": [
    { "item": "tfc:rope" }
  ],
  "result": {
    "count": 1,
    "id": "simulated:rope_coupling"
  }
}
```

Зеркальный файл `rope_coupling_to_rope.json` меняет местами
`ingredients` и `result`. Оба используют дефолтный
`show_notification: true` — это новые content-рецепты (не override'ы),
игрок должен увидеть подсказку при первом крафте.

### Что не делалось

- **`simulated:rope_connector`** и **`simulated:rope_winch`** (другие
  rope-предметы Simulated) — оставлены как есть. Они не запрашивались
  для изменения и не конфликтуют с текущей задачей. Если потребуется —
  это будут отдельные override'ы.
- **advancement Simulated** `data/simulated/advancement/recipes/misc/rope_coupling.json`
  остаётся привязан к старому recipe-id `simulated:rope_coupling`,
  который теперь отсутствует. Это стандартный trade-off recipe-override
  ветки 2: ачивка за получение предмета конкретным путём не засчитывается,
  но предмет всё равно доступен через новый путь. Тот же компромисс уже
  принят в `data/tfc_aeronautics/recipe/anvil/copper_valve_handle.json`
  и других override'ах этой ветки.
- **`src/generated/resources/`** не редактируется руками — это вывод
  Python-скриптов под `generate/`, перегенерируется перед
  `./gradlew build`.

### Связанные override'ы (для полноты картины)

- `src/main/resources/data/simulated/recipe/mechanical_crafting/plunger_launcher.json`
  — потребляет `simulated:rope_coupling` как `R` в ключе. После нашего
  БАНа + новых shapeless цепочка получения `plunger_launcher` в
  TFC-сборке: rope (джут) → rope_coupling (shapeless, бесплатно) →
  plunger_launcher (mechanical_crafting с 9 ингредиентами). Раньше на
  первом шаге требовалось железо+нить, теперь — только rope.

### Верификация (статическая)

```bash
python3 -c "import json; [json.load(open(p)) for p in [
    'src/main/resources/data/tfc_aeronautics/recipe/crafting/rope_to_rope_coupling.json',
    'src/main/resources/data/tfc_aeronautics/recipe/crafting/rope_coupling_to_rope.json'
]]"
# оба JSON валидны

./gradlew compileJava
# BUILD SUCCESSFUL (Java-изменение только в RecipeRemoval.java + новый BANNED_RECIPES entry)
```

### Smoke-проверка в игре

Без рантайма — пользователь прогоняет в Prism-инстансе:

- [ ] `/reload` → JEI: `simulated:rope_coupling` показывает **только**
  один рецепт — наш shapeless с ингредиентом `tfc:rope`. Shaped-рецепта
  `[" S ","NSN"," S "]` с железом/wool быть не должно.
- [ ] Верстак: 1× `tfc:rope` → 1× `simulated:rope_coupling`.
- [ ] Верстак: 1× `simulated:rope_coupling` → 1× `tfc:rope`.
- [ ] `simulated:plunger_launcher` (mechanical crafting) всё ещё
  крафтится — рецепт потребляет `simulated:rope_coupling`, который
  доступен через rope-конвертацию.
- [ ] В логе `logs/latest.log` нет
  `Recipe ... `simulated:rope_coupling` was removed` / `missing recipe` —
  наш БАН проходит тихо через `RecipeManagerMixin`.

## 27. `create:electron_tube`: ручной и deploy-альтернативный крафт

### Мотивация

Ванильная `create:electron_tube` крафтится через
`minecraft:crafting_shaped` из `polished_rose_quartz` + `#c:plates/iron`
(см. `code_references/Create/.../crafting/materials/electron_tube.json`).
В мире TFC оба ингредиента неестественны: `polished_rose_quartz` привязан
к аметистовой руде (Create-only), железные пластины редки и обычно
уходят на наковальни. Электронная лампа нужна для всех Create-логистических
блоков (funnel/tunnel/observer/clockwork_bearing/deployer/...), поэтому в
TFC-прогрессии она должна быть доступна раньше и из подручных материалов.

### Два параллельных пути

#### Shaped — ручной крафт 3×3

Файл: `src/main/resources/data/create/recipe/crafting/materials/electron_tube.json`
(тот же путь, что у оригинала — recipe-id `create:crafting/materials/electron_tube`,
ветка 1 override'а, без `BANNED_RECIPES`).

Паттерн `[" B ", "NRN", " C "]`:

```
. B .
N R N
. C .
```

- `B` = `#tfc:glass_bottles` (тег TFC — все четыре стеклянных бутылки)
- `C` = `tfc_aeronautics:metal/tight_sheet/copper` (прокатная медная пластина
  через `stamping_press`)
- `N` = `tfc_aeronautics:powder/nickel` (порошок никеля)
- `R` = `minecraft:redstone`

`show_notification: false` по конвенции override-рецептов.

#### Sequenced assembly — deploy-цепочка

Файл: `src/main/resources/data/tfc_aeronautics/recipe/sequenced_assembly/electron_tube.json`
(новый recipe в нашем namespace — `tfc_aeronautics:sequenced_assembly/electron_tube`,
Create не имеет sequenced_assembly для `electron_tube`).

Стартовый материал — `tfc_aeronautics:metal/tight_sheet/copper` (прокатная
медная пластина через `stamping_press`, тот же ингредиент, что в shaped).
Один цикл из трёх deploy-шагов:

1. deployer → `minecraft:redstone`
2. deployer → `tfc_aeronautics:powder/nickel`
3. deployer → любой `#tfc:glass_bottles`

Порядок шагов фиксирован; deployer'ы должны быть выстроены последовательно
вдоль конвейера, подающего пластины. `loops` не указан — один проход =
1 лампа. `show_notification: false`.

### Регистрация `tfc_aeronautics:incomplete_electron_tube`

В Create есть `SequencedAssemblyItem` для transitional-предмета — он хранит
progress-bar (см. `code_references/Create/.../processing/sequenced/SequencedAssemblyItem.java`).
У Create штатные `incomplete_precision_mechanism` / `incomplete_track` уже
зарегистрированы, но `incomplete_electron_tube` — нет. Регистрируем свой:

- `src/main/java/ru/tfc_aeronautics/sequenced/SequencedRegistration.java` —
  `DeferredRegister.Items` + одно поле `INCOMPLETE_ELECTRON_TUBE` типа
  `com.simibubi.create.content.processing.sequenced.SequencedAssemblyItem`.
  Подключается в `TFCAeronautics.java` рядом с другими `*Registration.register(...)`.
- `src/main/resources/assets/tfc_aeronautics/models/item/incomplete_electron_tube.json` —
  `item/generated`, layer0 → своя текстура.
- `src/main/resources/assets/tfc_aeronautics/textures/item/incomplete_electron_tube.png` —
  **placeholder**: скопирована из `create:item/electron_tube.png` (210 байт).
  Визуально «незавершённая лампа = лампа» до того, как пользователь нарисует
  специфичную (например, с накладными слоями redstone/nickel/bottle).

### Что НЕ сделано

- BANNED_RECIPES не тронут — оба пути (shaped и sequenced_assembly)
  сосуществуют как альтернативы, никто не «запрещён».
- Placeholder-текстура не отличается от `create:electron_tube` — это
  сознательно, чтобы модель грузилась до того, как будет нарисована
  правильная. Чтобы отличать визуально, нужна собственная PNG
  (например, тонкий серый цилиндр без свечения).
- Не пытались использовать существующие `create:incomplete_*` вместо
  своего — общий `transitional_item` на несколько рецептов не поддержан
  Create-движком.

### Верификация (статическая)

```bash
# JSON валидны (parses без ошибок)
python3 -c "import json; json.load(open('src/main/resources/data/create/recipe/crafting/materials/electron_tube.json'))"
python3 -c "import json; json.load(open('src/main/resources/data/tfc_aeronautics/recipe/sequenced_assembly/electron_tube.json'))"
python3 -c "import json; json.load(open('src/main/resources/assets/tfc_aeronautics/models/item/incomplete_electron_tube.json'))"

# Java-регистрация компилируется
./gradlew compileJava
# BUILD SUCCESSFUL (SequencedRegistration + TFCAeronautics.java patch)

# Все id, на которые ссылается рецепт, зарегистрированы
grep -rn 'powder/nickel\|metal/tight_sheet/copper\|glass_bottles' src/main/java/ru/tfc_aeronautics/ src/main/resources/data/tfc/tags/item/glass_bottles.json 2>/dev/null
# Должно вернуть: enum NICKEL в powder/MetalPowder.java, enum COPPER в metal/TightSheet.java,
# тег tfc:glass_bottles в code_references/TerraFirmaCraft (либо в src/main/resources, если шейдили).
```

### Smoke-проверка в игре

- [ ] `/reload` без ошибок: в `logs/latest.log` нет
  `Could not find item tfc_aeronautics:incomplete_electron_tube` /
  `Unknown sequenced assembly transitional_item` / `Unbound values in
  recipe ... sequenced_assembly/electron_tube`.
- [ ] В JEI `create:electron_tube` показывает **два** рецепта:
  shaped 3×3 с `[" B ", "NRN", " C "]` и sequenced_assembly с тремя
  deploy-шагами.
- [ ] Верстак: `[" B ", "NRN", " C "]` → 1× `create:electron_tube`
  (любая TFC-бутылка подходит по тегу; в среднем столбце любой
  никелевый порошок — но он у нас один).
- [ ] Deploy-цепочка (deployer1 → redstone → deployer2 → nickel powder
  → deployer3 → glass bottle) при подаче
  `tfc_aeronautics:metal/tight_sheet/copper` выдаёт 1×
  `create:electron_tube`. У `incomplete_electron_tube` в
  руке виден оранжево-голубой progress-bar как у
  `create:incomplete_precision_mechanism`.
- [ ] JEI/creative tab: предмет `tfc_aeronautics:incomplete_electron_tube`
  существует, рендерится с placeholder-текстурой (та же, что у
  `create:electron_tube`).

---

## 28. Сварочный стол (Welding Depot)

Автоматизация TFC-сварки через `create:mechanical_press`. Игрок кладёт на стол
две детали и флюс; когда пресс над столом опускается в нижнюю точку, стол
ищет `tfc:welding`-рецепт по двум деталям и, если tier подходит и обе детали
достаточно горячие, выполняет его. Результат появляется в отдельном
«выходном» слоте, который могут забрать воронка, Create-шлюз или хоппер.

### Регистрация

- Пакет `src/main/java/ru/tfc_aeronautics/welding_depot/`.
- `DepotTier` — `enum` из 5 вариантов: `WROUGHT_IRON` (tier 3), `STEEL` (4),
  `BLACK_STEEL` (5), `BLUE_STEEL` (6), `RED_STEEL` (6). tier берётся из
  `Metal.tier()` (через `LevelTier.level()`); реальные значения совпадают с
  `TFCTiers`.
- `WeldingDepotBlock extends Block implements IBE<WeldingDepotBlockEntity>` —
  без `IWrenchable`, без facing/axis. BlockState пустой (как у `create:depot`).
- `WeldingDepotBlockEntity extends SmartBlockEntity` с 4-слот
  `ItemStackHandler` и `WeldingDepotItemHandler`-обёрткой.
- `WeldingDepotRegistration` — три `DeferredRegister` (`Blocks`, `Items`,
  `BlockEntityTypes`) + per-material цикл. Один общий `BlockEntityType` на
  все 5 вариантов блока.
- `WeldingDepotCapabilities` — регистрирует `IItemHandler` capability через
  `RegisterCapabilitiesEvent`.

### Слоты

Внутри `ItemStackHandler(4)`:

| Слот | Имя | Назначение | Лимит |
|------|-----|------------|-------|
| 0 | `SLOT_LEFT` | Первая входная деталь. Любой предмет. | 64 |
| 1 | `SLOT_RIGHT` | Вторая входная деталь. Любой предмет. | 64 |
| 2 | `SLOT_FLUX` | Флюс. Только `tfc:powder/flux` через `TFCTags.Items.WELDING_FLUX`. | 64 |
| 3 | `SLOT_OUTPUT` | Результат сварки. | 64 |

Жёсткое разделение insert/extract реализовано через `WeldingDepotItemHandler`:

* `insertItem(slot, ...)` для `slot == SLOT_OUTPUT` возвращает `stack`
  неизменённым (внешние системы не могут положить предмет в выход).
* `extractItem(slot, ...)` для `slot ∈ {LEFT, RIGHT, FLUX}` возвращает
  `EMPTY` — воронки, Create-шлюзы, хопперы физически не могут забрать
  входные детали или флюс.

То есть автоматизировать можно только путь «положил → пресс → результат в
OUTPUT → забрали». Входные детали и флюс игрок всегда забирает вручную
(через ПКМ пустой рукой — приоритет: OUTPUT → LEFT → RIGHT → FLUX).

### Ручное взаимодействие

- **ПКМ с предметом** (`useItemOn`): кладёт предмет в первый пустой слот из
  0..2 (проверяет `isItemValid`). SLOT_OUTPUT пропускается — игрок не может
  положить туда предмет рукой.
- **ПКМ пустой рукой** (`useWithoutItem`): извлекает **один** предмет из
  инвентаря по приоритету OUTPUT → LEFT → RIGHT → FLUX.
- **Предмет сверху** (`fallOn` override): если `ItemEntity` падает на верхнюю
  грань, его ItemStack вставляется в первый подходящий пустой слот 0..2.
  Это поведение «как у `create:depot`» — кинул предмет, он лежит.

### Детекция пресса

`WeldingDepotBlockEntity.tick()` (каждый серверный тик):

1. Найти `MechanicalPressBlockEntity` блок прямо над столом.
2. Получить `PressingBehaviour` через `press.getPressingBehaviour()`.
3. Edge-detection: `pb.running && pb.prevRunningTicks < CYCLE/2 &&
   pb.runningTicks >= CYCLE/2`, где `CYCLE = 240`. Это момент, когда
   пресс находится в нижней точке (тик 120 из 240).
4. Debounce по `level.getGameTime()`: если с момента последней сварки
   прошло меньше `CYCLE/2` тиков — пропускаем (на случай, если на одном
   тике сработало несколько edge-ов).
5. Вызвать `tryWeld()`.

### Алгоритм сварки (`tryWeld`)

1. Проверить, что LEFT, RIGHT, FLUX непустые, а OUTPUT — пуст (не
   перезаписывать невыбранный результат).
2. Собрать `WeldingInventory` (record, имплементит `WeldingRecipe.Inventory`).
3. `RecipeHelpers.getHolder(level, TFCRecipeTypes.WELDING, inv)` → если
   рецепт не найден, выйти.
4. `recipe.isCorrectTier(getTier())` — tier депо должен быть ≥ tier рецепта.
5. Null-safe heat check:
   `(leftHeat != null && !leftHeat.canWeld()) || (rightHeat != null &&
   !rightHeat.canWeld())`. Предметы без heat-компонента проходят
   автоматически.
6. `recipe.assemble(inv)` → результат. `resultHeat.setTemperatureIfWarmer(...)`
   для каждого входа (`IHeat.setTemperatureIfWarmer(@Nullable IHeat)` сам
   no-op'ится на null).
7. Записать результат в `SLOT_OUTPUT`, очистить LEFT и RIGHT, уменьшить
   FLUX на 1.

### Рецепты блоков

5 файлов в `src/main/resources/data/tfc_aeronautics/recipe/crafting/welding_depot/`:

```
"III" (3 двойных слитка металла)
" C " (create:andesite_casing в центре)
```

`show_notification: false` по конвенции override-рецептов.

### Капасити (Capabilities)

`WeldingDepotCapabilities.register`:

- `Capabilities.ItemHandler.BLOCK` → `WeldingDepotItemHandler` (обёртка
  с жёстким разделением insert/extract, см. выше).

### Модели и текстуры

Placeholder: геометрия скопирована с `create:block/depot/block.json`
(side и casing — наши placeholder-PNG, верх — текстуры TFC
`tfc:block/metal/smooth/<metal>`). Структура файлов:

- `models/block/welding_depot/base.json` — родитель, наследует геометрию
  Create's depot и переопределяет текстуры на наши.
- `models/block/welding_depot/{wrought_iron,steel,black_steel,blue_steel,red_steel}.json`
  — 5 child-моделей, parent = base, у 4 из них override `top` на
  `tfc:block/metal/smooth/<metal>` (для `wrought_iron` оставлен дефолтный
  из base — тот же TFC-путь).
- `models/item/metal/welding_depot/<material>.json` — 5 item-моделей,
  parent = соответствующая block-модель.
- `blockstates/metal/welding_depot/<material>.json` — 5 blockstate'ов,
  каждый `{"variants": {"": {"model": "tfc_aeronautics:block/welding_depot/<material>"}}}`.
- `textures/block/welding_depot/{side, casing}.png` — 2 PNG: side —
  копия `create:block/depot/depot_side.png`, casing — копия
  `andesite_casing.png`. Верхняя грань собственных текстур не имеет —
  берётся из TFC (`tfc:block/metal/smooth/<metal>`, 16×16, без анимации).

### Регистрация в моде

- `TFCAeronautics.java`: добавлен вызов
  `WeldingDepotRegistration.register(modEventBus);` перед
  `CreativeTabs.register(modEventBus);`.
- `CreativeTabs.java`: добавлен вывод `DEPOT_ITEMS.values()` в
  `displayItems`.

### Что ещё нужно сделать

- `.bbmodel` от пользователя — после получения при необходимости обновить
  `base.json` (если новая геометрия отличается от Create's depot). Верх
  уже привязан к TFC `tfc:block/metal/smooth/<metal>`, PNG-заглушки верха
  удалены.

---

## 29. Точная температура через инженерные очки Create

TFC показывает температуру предмета в тултипе строкой вида
«Оранжевое****», где категория привязана к `Heat`-enum, а звёздочки — к
положению температуры внутри диапазона. Это удобно для общего понимания
«горячо ли», но скрывает точное значение — а оно важно для ремесленных
операций (ковка при 1100 °C, сварка при 1300 °C).

Идея: расширить поведение инженерных очков Create (`create:goggles`) на
TFC-предметы. Когда игрок носит очки, те же строки тултипа заменяются на
точные значения в градусах Цельсия, окрашенные в цвет heat-категории.
Для разных строк используются разные температуры, потому что семантика
различается:

| Контекст | Источник температуры |
|----------|----------------------|
| Самостоятельная heat-строка (`tfc.enum.heat.*`, `tfc.tooltip.temperature_*`) | `HeatCapability.getTemperature(stack)` — текущая температура предмета |
| `tfc.tooltip.melts_into` (вложенная) | `HeatingRecipe.getRecipe(stack).getTemperature()` — температура плавления |
| `tfc.tooltip.fuel_burns_at` (вложенная) | `Fuel.get(stack).temperature()` — температура горения |

### Точка перехвата

Без mixin в TFC. Подписка на тот же `ItemTooltipEvent`, что и сам TFC
(`ClientForgeEventHandler.onItemTooltip` → `IHeatView.addTooltipInfo`).
Класс подписчика:

* `src/client/java/ru/aeronautics/client/HeatTooltipGoggles.java`
* `@EventBusSubscriber(modid = MOD_ID, value = Dist.CLIENT)` — авторегистрация,
  без правок в `TFCAeronautics.java`.
* `@SubscribeEvent(priority = EventPriority.LOWEST)` — выполняемся после TFC,
  поэтому TFC-строка уже лежит в `event.getToolTip()`.

### Алгоритм

Два прохода по `event.getToolTip()`:

**Pass 1 — самостоятельная heat-строка.** Ищем компонент с
`getContents().getKey().startsWith("tfc.enum.heat.")` или
`"tfc.tooltip.temperature_"` — это строка из `IHeatView.addTooltipInfo`.
Заменяем её на нашу `replacement` плюс siblings оригинала, кроме
Unicode-звёздочек `٭` (TFC их приклеивает к базе в COLOR-стиле).
Суффиксы « - can work» / « - can weld» / « - DANGER» сохраняются.

**Pass 2 — вложенная heat-категория.** Многие TFC-строки (топливо,
плавление, плюс любые строки, которые TFC или другой аддон соберёт через
`Component.translatable(..., heatCategory, ...)`) встраивают heat-категорию
как `Component`-аргумент в `TranslatableContents.args[]`. Рекурсивный
`remapNestedHeat` обходит args[] каждого TranslatableContents, находит
sub-component с ключом `tfc.enum.heat.*` и пересобирает компонент
через `Component.translatable(key, newArgs)`, заменяя только этот
аргумент на наш `replacement`. Если в `args[]` ничего не нашлось —
возвращает оригинал, чтобы `tooltip.set(...)` не сработал.

Это покрывает не только `tfc.tooltip.fuel_burns_at` и
`tfc.tooltip.melts_into`, но и любые будущие TFC/аддон-строки, которые
держат heat-категорию как вложенный Component.

### Что показывается

* Без очков: «Оранжевое****» (стандартное TFC-поведение).
* С очками, для нагретого медного слитка при 777 °C:
  * самостоятельная heat-строка: «777 °C - Can Work» (цвет heat-категории);
  * `Melts into 200 mB of Copper (at 1080 °C)` — температура плавления из
    рецепта, не текущая;
  * для топлива типа charcoal: «Burns at 850 °C for 1 hour» — температура
    горения из реестра `Fuel`.

Суффиксы « - can work», « - can weld», « - DANGER» сохраняются в
самостоятельной строке (TFC хранит их как siblings одного
`MutableComponent`, мы их копируем через `append(sibling)`, отбрасывая
только Unicode-звёздочки `٭`, которые TFC добавляет в COLOR-стиле — см.
`TemperatureDisplayStyle.COLOR`).

### Используемое API

* `net.dries007.tfc.common.component.heat.HeatCapability.get(stack)`,
  `HeatCapability.getTemperature(stack)` — публичные методы (см.
  `code_references/TerraFirmaCraft/src/main/java/net/dries007/tfc/common/component/heat/HeatCapability.java`).
* `net.dries007.tfc.common.component.heat.Heat.getHeat(float).getColor()` —
  публичное API.
* `net.dries007.tfc.common.recipes.HeatingRecipe.getRecipe(stack)` →
  `getTemperature()` — публичное API.
* `net.dries007.tfc.util.data.Fuel.get(stack)` → `temperature()` —
  публичное API.
* `com.simibubi.create.content.equipment.goggles.GogglesItem#isWearingGoggles(Player)`
  — публичный статический метод, автоматически учитывает Curios через
  предикаты, добавленные `Curios.init()`.

### Переводы

Новые строки не нужны. Используется уже существующий TFC-ключ
`tfc.tooltip.temperature_celsius` (`%s °C`), определённый в
`assets/tfc/lang/*.json` для всех локалей, включая `ru_ru.json` (даст
«1050 °C» в русской локали).

### Краевые случаи

| Случай | Поведение |
|--------|-----------|
| Игрок не носит очки | TFC-категория как обычно; ранний выход на шаге 3. |
| Предмет без `HeatCapability` | Ранний выход на шаге 2. |
| Предмет холодный (`temperature ≤ 0`) | Ранний выход на шаге 4. |
| Очки в Curios-слоте | `isWearingGoggles` учитывает это автоматически. |
| TFC-стиль `CELSIUS/Fahrenheit/etc.` | Числовая строка получает цвет категории — бонус. |
| `event.getEntity() == null` (титульный экран и пр.) | Ранний выход на шаге 1. |
| TFC/Create отключены | `catch (Throwable)` в обработчике — fail silent, тултипы других модов не страдают. |
| `melts_into`, но рецепт не найден | Используется текущая температура стека как fallback. |
| `fuel_burns_at`, но топливо не определено | Используется текущая температура стека как fallback. |

### Что НЕ делается

* Не правим `HeatTooltip`-стиль в TFC-конфиге — приоритет нашего подписчика ниже TFC, поэтому иначе строка дублировалась бы.
* Не добавляем миксины (`tfc_aeronautics.mixins.json` остаётся без изменений).
* Не делаем свой ключ перевода — переиспользуем TFC-ключ.

## 30. Точная температура в heat-индикаторах блок-GUI

Расширение фичи из §29 на блок-GUI TFC. Без очков — TFC рисует heat-категорию («Оранжевое****») в тултипе, всплывающем при наведении на полоску жара у костра/печи/кузни/тигля. С очками в той же строке — точное значение в °C, окрашенное в цвет категории.

### Что именно расширяем

TFC рисует heat-индикатор в `renderTooltip` семи экранов:

| Экран | Блок |
|---|---|
| `FirepitScreen`        | Костёр (Fire Pit) |
| `FireboxScreen`        | Firebox (камин/очаг) |
| `CharcoalForgeScreen`  | Charcoal Forge (угольная кузня) |
| `BlastFurnaceScreen`   | Blast Furnace (печь) |
| `CrucibleScreen`       | Crucible (тигель) |
| `GrillScreen`          | Grill |
| `PotScreen`            | Pot |

Все они используют **один и тот же паттерн**:

```java
final var text = TFCConfig.CLIENT.heatTooltipStyle.get().formatColored(blockEntity.getTemperature());
if (text != null) {
    graphics.renderTooltip(font, text, mouseX, mouseY);
}
```

Это — единственное место, где нужно перехватывать.

### Реализация

`@Redirect` на `INVOKE` интерфейсного метода
`net.dries007.tfc.config.TemperatureDisplayStyle#formatColored(F)MutableComponent` в каждом из семи экранов.
Хэлпер `HeatTooltipGoggles.withGoggles(temperature)` возвращает `MutableComponent` точного °C, если игрок в очках; иначе `null` — в этом случае `@Redirect` пробрасывает в оригинальный `style.formatColored(temperature)`.

Семь файлов-прайм-фейсов (каждый ≈ 22 строки), общий хэлпер на `HeatTooltipGoggles.exactTemp` (тот же, что для тултипов предметов):

- `src/client/java/ru/tfc_aeronautics/mixin/client/screens/CharcoalForgeScreenMixin.java`
- `src/client/java/ru/tfc_aeronautics/mixin/client/screens/FirepitScreenMixin.java`
- `src/client/java/ru/tfc_aeronautics/mixin/client/screens/BlastFurnaceScreenMixin.java`
- `src/client/java/ru/tfc_aeronautics/mixin/client/screens/CrucibleScreenMixin.java`
- `src/client/java/ru/tfc_aeronautics/mixin/client/screens/FireboxScreenMixin.java`
- `src/client/java/ru/tfc_aeronautics/mixin/client/screens/GrillScreenMixin.java`
- `src/client/java/ru/tfc_aeronautics/mixin/client/screens/PotScreenMixin.java`

Регистрация — одним блоком `"client"` в существующем `tfc_aeronautics.mixins.json` (см. `src/main/resources/tfc_aeronautics.mixins.json`). Имена в блоке имеют префикс `client.screens.<ClassName>` — они резолвятся в `ru.tfc_aeronautics.mixin.client.screens.<ClassName>`, что укладывается в общий `"package"` корень и не плодит отдельный JSON/`mods.toml` `[[mixins]]`-блок.

### Краевые случаи

| Случай | Поведение |
|---|---|
| Игрок без очков | `withGoggles` → `null` → пробрасываем в оригинальный `formatColored`. |
| Блок холодный (`temperature ≤ 0`) | `withGoggles` → `null` (Heat.getHeat вернёт `null` или цвет `WHITE`). |
| Очки в Curios | `isWearingGoggles` учтёт. |
| Игрок `null` (титульный экран) | `Minecraft.getInstance().player == null` → возврат `null` в `withGoggles`. |
| Категория как стиль уже `CELSIUS/Fahrenheit/etc.` | Берём ту же температуру из `getTemperature()`, красим в цвет категории — бонус как в §29. |
| `CrucibleScreen` показывает alloy и металлы | alloy-строки (без heat) не затрагиваются — перехват только на конкретный `formatColored` INVOKE. |
| TFC отключён | mixin просто не загрузится — никаких side-effects на сервере. |

### Что НЕ делается

* Не правим `TemperatureDisplayStyle` (нет интерфейс-миксина).
* Не дублируем логику очков — общий `HeatTooltipGoggles.withGoggles`.
* Не трогаем `ItemTooltipEvent` (`§29`) — оно про слоты инвентаря, здесь про блок-GUI.

---

## 31. Редстоун-пластина (Redstone Plate)

`tfc_aeronautics:redstone_plate` — плоский предмет-«камень-заменитель» в редстоун-схемах. В TFC-мире обычный камень — особый ресурс, требующий knapping'а; ванильные/Create/Simulated рецепты с `c:stones` в редстоун-крафтах труднодоступны в стандартном TFC-прогрессии. `redstone_plate` решает это: единый 1-юнитовый заменитель камня, ложится в стандартный TFC-путь обработки (smooth slab → plate) и подходит для всех редстоун-схем.

Регистрация: `RedstonePlateRegistration.REDSTONE_PLATE` в `src/main/java/ru/tfc_aeronautics/redstone_plate/RedstonePlateRegistration.java`, item-only (без Block-класса). В креатив-табе мода: `CreativeTabs.java:58`. Текстура — `assets/tfc_aeronautics/textures/item/redstone_plate.png` (источник — `blockbench/redstone_plate.bbmodel`). Lang-ключ `item.tfc_aeronautics.redstone_plate`: «Redstone Plate» / «Плита для редстоуна».

### Получение

`data/tfc_aeronautics/recipe/crafting/redstone_plate.json` — shaped `["SS"]`: 2× `#c:stones/smooth_slabs` → 4 `tfc_aeronautics:redstone_plate`. Smooth slab получается через TFC stone-crafting (нож/молоток по булыжнику/гладкому камню в stone-tier), поэтому рецепт полностью вписывается в TFC-прогрессию и не требует Create-only ингредиентов.

### Рецепты с использованием redstone_plate

Первая партия — 9 override-рецептов, формирующих редстоун-прогрессию TFC Aeronautics:

| Предмет | Pattern | Count | Источник |
|---|---|---|---|
| `minecraft:repeater` | `["TRT"," P "]` | 1 | vanilla override (`data/minecraft/recipe/repeater.json`) |
| `minecraft:comparator` | `[" T ","TRT"," P "]` | 1 | vanilla override (`data/minecraft/recipe/comparator.json`) |
| `create:pulse_repeater` | `["RBT","PPP"]` | 3 | Create override (`data/create/recipe/crafting/logistics/pulse_repeater.json`) |
| `create:pulse_extender` | `["  T","RBT","PPP"]` | 3 | Create override (`data/create/recipe/crafting/logistics/pulse_extender.json`) |
| `create:pulse_timer` | `["GBT","PPP"]` | 3 | Create override (`data/create/recipe/crafting/logistics/pulse_timer.json`) |
| `create:powered_latch` | `[" T ","RLR"," P "]` | 1 | Create override (`data/create/recipe/crafting/logistics/powered_latch.json`) |
| `create:powered_toggle_latch` | `["T","L","P"]` | 1 | Create override (`data/create/recipe/crafting/logistics/powered_toggle_latch.json`) |
| `simulated:redstone_accumulator` | `["RRR","RBT","PPP"]` | 3 | Simulated override (`data/simulated/recipe/redstone_accumulator.json`) |
| `simulated:redstone_inductor` | `[" C ","RBT","PPP"]` | 3 | Simulated override (`data/simulated/recipe/redstone_inductor.json`) |

Буквенные обозначения: `T = minecraft:redstone_torch`, `R = minecraft:redstone`, `P = tfc_aeronautics:redstone_plate`, `B = tfc:metal/sheet/brass`, `G = #tfc_aeronautics:gem` (9 TFC-гемов из `Ore.Type.GEM`: amethyst/diamond/emerald/lapis_lazuli/opal/pyrite/ruby/sapphire/topaz), `L = minecraft:lever`, `C = tfc:metal/sheet/copper`. Пробел `" "` внутри строки = пустой слот (1.21.1 парсер требует именно `' '`, не `.`).

Подробности каждого рецепта (что заменено, мотивация, `show_notification: false`) — в [§19](#19-простые-замены-рецептов-recipe-overrides) и `plans/recipe-overrides.md`. Все 9 — ветка 1 скилла `recipe-override` (recipe-id в namespace источника, без `BANNED_RECIPES`), `show_notification: false`, `category: "redstone"`.

### Дизайн

* **1-юнитовый заменитель камня.** В отличие от оригинальных рецептов, где камень занимает 3×3 слота (например, `SSS` в нижнем ряду), `redstone_plate` занимает 1 слот. Это позволяет:
  * сжимать паттерн до 3×2 для базовых редстоун-элементов (repeater, pulse_repeater, pulse_timer), оставляя верхний ряд под уникальные ингредиенты;
  * упрощать 3-строчные паттерны до 3×1 (powered_toggle_latch: `["T","L","P"]` вместо `[" T "," C ","SSS"]`).
* **Только в редстоун-схемах.** `redstone_plate` намеренно не используется в не-редстоун крафтах (механика, кинематика, обшивка). Там камень — булыжник в полном смысле, и замена идёт через `minecraft:cobblestone` в тегах. Здесь «камень» — печатная плата; `redstone_plate` — её 1-юнитовый физический аналог.
* **Сохранение recipe-id.** Все 9 override'ов лежат в namespace источника (`minecraft` / `create` / `simulated`), поэтому advancement'ы Create / Simulated / vanilla засчитываются без правок (прецедент §19).
* **Первый в проекте `data/minecraft/recipe/`-override.** `repeater.json` / `comparator.json` — впервые в проекте override в ванильном namespace. Datapack-merge для `minecraft:` работает идентично, без специальных правок (см. `feedback_recipe_override_convention.md`).
* **Pulse_timer и `#tfc_aeronautics:gem`.** Оригинальный Create-рецепт `pulse_timer` использует `minecraft:amethyst_shard`. После override через тег `#tfc_aeronautics:gem` ванильный аметист больше не работает — это намеренное решение (TFC-only прогрессия), прецедент — `optical_sensor.json` / `laser_sensor.json` / `laser_pointer.json` в `data/simulated/recipe/`.
* **Count ×3 для 5 рецептов.** `pulse_repeater` / `pulse_extender` / `pulse_timer` / `redstone_accumulator` / `redstone_inductor` идут count=3 (сравни с 1 в оригиналах Create/Simulated) — компенсация за более редкие TFC-материалы. `repeater` / `comparator` / `powered_latch` / `powered_toggle_latch` — count=1 (repeater упал 3→1 относительно vanilla, остальные совпадают с оригиналами).

---

## 32. Лезвие харвестера через TFC-наковальню (Harvester Blade)

Механический харвестер Create собирается по ванильному рецепту `["AIA","AIA"," C "]` (`create:andesite_alloy` + `c:plates/iron` + `create:andesite_casing`). В TFC-сборке оба ключевых ингредиента недоступны (`c:plates/iron` пуст по per-metal subtag-конвенции, андезитовый сплав — Create-only цикл), а сам харвестер — один из ключевых блоков ранней фермерской автоматизации (см. `§24 TFC FOOD processing в Create-машинах`). Заменяем на двухступенчатую цепочку:

1. **Шаг 1** — выковать лезвие на TFC-наковальне tier ≥ 3 из листа кованого железа.
2. **Шаг 2** — заверстать pattern `["BC"]` на верстаке: blade + andesite_casing → `create:mechanical_harvester`.

Прецедент — раздел `§25 Drill Head` (идентичная двухступенчатая схема «TFC-наковальня + crafting override»).

### Регистрация предмета

Пакет `src/main/java/ru/tfc_aeronautics/harvester_blade/`. По образцу `SawBladeRegistration` — один `DeferredHolder<Item, Item>` `HARVESTER_BLADE` (`tfc_aeronautics:harvester_blade`) с vanilla `Item.Properties()`. Подключён в `TFCAeronautics` через `HarvesterBladeRegistration.register(modEventBus)` сразу после `SawBladeRegistration`; в `CreativeTabs.MAIN.displayItems` добавлен `output.accept(HARVESTER_BLADE.get())` между saw_blade и drill_head. Локализация — `item.tfc_aeronautics.harvester_blade` = «Harvester Blade» / «Лезвие комбайна».

### Модель

`parent: "create:block/mechanical_harvester/blade"` — Fleck partial model Create, описывающая динамическую часть харвестера (2 wheel + 4 blade + 4 trim). Прецедент импорта чужой block-модели через `parent` — `unfired_basin.json` (§15, тоже `parent: "create:block/basin/block"`). Свои текстуры не задаём — `blade.json` уже содержит `harvester` / `anvil` / `andesite_casing_short`, которые резолвятся в стандартный Minecraft + Create-текстуры.

`display` секция задана для всех контекстов рендера (`ground` / `fixed` / `gui` / `thirdperson` / `firstperson`); значения `rotation` / `translation` / `scale` взяты из `display.fixed` родительской модели `create:block/mechanical_harvester/item` (`rotation: [0, 180, 0]`, `translation: [0, 0.5, -4]`, `scale: [0.5, 0.5, 0.5]`). Для `ground` и `fixed` translation скорректирован под ручной инвентарь; `gui` оставлен с rotation `[30, 45, 0]` (стандартный угол обзора блока в GUI). Без полного display'а предмет в `thirdperson` / `firstperson` рендерился бы дефолтным transform (прецедент бага — `feedback_block_model_uvs.md`).

Поля `__comment` и `neoforge_data` в `blade.json` ванильный `BlockModel`-десериализатор игнорирует — они не ломают item-рендер.

### Anvil-рецепт

Один рецепт в `data/tfc_aeronautics/recipe/anvil/harvester_blade.json` (прецедент — `saw_blade.json` рядом, идентичная металлургическая форма «лист → режущий инструмент»):

```json
{
  "type": "tfc:anvil",
  "ingredient": { "item": "tfc:metal/sheet/wrought_iron" },
  "result": { "count": 1, "id": "tfc_aeronautics:harvester_blade" },
  "rules": ["punch_last", "hit_not_last", "bend_not_last"],
  "apply_bonus": false,
  "tier": 3
}
```

`tier: 3` — wrought iron (как `saw_blade`). Forge-цепочка намеренно отличается от `saw_blade` (`hit_last/hit_second_last/hit_third_last`): `punch_last` продавливает контур лезвия, `hit_not_last` требует хотя бы одного общего уковывания, `bend_not_last` добавляет изгиб кромки — три разных `ForgeRule`-типа, что делает крафт выразительно отличным и не позволяет «закликать» рецепт одной операцией.

### Item heat

`src/main/resources/data/tfc_aeronautics/tfc/item_heat/harvester_blade.json` — точная копия `saw_blade.json`: `heat_capacity: 6.0`, `forging_temperature: 921.0°C`, `welding_temperature: 1228.0°C`. Wrought iron — единственный металл рецепта, никакого `bonus: copy_worst` не требуется (как и у `saw_blade`).

Без `tfc:item_heat` записи TFC fire pit / coal forge / наковальня **тихо отвергают** предмет (`Cannot heat tfc_aeronautics:harvester_blade` в логе) — прецедент `feedback_tfc_item_heat_required.md`.

### Shadow crafting-рецепта

Файл `data/create/recipe/crafting/kinetics/mechanical_harvester.json` лежит под тем же путём, что ванильный Create-рецепт (`code_references/Create/src/generated/resources/data/create/recipe/crafting/kinetics/mechanical_harvester.json`), поэтому datapack-merge автоматически заменяет его без правки `BANNED_RECIPES` (конвенция `feedback_recipe_override_convention.md`, ветка 1 скилла `recipe-override`):

```json
{
  "type": "minecraft:crafting_shaped",
  "category": "misc",
  "show_notification": false,
  "key": {
    "B": { "item": "tfc_aeronautics:harvester_blade" },
    "C": { "item": "create:andesite_casing" }
  },
  "pattern": [ "BC" ],
  "result": { "count": 1, "id": "create:mechanical_harvester" }
}
```

`show_notification: false` — структурный reshape (3×3 «крест» оригинала → 1×2 «полоску»), конвенция для всех override-рецептов мода (`feedback_show_notification_false.md`). Recipe-id остаётся `create:crafting/kinetics/mechanical_harvester`, advancement Create (если он ссылается на этот id) засчитывается без правок.

### Что НЕ сделано и почему

* **3D-модель предмета не своя** — используется `parent` на Fleck partial `create:block/mechanical_harvester/blade`. Это работает, потому что текстуры и элементы лезвия уже описаны в `blade.json`; создавать свою копию JSON с теми же текстурами не имеет смысла до тех пор, пока не появится уникальный арт.
* **Нет `bonus: copy_worst`** — лезвие крафтится строго из wrought_iron, единого «материала» нет.
* **Один anvil-рецепт** — нет second-tier (steel) варианта. Если в будущем потребуется более прочный вариант (например, для тяжёлых культур типа sugarcane), добавляется вторым рецептом с `tier: 4` и `tfc:metal/sheet/steel` (прецедент — двухрецептная схема `drill_head` через welding, §25).

---

## 33. Сохранение тепла в `create:pressing` (RecipeApplierHeatMixin)

### Проблема

Ванильный `MechanicalPressBlockEntity` Create обрабатывает рецепты типа `create:pressing`
через `RecipeApplier.applyRecipeOn`. Эта утилита собирает выходные `ItemStack`-и
через `pr.rollResults(...)` → `output.rollOutput(random)` — **свежие** `ItemStack`
без data-компонентов входа. TFC-heat (data-компонент `TFCComponents.HEAT`) при
этом теряется: положив горячий медный слиток в `MechanicalPress` под рецептом
`create:pressing/tight_sheet_copper`, на выходе получаем холодный тонкий лист —
даже несмотря на то, что `data/tfc_aeronautics/tfc/item_heat/copper_tight_sheet.json`
определяет для tight_sheet heat-компонент.

`StampingPressBlockEntity` (наш собственный пресс) этой проблемы не имеет: он
ходит через `PressingBehaviour`, но рецепты берёт из TFC `AnvilRecipe` и копирует
heat вручную в `assemble(...)` (`stamping_press/StampingPressBlockEntity.java:172`).
Покрыть нужно именно ванильный Create-пресс + belt-press + sequenced assembly
с pressing.

### Точка вставки

Файл: `src/main/java/ru/tfc_aeronautics/mixin/RecipeApplierHeatMixin.java`.

```java
@Mixin(RecipeApplier.class)
public abstract class RecipeApplierHeatMixin
{
    @Inject(method = "applyRecipeOn(Lnet/minecraft/world/level/Level;"
        + "Lnet/minecraft/world/item/ItemStack;"
        + "Lnet/minecraft/world/item/crafting/Recipe;Z)Ljava/util/List;",
        at = @At("RETURN"))
    private static void aeronautics$preserveHeatOnPressingOutputs(
        Level level, ItemStack stackIn, Recipe<?> recipe,
        boolean returnProcessingRemainder, CallbackInfoReturnable<List<ItemStack>> cir
    ) { ... }
}
```

* **Цель** — `com.simibubi.create.foundation.recipe.RecipeApplier`, метод
  `applyRecipeOn(Level, ItemStack, Recipe<?>, boolean) → List<ItemStack>`.
  Это **level-overload** — entity-overload (для `ItemEntity`) внутри
  делегирует ему (`RecipeApplier.java:18`), так что один inject покрывает
  оба сценария.
* **Точка инжекта** — `at = @At("RETURN")`. Нам нужно модифицировать
  уже созданные `ItemStack`-и в выходном списке; `HEAD` не подходит, потому
  что выход ещё не сформирован. Поскольку мы держим **ту же ссылку** на
  `ItemStack`, что потом идёт в `entity.setItem(...)` (entity-overload)
  или в `outputs` (caller-сайт в `MechanicalPressBlockEntity`), правки
  пропагируются в инвентарь / `ItemEntity` без отдельной сериализации.
* **Фильтр** — `if (!(recipe instanceof PressingRecipe)) return;`.
  `PressingRecipe` импортируется из `com.simibubi.create.content.kinetics.press`.
  Mixin не активируется для `create:mixing`, `create:milling`,
  `create:compacting`, `create:splashing` и других `ProcessingRecipe`-ов —
  они проходят через тот же `applyRecipeOn`, но не должны получать
  TFC-heat-поведение.

### Heat transfer

Тот же inline-паттерн, что уже сложился в `StampingPressBlockEntity.assemble`
(L171-173) и `WeldingDepotBlockEntity.tryWeld` (L210-215):

```java
IHeat inputHeat = HeatCapability.get(stackIn);
if (inputHeat == null) return;             // вход не TFC-предмет, no-op
for (ItemStack out : outputs) {
    if (out.isEmpty()) continue;
    IHeat outputHeat = HeatCapability.get(out);
    if (outputHeat == null) continue;      // выход не heat-capable, no-op
    outputHeat.setTemperatureIfWarmer(inputHeat);
}
```

* `HeatCapability.get(ItemStack)` (`HeatCapability.java:42`) — `@Nullable IHeat`,
  возвращает `null` если у предмета нет `TFCComponents.HEAT`.
* `IHeat.setTemperatureIfWarmer(IHeat other)` (`IHeat.java:41`) — оставляет
  `output.temperature = max(input.temperature, output.temperature)`. Это
  и есть «точное сохранение»: выход не холоднее входа.
* `setTemperatureIfWarmer` (default-метод) уже делает `null`-проверку на
  `other`, но мы делаем её явно ради ясности (и чтобы не делать лишний
  capability-lookup на холодных входах).

### Что покрыто

* **World-mode** ванильного `MechanicalPressBlockEntity` —
  `tryProcessInWorld` (`MechanicalPressBlockEntity.java:115-146`).
  Bulk-ветка вызывает entity-overload → level-overload (через mixin);
  non-bulk-ветка сразу зовёт level-overload.
* **Belt-mode** — `tryProcessOnBelt` (`MechanicalPressBlockEntity.java:149-168`),
  тоже level-overload.
* **Sequenced assembly** с `create:pressing`-шагом — `SequencedAssemblyRecipe`
  резолвится в `PressingRecipe` через `AllRecipeTypes.PRESSING.find(...)`
  и проходит тот же путь.
* **Кастомный пресс мода (`tfc_aeronautics:stamping_press`)** — не
  затрагивается, потому что он идёт мимо `PressingRecipe` (рецепты
  TFC-`AnvilRecipe` и своя ручная сборка выхода). Это правильно —
  штамп сам копирует heat.

### No-op случаи (намеренные)

* **Рецепт не `PressingRecipe`** — `instanceof` гейт отсекает все прочие
  `ProcessingRecipe`-ы.
* **Вход без TFC heat** — `HeatCapability.get(stackIn) == null` →
  ранний return.
* **Выход без `tfc/item_heat` JSON** — `HeatCapability.get(out) == null` →
  skip элемента. Это критично: если другие моды добавят `create:pressing`
  рецепты с не-TFC выходами (например, ванильный `create:copper_sheet`),
  mixin тихо пропустит их, не уронив NPE.

### Что НЕ покрыто (известное ограничение)

* **Basin-mode** ванильного `MechanicalPressBlockEntity`. Сценарий:
  пресс стоит над басейном, басейн уже прогрет, игрок кладёт в басейн
  ингот. `tryProcessInBasin` (`MechanicalPressBlockEntity.java:82-99`)
  вызывает унаследованный `BasinOperatingBlockEntity.applyBasinRecipe()`
  → `BasinRecipe.apply()` (`BasinRecipe.java:65-177`). Внутри — **другая**
  ветка создания выхода: `recipe.getResultItem(level.registryAccess())`
  (L161) + `basin.acceptOutputs(...)` (L172), минуя `RecipeApplier.applyRecipeOn`.
  Mixin туда не дотянется.

  Для TFC-металлов basin-прессование практически не используется
  (basin-рецепты обычно жидкостные: сплавы, отливка через
  `SpoutCastingBehavior`). Если потребуется покрыть — добавляется
  отдельным mixin на `BasinRecipe.apply` или TAIL на `applyBasinRecipe`,
  с логикой «найти input слот с heat-capability, скопировать на
  result».

### Почему mixin на `RecipeApplier`, а не recipe wrapper

Альтернативы, которые были отвергнуты:

* **Mixin на `PressingRecipe.assemble(...)`**. `assemble` унаследован от
  `ProcessingRecipe` (L174) и вызывается не из press-флоу — реальный
  press зовёт `rollResults()` напрямую, минуя `assemble()`. Миксить
  `assemble` означало бы покрыть не-press сценарии (recipe book, JEI)
  и пропустить именно press. Бесполезно.
* **Mixin на `MechanicalPressBlockEntity.tryProcessInWorld` /
  `tryProcessOnBelt`**. Два отдельных mixin-сайта, плюс аналогичные
  методы в кастомных BE, реализующих `PressingBehaviourSpecifics`
  (наш `StampingPressBlockEntity` — но он идёт мимо `PressingRecipe`).
  Хрупко и множится при добавлении новых consumer-ов.
* **Wrapper вокруг `PressingRecipe` через `RecipeManager.apply`**. Каждый
  `create:pressing` JSON-рецепт оборачивается в подкласс с overridden
  `assemble`. Чище концептуально, но требует ещё один mixin (на
  `RecipeManager.apply`) и усложняет recipe-id resolution.

Mixin на `RecipeApplier.applyRecipeOn` — единая точка перехвата для
**всех** consumer-ов `create:pressing`, не ломает `PressingRecipe.assemble()`
контракт, не требует модификации recipe-сериализатора. LVT-рисков нет:
`HeatCapability` и `IHeat` — обычные TFC-классы, не mixin-ы, поэтому
памятки `feedback_mixin_cross_target_access.md` и
`feedback_mixin_lvt_hierarchy_check.md` не актуальны.

---

## 34. Змеевик-конденсатор (Condenser Coil)

Блок-труба, перегоняющий жидкость из `create:fluid_tank`, стоящего над
нагревательным элементом, в две другие жидкости: `result` уходит через
выходную грань в трубную сеть Create, `residue` остаётся в баке. Это первый
потребитель шины `HeatDealer` помимо басина Create и парового котла — то
есть «дистилляция» в моде делается не отдельной интеграцией с TFC-источниками
тепла, а через ту же общую шину, что описана в
[разделе 16](#16-нагревательные-элементы-heat-dealers).

```
[источник тепла] ──> [create:fluid_tank] ──> [condenser_coil] ──> [труба → result]
                          (input)             (water: ───►)
```

Терминология полей рецепта (`input` / `min_temperature` / `result` /
`residue` / `result_percent` / `rate`) и чеклист реализации — в
[`plans/condenser-coil.md`](../plans/condenser-coil.md). Здесь — дизайн и
особенности, которые стоит проговорить подробно.

### Связка в мире

Змеевик не «знает» про конкретные нагреватели — он идёт по шине
`HeatDealer.REGISTRY`, как и басин в `BasinBlockEntityMixin`. На каждом
тике `CondenserCoilBlockEntity#readHeatSourceTemperature` спрашивает
`HeatDealer.findTemperature(level, tankControllerPos.below(), state)` и
получает градусы Цельсия напрямую. Дальше идёт сравнение
`recipe.minTemperature() <= t`.

Это **не** шкала `BoilerHeater` из Create: `HeatDealers.toBoilerHeat`
переводит °C в ступени SU (`0..7` шагом 200 °C) для парового котла и
применяется только там. Дистилляция сравнивает сырые °C — у рецепта
есть только нижняя граница (например, `min_temperature: 60`), выше
которой прогресс идёт без ограничений. В шкале SU это всё, что выше
соответствующей ступени, схлопывать нечего. Физически разница
осмысленная: рецепту важен нижний порог, а не «как много SU набралось».

### Две оси змеевика и `canHaveFlowToward`

Змеевик хостит собственный `FluidTransportBehaviour`
(`CondenserCoilFluidBehaviour extends FluidTransportBehaviour`), у которого
`canHaveFlowToward(state, face)` возвращает `true` **только** для двух
граней **водяной оси**. Для Create это выглядит как прямая труба вдоль
этой оси — вода течёт штатной логикой Create, свой код потока не пишется.

- **Паровая ось** (X или Z через blockstate `AXIS`) — это не жидкостное
  соединение вообще. Змеевик просто идёт по линии блоков от «паровой
  грани» в сторону `create:fluid_tank`. Вход и выход взаимозаменяемы:
  входом считается та грань, с которой нашёлся нагреваемый бак, выходом —
  противоположная. Blockstate-свойства для этого отдельного не нужно.
- **Водяная ось** (Y или вторая горизонталь через `WATER_VERTICAL`) —
  жидкостное соединение, вода идёт сквозь змеевик.

Грани на паровой оси **намеренно закрыты** для pipe-сети Create. Если бы
`result-face` возвращал `true` в `canHaveFlowToward`, Create связал бы
водяную и паровую оси в одну сеть через общий
`interfaces: Map<Direction, PipeConnection>` — и охлаждающая вода
утекала бы в бак результата, загрязняя дистиллят. Изоляция контуров —
это и есть главное архитектурное решение змеевика.

Поскольку грани паровой оси не в pipe-сети coil'а, дистиллят в
output-бак доставляется **прямым `IFluidHandler.fill`** в каждый блок
по пути — через `CondenserCoilBlockEntity.pushAlongPipeNetwork`. Это
BFS-обход от coil'а по Create-трубам (≤3 трубы, как для входного
детекта), который кладёт жидкость в `IFluidHandler.BLOCK` каждой
трубы и в первый найденный бак (output). Никакого давления,
никакого `addPressure` — мы не используем pipe-граф Create вообще.

### Blockstate

| Свойство | Тип | Значения | Назначение |
|----------|-----|----------|------------|
| `AXIS` | `EnumProperty<Direction.Axis>` | `X`, `Z` | Паровая ось (вход/выход). Y исключён сознательно. |
| `WATER_VERTICAL` | `BooleanProperty` | `true`/`false` | `true` → водяная ось Y; `false` → вторая горизонталь. |

Итого 4 комбинации. Ось воды выводится как
`WATER_VERTICAL ? Y : (AXIS == Z ? X : Z)`. Цикл поворота ключом сначала
флипает `WATER_VERTICAL`, при повторном цикле — меняет `AXIS` и сбрасывает
`WATER_VERTICAL` в `false`.

### Получение (крафт блока)

Vanilla shaped 3×3 в обычном верстаке:

```text
   P
  PPP     P = create:fluid_pipe
   P
```

→ 1× `tfc_aeronautics:condenser_coil`.

- recipe-id: `tfc_aeronautics:crafting/condenser_coil`
- JSON: [`data/tfc_aeronautics/recipe/crafting/condenser_coil.json`](../src/main/resources/data/tfc_aeronautics/recipe/crafting/condenser_coil.json)

### Машина состояний: IDLE → WARMUP → RUNNING

```text
                 ┌──────────┐
                 │   IDLE   │◄───────────────────────────────┐
                 └────┬─────┘                                │
       (tank has input matching recipe,                     │
        heat >= min_temperature,                            │
        coolant flowing)                                    │
                      ▼                                     │
                 ┌──────────┐                                │
                 │  WARMUP  │  warmupTicks: 200 default     │
                 └────┬─────┘  (config: distillatingWarmupTicks)
       (warmup timer expires)                               │
                      ▼                                     │
                 ┌──────────┐                                │
                 │ RUNNING  │  snapshotVolume locked,       │
                 └────┬─────┘  target = snapshot * pct/100   │
                      │                                     │
       (produced >= target)                                 │
                      └─────────────────────────────────────┘
```

`PAUSED` — не отдельное состояние, а ситуация в `RUNNING`, когда тик не
может продвинуться: температура ниже `min_temperature`, нет протока
хладагента, или внутренний бак результата полон. Прогресс и блокировка
бака сохраняются — следующий тик снова проверка условий. Это сделано
сознательно: отдельное состояние потребовало бы персистить флаг и
усложнило бы NBT-схему без выигрыша (всё равно при паузе нужно
сохранить ровно тот же набор полей).

`WARMUP` нужен, чтобы игрок мог долить жидкость в бак перед стартом:
любое изменение объёма в баке сбрасывает счётчик обратно на полное
значение. После входа в `RUNNING` долив блокируется миксином.

### Снапшот-арифметика

```text
snapshotVolume = tankVolume на момент входа в RUNNING
targetVolume   = snapshotVolume * result_percent / 100
residueVol     = snapshotVolume - targetVolume
```

Пример: `snapshotVolume = 1000`, `result_percent = 41` →
`targetVolume = 410`, `residueVol = 590`. В конце `RUNNING` бак
осушается полностью и заливается `590 mB residue` — независимо от того,
что там ещё оставалось. Долив сверх снапшота в `RUNNING` невозможен:
миксин на `FluidTankBlockEntity.handlerForCapability` подменяет
возвращаемый `IFluidHandler` на drain-only обёртку. Это UX-уровень
блокировки; учётный уровень (просто снапшот totalVolume) — это всё, что
реально нужно для корректной математики.

Тик обработки идёт по простой формуле дробного потока:
`progress += rate; int whole = (int) progress; progress -= whole;` — затем
сливаем `whole` mB из бака и столько же кладём во внутренний бак
результата ёмкостью `4000 mB`. При `rate = 0.2` это 1 mB раз в 5 тиков,
410 mB за 2050 тиков.

### Доставка дистиллята в result-face

`CondenserCoilBlockEntity.ejectThroughResultFace` пушит
`toInsert` в соседний блок через прямой `IFluidHandler.fill`, затем —
если сосед оказался Create-трубой — вызывает
`pushAlongPipeNetwork`, BFS-обход, который кладёт жидкость
напрямую в `IFluidHandler.BLOCK` каждой трубы по пути и в первый
найденный бак (output-tank). Лимит BFS — столько же труб, сколько
для входного детекта (≤3); за пределы труб обход не выходит.

**BFS вызывается всегда, когда сосед — pipe.** Первая реализация
имела early-return на `handler == null`: для трубы
`IFluidHandler.BLOCK` всегда `null` (жидкость в трубе живёт в
`PipeConnection.flow`, не в tank'е), и `pushAlongPipeNetwork`
никогда не запускался. Сейчас `ejectThroughResultFace` отдельно
проверяет `FluidPropagator.getPipe(level, neighborPos) != null` и
вызывает BFS для pipe-соседа в любом случае — независимо от того,
есть ли у него `IFluidHandler`. Это разделяет две вещи: «куда
положить жидкость в первом блоке» (через `handler.fill`, если
есть) и «пройти по цепочке до конечного бака» (через BFS).

**Почему BFS+`handler.fill`, а не давление.** В Create `addPressure`
работает только на гранях, где у behaviour'а есть PipeConnection.
Для соседней трубы на стороне coil'а такой PipeConnection создаётся
только когда `FluidPipeBlock.canConnectTo` вернёт true, а он
возвращает false если у соседа (`transport.canHaveFlowToward(...)`
== false). У coil'а result-face **намеренно** закрыт в
`canHaveFlowToward` (иначе cross-flow с водяной осью), значит
`addPressure` на neighbour-трубе — silent no-op. Попытки обойти
через открытие result-face ломают изоляцию водяного контура.

**Почему BFS сходится.** Каждая Create fluid_pipe экспортирует
`IFluidHandler.BLOCK` (на сторонах с открытым `PROPERTY_BY_DIRECTION`
— это, как минимум, обе торцевые стороны трубы вдоль её оси), а
`create:fluid_tank` экспортирует на всех 6 направлениях. `handler.fill`
принимает жидкость в любом случае; остаток (`remaining`) уменьшается
на каждом успешном fill'е и идёт дальше по BFS. Когда BFS доходит
до output-бака, `handler.fill` кладёт туда остаток дистиллята.

**Открытый конец (air):** если на пути BFS встречает воздух, обход
просто его пропускает и идёт по другим веткам. Если воздух прямо
перед coil'ом — `spawnOpenEndParticles` спавнит pour-частицы ещё до
BFS (в `ejectThroughResultFace`), жидкость «вытекает в воздух» как
из открытого торца трубы.

**T-стыки и ветвления:** если на пути есть разветвление, BFS идёт по
обоим направлениям и кладёт жидкость в первый IFluidHandler каждой
ветви. Это **намеренно** — «тупиковая» раскладка труб (одна ветка
от coil до output-бака) рекомендуется в дизайне дистиллятора.

**Trade-off.** BFS+fill не использует pipe-граф Create: жидкость
появляется во всех трубах по пути **в один тик** (а не постепенно
через давление). Это нормально для типового `rate = 0.2` дистилляции
(трубы не успевают наполниться), но если игрок поставит ёмкость
output меньше, чем суммарный объём труб по пути, дистилляция может
застрять на заполненных трубах. Для штатной структуры (1–3 трубы
по 500 mB, output-бак 1000+ mB) это не блокер.

**Производительность:** для типичной структуры (3 трубы + бак) это
3–4 `handler.fill`'а в тик — незначительно. Create pipe-граф в этом
процессе не задействован, никакой синхронизации с соседними
трубами.

### Конфигурация push'а — отменена

Ключ `distillatingOutputPressure` (давление на result-стороне) больше
не существует: давления на result-сети нет, жидкость доставляется
через прямой `IFluidHandler.fill`. Если в будущем понадобится
конфигурируемая величина (например, лимит BFS), ключ можно вернуть.

### Детект input-бака — BFS по трубам

`DistillatingStructure.walkOneDirection` ищет `create:fluid_tank` от
змеевика по паровой оси. Это **BFS** по Create-трубам через
`FluidPropagator.getPipeConnections` с лимитом `MAX_PIPE_BLOCKS = 3`
трубы между coil и баком (сам бак в лимит не входит — это цель обхода).

Лимит в 3 трубы выбран из соображений «структура дистиллятора компактная»:
более длинная цепочка труб уже не имеет физического смысла — игрок
вряд ли будет тянуть input-бак через 5+ труб от coil, и BFS-обход
должен отсекать такие «случайные совпадения» с соседними баками.

BFS корректно разворачивается на развилках и коленах:
`heatFace → pipe → pipe → pipe → T-junction → tank_below`. Раньше
линейный walk проходил 4 шага строго вдоль face и не находил бак, потому
что бак стоял в перпендикулярном направлении. С BFS — находится.

`traceWalk` тоже BFS — heartbeat-диагностика показывает развилки, повороты
и причину остановки (`stop=TANK` / `stop=non-pipe block` / `stop=budget exhausted`).

### Open-end при воздухе спереди

Если перед result-face воздух (то есть нет `IFluidHandler`),
`CondenserCoilBlockEntity.spawnOpenEndParticles` шлёт на сервере
`ServerLevel.sendParticles` с particle data из `FluidFX.getFluidParticle`
— pour-частицы из воздушного блока перед coil, как при вытекании жидкости
из открытого торца трубы. Количество частиц пропорционально объёму
(1 на ~10 mB, cap 8 за тик). Если перед result-face не-fluid блок (камень,
бедрок) — silent drop, без частиц: открытого торца там нет.

### Блокировка бака — два уровня

1. **Учётный** (обязательный, всегда работает). Снапшот `totalVolume` на
   входе в `RUNNING` — всё, что игрок долил сверх снапшота, в расчёт не
   идёт.
2. **UX (mixin)**. `mixin/FluidTankBlockEntityMixin` инжектится в
   `FluidTankBlockEntity.handlerForCapability()` (`@At("RETURN")`,
   `CallbackInfoReturnable<IFluidHandler>`). Если контроллер бака помечен
   как занятый, возвращаемый `IFluidHandler` подменяется на drain-only
   обёртку. На lock/unlock вызывается `invalidateCapabilities()` на баке.

Состояние блокировки (какие баки заблокированы какими змеевиками)
хранится в **обычном (не-mixin) helper-классе**
`condenser_coil/DistillatingTankLock` с `Map<GlobalPos, BlockPos>`. Это
продолжение проектного правила из `feedback_mixin_cross_target_access.md`
и `feedback_mixin_standard_not_loadable.md`: держать кросс-таргетное
состояние в Standard mixin-классе нельзя (класс просто не classloadable),
а держать его в helper-классе — единственный надёжный вариант.

Если mixin окажется хрупким и отвалится в рантайме — механика остаётся
корректной за счёт учётного уровня, просто без визуального запрета залива
жидкости в заблокированный бак.

### Детект протока хладагента

Читаем собственный `FluidTransportBehaviour`:

- для каждой из двух граней водяной оси берём `getConnection(face)`;
- проток есть, если у одной грани `flow.hasFlow() &&
  flow.get().complete && flow.get().inbound`, у другой —
  `flow.get().outbound`;
- `flow.get().fluid` должен быть в теге `#tfc_aeronautics:coolant`
  (сейчас там один `minecraft:water`).

Стоячая вода без насоса flow не создаёт — поэтому требование «не стоячая,
а текущая» обеспечивается самой логикой Create, без отдельной проверки
«двигается ли вода».

### Формат рецепта `tfc_aeronautics:distillating`

```json
{
  "type": "tfc_aeronautics:distillating",
  "input": { "id": "tfc:vodka" },
  "min_temperature": 60,
  "result": "tfc_aeronautics:ethanol",
  "residue": "tfc_aeronautics:stillage",
  "result_percent": 41,
  "rate": 0.2
}
```

| Поле | Тип | Семантика |
|------|-----|-----------|
| `input` | `Either<{ id }, { tag }>` | Что должно быть в баке. Тег — `TagKey<Fluid>`, собственный кодек. |
| `min_temperature` | int, °C | Нижняя граница; рецепт активен при `t >= min_temperature`, верхней границы нет. |
| `result` | `<fluid_id>` (строка) | Жидкость на выходной грани змеевика. Объём вычисляется, в JSON не пишется. |
| `residue` | `<fluid_id>` (строка) | Жидкость-остаток, заливается в бак по завершении. |
| `result_percent` | int 0..100 | `target = snapshot * result_percent / 100`. |
| `rate` | float mB/тик | Дробный поток, аккумулируется через `progress`. |

NeoForge'овский `SizedFluidIngredient.FLAT_CODEC` для `input` не подходит:
у него ключи `fluid`/`fluid_tag` и обязательный `amount`. Свой кодек —
`Codec.mapEither(BuiltInRegistries.FLUID.byNameCodec().fieldOf("id"),
TagKey.codec(Registries.FLUID).fieldOf("tag"))`.

Поиск рецепта — `RecipeManager.getAllRecipesFor(TYPE)` + фильтр по
`FluidStack` в баке (контейнера для `getRecipeFor` тут нет, контейнер —
это сам бак). Результат кэшируется на BE, инвалидируется при изменении
жидкости в баке.

### Конфигурация

| Ключ | Тип | Диапазон | Назначение |
|------|-----|----------|------------|
| `distillatingWarmupTicks` | int | 0…72000 | Длительность `WARMUP` (200 = 10 с при 20 тик/с). |

### JEI-категория

Дистилляция зарегистрирована в JEI через плагин
`ru.aeronautics.client.jei.DistillatingJeiPlugin` (`@JeiPlugin`). Категория
одна, отображает три слота жидкостей по горизонтали:

```text
[ input fluid ] → [ result fluid ] [ residue fluid ]
                       Temp: %1$d°C
```

Реализация:

- **Катализатор** — `condenser_coil` (item-форма блока). Игрок видит
  категорию в JEI при наведении на блок змеевика.
- **Слоты** — `builder.addSlot(INPUT, ...)` для жидкости-входа,
  два `OUTPUT` слота справа для `result` и `residue`. Объём каждого
  фиксированный — 1000 mB (один ведро-эквивалент) — для согласованного
  рендера; реальный объём вычисляется в BE по `result_percent`.
- **Тег-ветка input'а** — если рецепт использует `{"tag": "..."}`,
  слот вмещает **все** жидкости тега, JEI сам листает их по фокусу.
  Резолв — `level.registryAccess().lookupOrThrow(Registries.FLUID)
  .getTag(tag)`.
- **Температурный текст** — рендерится напрямую через
  `guiGraphics.drawString(font, Component.literal(recipe.minTemperature() + "°C"), ...)`
  с ручным центрированием в рамке `TEMP_FRAME_*`. Не через JEI-widget —
  документ рассчитан на произвольный layout, а температура прибита к
  фиксированной позиции внутри рамки.

Зависимость `compileOnly files('libs/jei-1.21.1-neoforge-19.27.0.343.jar')`
в `build.gradle` (рядом с TFC/Create). Если JEI отсутствует в модпаке,
плагин просто не загружается — никаких крашей при старте.

Локализация — два ключа в `en_us.json` / `ru_ru.json`:

| Ключ | en_us | ru_ru |
|------|-------|-------|
| `jei.tfc_aeronautics.distillating` | `Distillation` | `Дистилляция` |

(Температурный текст рисуется литералом в Java и локализации не подлежит — отдельного ключа нет.)

### Что НЕ сделано в этой итерации

- **Ponder-сцена** — `.nbt`-схематику нельзя собрать без запуска игры, а
  запуск игры запрещён правилами репозитория (см. CLAUDE.md).
- **Готовые рецепты и сами жидкости** (`ethanol`, `stillage` и т.п.) —
  формат и загрузчик рецептов работают, но чтобы проверить механику в
  Prism-лаунчере, нужен отдельный шаг с одной жидкостью и одним
  рецептом. Без этого блок ставится, но дистилляция не запускается.

### Связь с шиной нагрева

Змеевик — второй потребитель `HeatDealer.REGISTRY` после
`BasinBlockEntityMixin` и парового котла. Это сознательное решение:
дистилляция могла бы иметь собственную интеграцию с TFC-источниками
тепла, но тогда при добавлении нового нагревателя пришлось бы
дописывать его сразу в трёх местах. Через шину достаточно одной строки
`HeatDealer.REGISTRY.register(...)` — и блок сразу работает и с басином, и
с паровым котлом, и со змеевиком.

Точка подключения змеевика — `CondenserCoilBlockEntity#readHeatSourceTemperature`,
резолв позиции нагревателя — `DistillatingStructure`. Шина подробнее — в
[разделе 16](#16-нагревательные-элементы-heat-dealers); статус-таблица
консьюмеров — в [`plans/update-heaters.md`](../plans/update-heaters.md).

---

## 35. Тег `tfc_aeronautics:iron_sheet`

Datapack-тег в нашем namespace (`src/main/resources/data/tfc_aeronautics/tags/item/iron_sheet.json`),
покрывающий «любой валидный железный / стальной листовой материал» в
TFC-сборке. Состав — 3 item-id по алфавиту:

- `create:iron_sheet` — железный лист Create (оригинальный Create-ингредиент)
- `tfc:metal/sheet/wrought_iron` — кованое железо TFC (базовый TFC sheet,
  производится через anvil из `c:double_ingots/wrought_iron`)
- `tfc_aeronautics:metal/tight_sheet/steel` — аэронавтический стальной
  лист (100 мБ vs 200 мБ у обычного `tfc:metal/sheet/steel`; tier 4 steel
  через anvil или pressing `data/tfc_aeronautics/recipe/pressing/tight_sheet_steel.json`)

### Зачем

До этого тега многие recipe-override'ы существовали в виде **пары**:
source-mod iron-вариант (`data/create/...` с `tfc:metal/sheet/wrought_iron`)
плюс наш steel-вариант (`data/tfc_aeronautics/...` с `tight_sheet/steel`).
Одна машина — два файла, ручная синхронизация при любом изменении.
Тег склеивает такую пару в один файл в namespace источника, ссылаясь
на тег как на «любой валидный железный / стальной лист». Заодно даёт
игроку выбор из 3 вариантов вместо 2.

### Где применён

Используется в 5 override-рецептах (3 merge'а + 2 single-file swap,
подробности — в [§19](#19-простые-замены-рецептов-recipe-overrides)):

- `data/create/recipe/crafting/kinetics/propeller.json` (merged)
- `data/create/recipe/crafting/kinetics/item_vault.json` (merged)
- `data/create/recipe/crafting/logistics/packager.json` (merged)
- `data/create/recipe/crafting/logistics/item_hatch.json`
- `data/aeronautics/recipe/adjustable_burner.json`

Параллельные `*_steel_tight.json` / `steel_propeller.json` файлы в
`data/tfc_aeronautics/recipe/...` удалены.

### Где НЕ применять

- **TFC-наковальня (`tfc:anvil`) и `tfc:welding`** — tier-логика TFC
  требует конкретного металла в ингедиенте (`c:ingots/<metal>` /
  `tfc:metal/<form>/<metal>`). Тег размывает tier-инвариант и ломает
  кузнечную механику. Соответствующие anvil/welding-рецепты
  (`bracket_*.json`, `copper_valve_handle.json`, `brass_hand.json`,
  `industrial_iron_block_*.json`, `mechanical_plough/*.json`) продолжают
  использовать per-metal теги.
- **`tfc:heating` рецепты** — `result_fluid` хардкоден по metal-id
  (`tfc:metal/cast_iron` / `tfc:metal/steel` и т.п.), замена входа на
  тег даст другой расплав. `data/tfc_aeronautics/recipe/heating/steel_tight_sheet.json`
  остаётся с прямым `tfc_aeronautics:metal/tight_sheet/steel` входом.
- **Production-рецепты листов** (`pressing/tight_sheet_*.json`) —
  input = `c:ingots/<metal>`, output = tight_sheet, тег здесь не нужен.
- **Медные / латунные листы** (`tight_sheet/copper`,
  `tfc:metal/sheet/brass`) — не входят в семантику «железо / сталь»,
  остаются per-metal.

### Осознанный trade-off

`tfc_aeronautics:metal/tight_sheet/wrought_iron` (tight_sheet из кованого
железа, отдельная позиция в нашей регистрации) в тег **не входит** по
спеке пользователя. После merge `propeller.json` теряет возможность
быть собранным именно из tight_sheet/wrought_iron, но получает 3 других
варианта (`create:iron_sheet`, `tfc:metal/sheet/wrought_iron`,
`tight_sheet/steel`). Список рецептов с этим trade-off — см. §19.

### Связь

- [§6 «Тонкие листы (Tight sheet)》](#6-тонкие-листы-tight-sheet) — что
  такое `tfc_aeronautics:metal/tight_sheet/<metal>` и как производится
- [§19 «Простые замены рецептов (Recipe overrides)》](#19-простые-замены-рецептов-recipe-overrides)
  — список конкретных применений тега в override-рецептах
- `plans/recipe-overrides.md` — детальный changelog каждого merge'а

---

## 36. TFC Crucible: интеграция с belt / fluid_pipe / funnel / heat

`TFC Crucible` (`tfc:crucible`) — блок TFC для плавки металла с 10 слотами: `SLOT_INPUT_START..SLOT_INPUT_END` (0..8, INPUT — руда/металл) и `SLOT_OUTPUT` (9, молд/извлечение). Внутри — fluid-танк на `FluidAlloy` (ёмкость из `TFCConfig.SERVER.crucibleCapacity`, по умолчанию 4000 мБ).

По умолчанию TFC регистрирует `ITEM_HANDLER` / `FLUID_HANDLER` capability по сторонам **только при `crucibleEnableAutomation=true`**. Без этого флага блок «глухой» — никакая внешняя автоматизация не работает. Mixin в конструктор BE убирает эту зависимость: пять интеграций с Create работают независимо от TFC config.

### Что включается

| # | Интеграция | Как работает | Сторона |
|---|---|---|---|
| 1 | Drop предмета сверху → INPUT (0–8) | `serverTick` TAIL-mixin дёргает `Helpers.gatherAndConsumeItems(level, AABB(над тиглём), inventory, 0, 8)` — vanilla `ItemEntity.tick()` сам в инвентарь не вставляется (только merge с другими ItemEntity), поэтому нужен явный pickup. AABB — `0.125..0.875` × `1.0..1.5` × `0.125..0.875` относительно `pos`. То же, что делает TFC barrel (`BarrelBlockEntity.serverTick:175`) | сверху, в момент `serverTick` |
| 2 | Belt сбоку, направленный в crucible → INPUT (0–8) | `BeltInventory.resolveEnding` возвращает `INSERT` если target имеет `ITEM_HANDLER` на `movementFacing` (через наш `@Inject RETURN + cancellable`). Дальше `@Redirect BlockEntityBehaviour.get` возвращает `CapabilityDirectBeltInputBehaviour` wrapper, который делает `getCapability(ITEM_HANDLER, side).insertItem(...)`. Crucible не `SmartBlockEntity` — без этого mixin'а `BeltInventory.tick` шёл бы в `BLOCKED` ветку (см. `BeltInventory.resolveEnding:330`) | `Direction.Plane.HORIZONTAL` (insert) |
| 3 | Fluid pipe подключается | `FluidPropagator.hasFluidCapability` → `getCapability(FLUID_HANDLER, side)` → `PartialFluidHandler.insertOnly` (UP) / `Function.identity()` (HORIZONTAL, bidirectional — позволяет лить сбоку и сливать в формы) | UP / HORIZONTAL |
| 4 | Andesite funnel сбоку → извлекает из OUTPUT (9) | `InvManipulationBehaviour.extract()` → `IItemHandler.extractItem(slot, …)` на стороне BlockFace = `getFunnelFacing(state).getOpposite()`. Наш handler на HORIZONTAL разрешает `extract(9)` | `Direction.Plane.HORIZONTAL` (extract) |
| 5 | HeatDealer-блоки под тиглём → греют | TFC firepit/charcoal forge/firebox/stove/grill/pot (последние два — `extends AbstractFirepitBlockEntity`, line 31/45) уже вызывают `HeatCapability.provideHeatTo(level, pos.above(), DOWN, X.temperature)`. Наш `HeaterBlockEntity.java:209` — то же. Crucible уже зарегистрирован как `IHeatConsumer` на DOWN через `BlockCapabilities.java:54` | `Direction.DOWN` (consume) |

### Реализация

Один файл — `src/main/java/ru/tfc_aeronautics/mixin/CrucibleBlockEntityMixin.java` — два `@Inject`:

1. **TAIL на конструктор BE** — выставляет `SidedHandler`-ы сторон. `sidedInventory` объявлен в родителе `InventoryBlockEntity` (`protected final`), а `@Shadow` ищет только в target-классе, поэтому родительское поле достаём через `Field` reflection-handle, пойманный в static-init.
2. **TAIL на `serverTick`** — `Helpers.gatherAndConsumeItems(level, AABB, inventory, 0, 8)` подбирает `ItemEntity` сверху.

```java
@Mixin(CrucibleBlockEntity.class)
public abstract class CrucibleBlockEntityMixin {
    private static final Field CRUCIBLE_SIDED_INVENTORY_FIELD; // InventoryBlockEntity.sidedInventory

    static {
        try {
            CRUCIBLE_SIDED_INVENTORY_FIELD = InventoryBlockEntity.class.getDeclaredField("sidedInventory");
            CRUCIBLE_SIDED_INVENTORY_FIELD.setAccessible(true);
        } catch (NoSuchFieldException e) {
            throw new IllegalStateException("...", e);
        }
    }

    @Shadow public SidedHandler<IFluidHandler> sidedFluidInventory;

    @Inject(method = "<init>(...Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)V", at = @At("TAIL"))
    private void aeronautics$ensureAutomationSidedAccess(BlockPos pos, BlockState state, CallbackInfo ci) throws IllegalAccessException {
        CrucibleBlockEntity self = (CrucibleBlockEntity) (Object) this;
        IItemHandlerModifiable inv = self.getInventory();
        SidedHandler<IItemHandlerModifiable> sidedItem =
            (SidedHandler<IItemHandlerModifiable>) CRUCIBLE_SIDED_INVENTORY_FIELD.get(self);

        sidedItem
            .on(new PartialItemHandler(inv).insert(0,1,2,3,4,5,6,7,8), Direction.UP)
            .on(new PartialItemHandler(inv)
                    .insert(0,1,2,3,4,5,6,7,8)
                    .extract(CrucibleBlockEntity.SLOT_OUTPUT),
                Direction.Plane.HORIZONTAL);

        this.sidedFluidInventory
            .on(PartialFluidHandler::insertOnly, Direction.UP)
            .on(Function.identity(), Direction.Plane.HORIZONTAL);
    }

    @Inject(
        method = "serverTick(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/dries007/tfc/common/blockentities/CrucibleBlockEntity;)V",
        at = @At("TAIL")
    )
    private static void aeronautics$pickupDroppedItems(Level level, BlockPos pos, BlockState state, CrucibleBlockEntity crucible) {
        AABB bounds = new AABB(0.125, 1.0, 0.125, 0.875, 1.5, 0.875).move(pos);
        Helpers.gatherAndConsumeItems(level, bounds, crucible.getInventory(),
            CrucibleBlockEntity.SLOT_INPUT_START, CrucibleBlockEntity.SLOT_INPUT_END);
    }
}
```

`@Inject` в `TAIL` — после `super(...)` TFC-конструктора. Поля `sidedInventory` (в родителе `InventoryBlockEntity`) и `sidedFluidInventory` (в `CrucibleBlockEntity`) уже инициализированы к этому моменту; мы только мутируем их через `SidedHandler.on(...)`.

### Почему belt → crucible требует ещё один mixin (BeltInventory)

TFC Crucible — **не `SmartBlockEntity`** (это TFC'шный `TickableInventoryBlockEntity` → `InventoryBlockEntity` → vanilla `BlockEntity`). Create belt по умолчанию вставляет предметы только в `SmartBlockEntity`, у которого зарегистрирован `DirectBeltInputBehaviour` (`BeltInventory.resolveEnding:330`):

```java
DirectBeltInputBehaviour inputBehaviour =
    BlockEntityBehaviour.get(world, nextPosition, DirectBeltInputBehaviour.TYPE);
if (inputBehaviour != null) return Ending.INSERT;
if (BlockHelper.hasBlockSolidSide(...)) return Ending.BLOCKED;
return Ending.EJECT;
```

`BlockEntityBehaviour.get(be, type)` (`BlockEntityBehaviour.java:111`) возвращает `null` для non-SmartBlockEntity. Crucible — solid-блок, поэтому belt видит `BLOCKED` — items стоят на ленте, никогда не вставляются.

Решение — capability-bridge в `src/main/java/ru/tfc_aeronautics/mixin/BeltInventoryCrucibleMixin.java`:

1. **`@Inject resolveEnding` (RETURN + cancellable)**: если default вернул `BLOCKED`/`EJECT`, проверяем `getCapability(ITEM_HANDLER, movementFacing)` на target; если есть — возвращаем `INSERT`.
2. **`@Redirect tick → BlockEntityBehaviour.get`**: если оригинал вернул `null`, а type == `DirectBeltInputBehaviour.TYPE` — возвращаем `CapabilityDirectBeltInputBehaviour` (subclass), который делает `ItemHandlerHelper.insertItemStacked(handler, stack, simulate)`.
3. Wrapper наследует `DirectBeltInputBehaviour` с `super((SmartBlockEntity) null)` — parent constructor не NPE на null, а `tryInsert` (private field) перезаписывается через public `setInsertionHandler(...)`.
4. `Ending.INSERT` (private enum) достаём через `Class.forName("BeltInventory$Ending").getField("INSERT").get(null)` — кешируется в static-init.

### Почему именно mixin, а не `RegisterCapabilitiesEvent`

`RegisterCapabilitiesEvent.registerBlockEntity(cap, type, function)` в NeoForge 21.x хранит **одну** функцию на `(capability, BE-type)`. Повторный вызов перезапишет TFC-овский handler — но порядок mod-load'а не гарантирован, и может оказаться, что TFC перезапишет наш (или наоборот). Mixin мутирует поле BE напрямую — это работает независимо от порядка регистрации capability.

К тому же TFC уже регистрирует callback
`event.registerBlockEntity(ITEM_HANDLER, TFCBlockEntities.CRUCIBLE.get(), InventoryBlockEntity::getSidedInventory)`
(`BlockCapabilities.java:51`), который читает `sidedInventory.get(side)` на каждый capability lookup. После нашего `@Inject` обновлённый `SidedHandler` будет автоматически отдаваться — никакой собственной регистрации capability не нужно.

### Что НЕ делается

- **Не заменяем TFC config-флаг.** `crucibleEnableAutomation` остаётся в силе — мы только гарантируем, что сторона-логика в нашем коде настроена идентично `crucibleEnableAutomation=true` независимо от значения флага.
- **Не добавляем собственную IHeatConsumer.** Crucible уже registered как HEAT consumer на DOWN в TFC.
- **Не добавляем HeatDealer-регистрацию для crucible.** Crucible нагревает **другие** блоки (boiler/basin через наш `HeatDealers::boilerAdapter`), но это вне scope — задача про «нагревается снизу», а не «нагревает сверху».
- **Не трогаем TFC `BlastFurnaceBlockEntity`.** Он тоже вызывает `provideHeatTo`, но в сторону `pos.below(), UP` — это для нагрева того, что **под** ним (например TFC fire-grate). К crucible не относится.

### Краевые случаи

| Случай | Поведение |
|---|---|
| `crucibleEnableAutomation=true` (TFC default) | TFC уже выставил те же параметры в `SidedHandler` (включая `insert(SLOT_OUTPUT)` для HORIZONTAL); наш `.on(insert(0..8))` **перезаписывает** HORIZONTAL — это и есть главная цель mixin'а (TFC default для HORIZONTAL был «вставить молд в OUTPUT» — бесполезно для belt) |
| `crucibleEnableAutomation=false` | TFC оставил `SidedHandler` пустым (`.get(side)` → null); наш `.on(...)` заполняет |
| Другой мод тоже патчит `CrucibleBlockEntity.<init>` через TAIL-mixin | Mixin'ы выполняются в порядке mod-load'а; «последний побеждает». Наш результат — наиболее полный (UP+HORIZONTAL+fluid), так что если другой мод перезапишет — функциональность belt/funnel сломается |
| TFC обновит `SLOT_OUTPUT` константу или сигнатуру `sidedInventory`/`sidedFluidInventory` | CompileJava поймает — descriptor `@Inject` exact-match |
| ItemEntity не подобрался за один тик | TFC `gatherAndConsumeItems` берёт items `Integer.MAX_VALUE`, и pickup вызывается каждый tick — пропусков быть не должно |
| Игрок ставит Create blaze burner под crucible | **Не нагреет** — blaze burner греет только basin и boiler (см. `Create/.../BasinBlockEntity.java:795` / `BoilerHeater.REGISTRY`). Если в будущем понадобится — расширим `HeatDealer.REGISTRY` блоком с пересчётом через `HeatDealers::toHeatLevel` |
| Существующие (уже размещённые) crucible в мире | При load chunk'а BE реконструируется через конструктор → TAIL-inject срабатывает заново; новые стороны применяются автоматически, ломать/переустанавливать не нужно |

### Связь

- [§4 «Нагреватель (Heater)》](#4-нагреватель-heater) — наш `HeaterBlockEntity.java:209` греет блок выше через `HeatCapability.provideHeatTo`
- [§16 «Нагревательные элементы (Heat Dealers)》](#16-нагревательные-элементы-heat-dealers) — наш `HeatDealer.REGISTRY` (firepit/stove/stove_pot/grill/pot/heater) и мост к `BoilerHeater.REGISTRY`
- `code_references/TerraFirmaCraft/src/main/java/net/dries007/tfc/common/blockentities/CrucibleBlockEntity.java` — целевой класс mixin
- `code_references/Create/.../DirectBeltInputBehaviour.java:72` — стандартный belt-deposit через capability
- `code_references/Create/.../FluidPropagator.java:202` — pipe-side capability lookup
- `code_references/Create/.../InvManipulationBehaviour.java:65` — funnel-side extraction

## 37. Шины offroad из резины (Rubber Tires)

Шины offroad-сабпроекта (`offroad:small_tire`, `offroad:tire`, `offroad:large_tire`,
`offroad:monstrous_tire`) — тир-система колёс для транспорта в TFC-мире. По умолчанию в
датапаке offroad (внутри `create-aeronautics-bundled-1.21.1-1.3.2.jar` → `META-INF/jarjar/dev.ryanhcode.offroad.offroad-neoforge-1.21.1-1.3.2.jar`)
они крафтятся из `minecraft:dried_kelp` / `dried_kelp_block` / `create:belt_connector` +
`create:shaft` — ингредиенты, не имеющие естественного источника в TFC (kelp-блоки требуют
морских биомов, нестандартных для TFC; belt_connector — Create-only).

Замена: 4 новых рецепта в `src/main/resources/data/tfc_aeronautics/recipe/crafting/...`
**+** 4 записи в `BANNED_RECIPES` (`src/main/java/ru/tfc_aeronautics/recipe/RecipeRemoval.java`)
для `offroad:{small_tire,tire,large_tire,monstrous_tire}` (**ветка 2** скилла `recipe-override`
— recipe-id в нашем namespace + бан upstream-рецепта).

**Почему не ветка 1 (sub-recipe override).** Первая попытка — `data/offroad/recipe/<name>.json`
с тем же путём, что у upstream — не сработала. Bundled sub-jar offroad имеет приоритет
в datapack-merge над нашим модом (несмотря на более позднюю загрузку `tfc_aeronautics`):
recipe count остался 9236 (как без наших файлов), наши файлы были silently проигнорированы.
Подтверждено: `unzip -l META-INF/jarjar/dev.ryanhcode.offroad.offroad-neoforge-1.21.1-1.3.2.jar`
показывает наличие `data/offroad/recipe/{small_tire,tire,large_tire,monstrous_tire,borehead_bearing,rockcutting_wheel,wheel_mount}.json`
с kelp/belt-ингредиентами — наш файл по тому же пути проигрывает merge.

| Рецепт | Тип | Pattern | Ингредиенты | Выход | recipe-id |
|--------|-----|---------|-------------|-------|-----------|
| `small_tire` | `minecraft:crafting_shapeless` | — | `tfc_aeronautics:rubber` + `create:shaft` | 1 | `tfc_aeronautics:crafting/small_tire` |
| `tire` | `minecraft:crafting_shaped` | `[ " R ", "RSR", " R " ]` | `R` = `tfc_aeronautics:rubber`, `S` = `create:shaft` | 1 | `tfc_aeronautics:crafting/tire` |
| `large_tire` | `minecraft:crafting_shaped` | `[ "RRR", "RSR", "RRR" ]` | `R` = `tfc_aeronautics:rubber`, `S` = `create:shaft` | 1 | `tfc_aeronautics:crafting/large_tire` |
| `monstrous_tire` | `minecraft:crafting_shaped` | `[ "RRR", "RTR", "RRR" ]` | `R` = `tfc_aeronautics:rubber`, `T` = `offroad:large_tire` | 1 | `tfc_aeronautics:crafting/monstrous_tire` |

### Мотивация

- **`tfc_aeronautics:rubber`** — наша резина (`src/main/java/ru/tfc_aeronautics/rubber/RubberRegistration.java:20`),
  получаемая через `data/tfc_aeronautics/recipe/mixing/rubber.json` (latex_clump + charcoal +
  10 мБ vinegar через `create:mixing`). В TFC-мире естественный резиновый ингредиент; уже
  использован в `hose_pulley.json`.
- **`create:shaft`** — базовый вал Create (получается через `data/tfc_aeronautics/recipe/heating/composite_shaft.json`:
  heat `tfc_aeronautics:composite` при 300°C → 1× `create:shaft`).
- **Тир-система**: small → tire → large_tire → monstrous_tire; monstrous_tire строится вокруг
  large_tire (как слоёный пирог — нужны обе предыдущие стадии). Это первый recipe-make
  контур offroad, явно завязанный на собственный upgrade-tree.
- **`offroad:large_tire` в центре `monstrous_tire`** — структурно отличается от upstream-креста
  `[" K ","KSK"," K "]`, но recipe-id другой (`tfc_aeronautics:crafting/monstrous_tire`),
  поэтому **ветка 2** с `BANNED_RECIPES` — единственный путь. Аналогично `large_tire.json`
  (cross → filled).
- **Смена recipe-id не ломает advancement'ы offroad**: upstream-advancement
  `data/offroad/advancement/recipes/misc/small_tire.json` (и аналоги для tire/large_tire/monstrous_tire)
  триггерится на `inventory_changed` (предмет в инвентаре), не на recipe-id — recipe-id
  может быть любым, achievement засчитывается по наличию `offroad:small_tire` в инвентаре.

### Файлы

- `src/main/resources/data/tfc_aeronautics/recipe/crafting/small_tire.json`
- `src/main/resources/data/tfc_aeronautics/recipe/crafting/tire.json`
- `src/main/resources/data/tfc_aeronautics/recipe/crafting/large_tire.json`
- `src/main/resources/data/tfc_aeronautics/recipe/crafting/monstrous_tire.json`
- `src/main/java/ru/tfc_aeronautics/recipe/RecipeRemoval.java` — 4 новые записи в `BANNED_RECIPES`
  (`offroad:{small_tire,tire,large_tire,monstrous_tire}`)

### Конвенции

- `show_notification: false` (конвенция override-рецептов, memory `feedback_show_notification_false.md`)
- пустые слоты в pattern — пробел `" "`, не `.` (1.21.1 `ShapedRecipePattern` валит JSON с
  `JsonSyntaxException` на не-пробельном символе вне `key`; прецеденты `goggles.json` /
  `rope_pulley.json` / `mechanical_piston.json`)
- `category: "misc"` (как в `hose_pulley.json` и upstream offroad recipes)
- заглавные однобуквенные ключи `R` / `S` / `T` — регистрозависимые, не пересекаются между рецептами
- `BANNED_RECIPES` — прецеденты: `simulated:iron_handle` (RecipeRemoval.java:103),
  `simulated:spring` (RecipeRemoval.java:105) — также были заменены через ветку 2

### Связь

- `plans/recipe-overrides.md` `## Новые рецепты` — записи о 4 файлах с подробной мотивацией
- `data/create/recipe/crafting/kinetics/hose_pulley.json` — прецедент sub-recipe override
  с `tfc_aeronautics:rubber` в ингредиентах (тот же `R` ключ)
- `data/create/recipe/crafting/kinetics/rope_pulley.json` — прецедент shaped 3×3 с
  центральным ключом-валом (структурно аналогично `tire.json` / `large_tire.json`)
- `code_references/Simulated-Project/offroad/.../index/OffroadItems.java` — регистрация
  `TireItem` с компонентом `TireLike.{SMALL,TIRE,LARGE,MONSTROUS}_TIRE`

---

## 38. TFC-сундуки как хранилища конструкций Create (Mounted Storage)

Create 6.x умеет превращать блоки, поставленные на конструкцию (contraption), в
**хранилища** — API `com.simibubi.create.api.contraption.storage.item` («Mounted Storage»).
Ванильный сундук на конструкции: пила/харвестер/воронка складывают в него добычу, ПКМ
открывает GUI, при разборке конструкции содержимое возвращается в сундук. TFC-сундуки
(`tfc:wood/chest/*`, `tfc:wood/trapped_chest/*` — 40 блоков) в этом списке отсутствовали:
на конструкции они были обычными блоками и ничего не собирали.

Реализовано **одним датапак-файлом**, Java-код не потребовался:

`src/main/resources/data/create/tags/block/chest_mounted_storage.json`

```json
{ "replace": false, "values": [ "tfc:wood/chest/acacia", ... 40 id ... ] }
```

Список id — из тега TFC `c:chests/wooden`
(`code_references/TerraFirmaCraft/src/generated/resources/data/c/tags/block/chests/wooden.json`).

### Почему этого достаточно

Точка расширения Create — **тег**, а не Java-регистрация:

- `MountedItemStorageType.REGISTRY` — `SimpleRegistry<Block, MountedItemStorageType<?>>`
  (`api/contraption/storage/item/MountedItemStorageType.java`) с tag-провайдером
  `TagProviderImpl` (`holder.is(tag)`). Прямая регистрация важнее провайдеров; далее по
  приоритету — теги; последним идёт fallback (`MountedItemStorageFallbackProvider`),
  которому нужен capability ровно класса `ItemStackHandler` (у TFC-сундука это
  `InventoryWrapper`, поэтому fallback не подошёл бы).
- `AllMountedStorageTypes.CHEST` = `ChestMountedStorageType`
  (`api/contraption/storage/item/chest/ChestMountedStorageType.java`) — привязан к тегу
  `create:chest_mounted_storage` (в Create туда входят `minecraft:chest` и
  `minecraft:trapped_chest`).
- `ChestMountedStorageType#getHandler`: `be instanceof Container ? new InvWrapper(container)`.
  `TFCChestBlock extends ChestBlock`, `TFCChestBlockEntity extends ChestBlockEntity` →
  `Container` ✓ → 18 слотов (9×2) на каждый сундук; половины двойного сундука —
  отдельные хранилища, как и у ванильного сундука.
- `ChestMountedStorage#unmount`: проверка `be instanceof Container && getSlots() ==
  container.getContainerSize()` (18 == 18 ✓) → `ItemHelper.copyContents` возвращает
  предметы в сундук в мире.
- `ChestMountedStorage#getHandlerForMenu` читает `ChestBlock.TYPE` / `ChestBlock.FACING` —
  у TFC-сундука эти свойства есть (наследование от `ChestBlock`), поэтому два соседних
  TFC-сундука на конструкции дают объединённое GUI 9×4. Склейку половин в одну
  конструкцию Create делает сам: `Contraption` (~стр. 355) берёт блоки с
  `state.hasProperty(ChestBlock.TYPE)`.

Куда сливаются предметы: `MovementBehaviour#collectOrDropItem` (пила, харвестер, роллер)
и `FunnelMovementBehaviour#succ` (воронка) вставляют их в общий плоский инвентарь
`contraption.getStorage().getAllItems()`, а `MountedItemStorageWrapper` раскладывает по
конкретным хранилищам. Это общий путь и для ванильных сундуков, поэтому TFC-сундуки
подхватят его автоматически. За сборку отвечает и общий конфиг Create
`kinetics.moveItemsToStorage` (по умолчанию `true`).

Датапак-файл лежит в нашем паке по пути `data/create/tags/block/...`; загрузчик тегов
объединяет файлы одного id тега из разных паков, а у Create свой файл без
`"replace": true` — ванильные сундуки остаются рабочими. Это тот же приём, что уже
применён в проекте (`data/minecraft/tags/block/needs_stone_tool.json`,
`data/c/tags/item/sheets/brass.json`, `data/create/recipe/**`).

### Ограничения (осознанно оставлены)

- **Лимит размера предмета TFC не учитывается.** `TFCChestBlockEntity#isValid`
  (`size ≤ TFCConfig.chestMaximumItemSize`, по умолчанию `LARGE`) проверяется в мировом
  GUI сундука, но не в generic-GUI Create: кирку или наковальню можно положить в
  движущийся сундук, и при разборке `copyContents` запишет их через `setStackInSlot` без
  валидации. Так же ведёт себя и ванильный сундук на конструкции. Исправление требует
  собственного `MountedItemStorageType` (регистрация типа в `create:mounted_item_storage_type`
  через `RegisterEvent` + `MountedItemStorageType.REGISTRY.register(block, type)` для 40
  блоков) — отдельная задача.
- **Песты и отложенный лут TFC** (`PestContainer`, `unpackLootTable`) на конструкции не
  работают — так же, как у ванильного сундука.
- **Ящики (`tfc:wood/crate/*`) и бочки (`tfc:wood/barrel/*`)** не подключены: у crate
  capability отдаёт `InventoryItemHandler` (36 слотов) — подошло бы через
  `create:simple_mounted_storage`, но `isItemValid` при возврате не соблюдается; у
  barrel 3 слота + жидкость — не подходит под generic-GUI Create (нужно кратное 9 слотов).
- **Сундук на конструкции рисуется как обычный блок** (без анимации крышки) — поведение
  Create, не TFC.

### Файлы

- `src/main/resources/data/create/tags/block/chest_mounted_storage.json` — единственное
  изменение (40 id)
- `plans/tfc-chest-mounted-storage.md` — заметка по механике

### Связь

- `code_references/Create/src/main/java/com/simibubi/create/api/contraption/storage/item/` —
  API Mounted Storage
- `code_references/TerraFirmaCraft/src/main/java/net/dries007/tfc/common/blocks/wood/TFCChestBlock.java`
  и `.../blockentities/TFCChestBlockEntity.java` — блок и BE TFC-сундука

---

## 39. Чаша Create выполняет `tfc:barrel_instant` рецепты

Чаша Create (`create:basin`) умеет работать как TFC-бочка для рецептов типа
`tfc:barrel_instant`: положил в чашу предмет + нужную жидкость — на следующем
серверном тике предмет переработался, жидкость превратилась, результат лежит в
output-инвентаре чаши.

Механика нужна, потому что простые TFC-переработки (соль → солёная вода, известь →
известковая вода, земля + вода → грязь, запечатанная глина → глиняные шарики,
переработка оливок и рапса, чистка сети/банки/миски) иначе доступны только через
ванильную TFC-бочку. Отдельно это даёт `tfc_aeronautics:composite` — предмет,
которым в датапаке подменён `create:andesite_alloy` (см. §19).

### Точка подключения

Никаких mixin'ов: используется публичный API Create
`com.simibubi.create.api.event.BlockEntityBehaviourEvent`.

`BasinBarrelInstantCompat` (подписан на игровую шину NeoForge, GAME-bus по
умолчанию — как `depot/DepotCraftHandler`):

```java
@EventBusSubscriber(modid = TFCAeronautics.MOD_ID)
public final class BasinBarrelInstantCompat
{
    @SubscribeEvent
    public static void onBlockEntityBehaviour(BlockEntityBehaviourEvent event)
    {
        event.forType(AllBlockEntityTypes.BASIN.get(), be -> event.attach(new BasinBarrelInstantBehaviour(be)));
    }
}
```

Событие постится ровно один раз на экземпляр блок-энтити — при первой загрузке
NBT или, для только что поставленного блока, в `initialize()` первого тика
(`SmartBlockEntity:64-72`, `:110-120`). Поведение, добавленное через
`event.attach`, дальше живёт как обычное create-поведение: его тикают,
инициализируют и синхронизируют.

`BehaviourType` обязан быть **единственным** `static final` экземпляром: карта
поведений Create — `Reference2ObjectArrayMap`, ключи сравниваются по ссылке, а
`BehaviourType` не переопределяет `equals`.

### Что именно делает чаша

`BasinBarrelInstantBehaviour#tick()` (серверная часть):

1. **Гейт по оператору.** Если на 2 блока выше чаши стоит
   `BasinOperatingBlockEntity` (механический миксер или пресс) — чаша молчит.
   Create-машина вытягивает предметы из того же `inputInventory`, так что без
   этого гейта они бы дрались за один и тот же стак.
2. **Быстрый выход:** input-инвентарь пуст → выход.
3. **Снимок состояния** (9 слотов + содержимое бака). Если ничего не изменилось
   с прошлого тика — выход, рецепты не ищутся зря
   (`RecipeManager#getAllRecipesFor` делает `List.copyOf` на каждый вызов).
4. **Поиск совпадения** — перебор слотов × рецептов
   `level.getRecipeManager().getAllRecipesFor(TFCRecipeTypes.BARREL_INSTANT.get())`:
   * предмет: `recipe.getInputItem().ingredient().test(stack)` — **сырой**
     `Ingredient`, без проверки количества (`SizedIngredient#test` включает её,
     а `count` нам нужен отдельно для расчёта партий);
   * жидкость: `recipe.getInputFluid().ingredient().test(fluidStack)`;
   * рабочая жидкость ищется по **обоим** сегментам `inputTank`: у бака
     `enforceVariety`, поэтому нужная жидкость может лежать не в первом сегменте.
5. **Расчёт партий:**
   `batches = min(жидкость / inputFluid.amount(), предметы / inputItem.count())`.
6. **Подгонка под вместимость выхода.** `outputTank` вмещает максимум 1000 mB
   одной жидкости, `outputInventory` — 9×64. Поэтому multiplier подбирается
   перебором вниз: берётся первый вариант, для которого
   `basin.acceptOutputs(items, fluids, true)` вернул `true`. Если не влезает даже
   одна партия — ничего не делаем (ждём, пока игрок освободит output-зону).
7. **Выполнение:**
   * предметы списываются через
     `input.setStackInSlot(slot, live.copyWithCount(live.getCount() - count * itemCount))`
     — именно `setStackInSlot`, **не** `extractItem`: у `BasinInventory`
     `stackNonStackables = true`, и `SmartInventory#extractItem` зажимает
     количество до `maxStackSize`, тихо ломая расчёт партий;
   * жидкость сливается через
     `basin.inputTank.getCapability().drain(fluid.copyWithAmount(...), EXECUTE)`;
   * результат выдаётся через `basin.acceptOutputs(items, fluids, false)`;
   * звук — `Helpers.playSound(level, pos, recipe.getCompleteSound())` (TFC).
8. **Снимок** обновляется только если рецепт не нашёлся. Если рецепт выполнен —
   снимок не обновляется: содержимое изменилось, и на следующем тике проверка
   повторится. Это и даёт цепочки рецептов (`process_olives` → `clean_jute_net`).

### Отличия от TFC-бочки

| | TFC-бочка | Чаша Create |
|---|---|---|
| Соотношение предметов и жидкости | `moreItemsThanFluid`: жидкости должно быть не больше, чем предметов (1 соль на 125 mB воды — не сработает, нужно 8 солей на 1000 mB) | не требуется: 1 соли на ведро воды достаточно |
| Лишняя жидкость | уничтожается (`assembleOutputs` сливает весь бак и кладёт обратно только выход) | остаётся в чаше |
| Итог | 1 соль + ведро воды → **ничего не происходит**; 8 солей + ведро воды → ведро солёной воды | 1 соль + ведро воды → 125 mB солёной воды + 875 mB воды; следующая соль даст ещё 125 mB |
| Прогресс | у `barrel_sealed` есть таймер; `barrel_instant` — мгновенно | мгновенно, на следующем серверном тике |

Механику TFC мы **не** переиспользуем: `InstantBarrelRecipe#matches(BarrelInventory)`
и `BarrelRecipe#assembleOutputs(BarrelInventory)` не вызываются, интерфейс
`BarrelInventory` не реализуется. Данные рецепта (ингредиент, жидкость,
`ItemStackProvider` с модификаторами вида `tfc:empty_bowl`, звук) берутся из
самого TFC-объекта `InstantBarrelRecipe`.

### Какие рецепты работают

Все `tfc:barrel_instant` — 20 ванильных TFC + `tfc_aeronautics:barrel/dry_composite`:

| Рецепт | Вход | Выход |
|---|---|---|
| `salt_water` | вода 125 mB + `tfc:powder/salt` | `tfc:salt_water` 125 mB |
| `limewater` | вода 500 mB + `tfc:powder/lime` **или** `tfc:powder/flux` | `tfc:limewater` 500 mB |
| `clay_ball` | вода 100 mB + `tfc:hardened_clay` | 4 × `minecraft:clay_ball` |
| `mud/<soil>` × 8 | вода 250 mB + `tfc:dirt/<soil>` | `tfc:mud/<soil>` |
| `process_olives` / `process_canola` | `tfc:olive_oil_water` / `tfc:canola_oil_water` 250 mB + `tfc:jute_net` | 50 mB масла + `tfc:dirty_jute_net` |
| `clean_jute_net` | вода 100 mB + `tfc:dirty_jute_net` | `tfc:jute_net` |
| `clean_jar` | вода 100 mB + банка с консервами | пустая банка |
| `clean_bowl` | вода 100 mB + тарелка супа/салата | пустая тарелка |
| `tfc_aeronautics:barrel/dry_composite` | `tfc:limewater` 25 mB + `tfc_aeronautics:dry_composite` | `tfc_aeronautics:composite` |

Не поддерживается:

* **Охлаждающие рецепты** (`water_cooling`, `salt_water_cooling`,
  `olive_oil_cooling`, `canola_oil_cooling`) — у них ингредиент `tfc:heat`,
  они матчат любой горячий предмет. В чаше с каплей воды любой горячий предмет
  начал бы остывать на 5° за тик, что конфликтует с Create-heat и миксером.
  Фильтр — по типу ингредиента:
  `recipe.getInputItem().ingredient().getCustomIngredient() instanceof HeatIngredient`
  (ровно тот же предикат, что использует сам TFC в `JEIIntegration`).
* **`tfc:barrel_instant_fluid`** (`brine`, `milk_vinegar`) — жидкость + жидкость.
  Требует «подлить жидкость из контейнера в бак», такого входа у чаши нет.

### Ограничения

* **Спут Create в чашу не наливает.** `create:basin` не зарегистрирован в
  `AllBlockSpoutingBehaviours`, поэтому вода идёт ведром (ПКМ), трубой/депо по
  `Capabilities.FluidHandler.BLOCK` или воронкой.
* **Предмет ПКМ-вставить в чашу нельзя** — Create 6.0.11 этого не умеет
  (в `BasinBlock#useItemOn` только ведро/бутылка/губка). Предметы попадают в
  чашу ванильными путями: падение `ItemEntity` (`BasinBlock#updateEntityAfterFallOn`),
  воронка/хоппер/лента, рука Create.
* **Забрать предмет из чаши пустой рукой нельзя** — баг порта Create 6.0.11:
  `BasinBlock` не переопределяет `useWithoutItem`, поэтому ветка «пустая рука →
  вернуть предметы» из `useItemOn` мертва. Результат достаётся воронкой/лентой
  из output-инвентаря, жидкость — ведром.
* **Чаша вмещает максимум 1000 mB одной жидкости** (`enforceVariety` у
  `inputTank`/`outputTank`). Вторая жидкость кладётся во второй сегмент.
* **При `FACING != DOWN`** (гаечным ключом, если рядом лента) результат уходит в
  `spoutputBuffer` и выталкивается в ленту под чашей, а не в output-инвентарь —
  стандартное поведение Create.
* **Миксер/пресс над чашей блокирует переработку** (см. п. 1 алгоритма).
* **`neoforge:compound` в TFC-рецептах — это OR, а не AND**: `limewater`
  получается из извести **или** флюса, а не из обоих сразу.
* Рецепты `tfc:barrel_instant` видны в JEI только у TFC-бочки — под чашу JEI
  их не показывает. Отдельный JEI-плагин не делался.

### Файлы

- `src/main/java/ru/tfc_aeronautics/basin/BasinBarrelInstantBehaviour.java` — поведение
- `src/main/java/ru/tfc_aeronautics/basin/BasinBarrelInstantCompat.java` — подписка
- `plans/basin-barrel-instant.md` — план по механике

### Связь

- `code_references/TerraFirmaCraft/src/main/java/net/dries007/tfc/common/recipes/InstantBarrelRecipe.java`
  и `BarrelRecipe.java` — исходная семантика бочки
- `code_references/TerraFirmaCraft/src/main/java/net/dries007/tfc/common/blockentities/BarrelBlockEntity.java`
  — как бочка исполняет instant-рецепты (`needsInstantRecipeUpdate` → `assembleOutputs`)
- `code_references/Create/src/main/java/com/simibubi/create/content/processing/basin/BasinBlockEntity.java`
  — `acceptOutputs`, `inputTank`, `inputInventory`

---

## 40. Кок-сагыз (Kok-Saghyz) — культура

Мод добавляет в TFC Aeronautics **одноблочную культуру «Кок-сагыз»**
(*Taraxacum kok-saghyz*) — многолетний каучуконосный одуванчик с
каменистых предгорий Тянь-Шаня. Растёт на грядке, при сборе даёт **корни**
(не еда — сырьё для компоста, в реальности корни идут на каучук и инулин) и
**семена**. Отдельно сделана дикорастущая форма и страница в гайде TFC.

**Подробный разбор — в tmp_docs/kok_sagyz_crop.md**:
таблица реальных агрономических значений по контрольной группе культур TFC,
сравнение с игровыми и вывод игровых чисел.

### Итоговые параметры

| Параметр | Значение |
|---|---|
| Температура роста | −15 … 26 °C |
| Влажность (hydration) | 20 … 75 |
| N / P / K | 0.5 / 0.3 / 0.4 |
| Стадии роста | 6 (age 0…5) |
| Спавн дикой культуры | −12 … 26 °C, groundwater 60…320 |

### Откуда взялись числа

Кок-сагыз — *Taraxacum kok-saghyz*, многолетний каучуконосный одуванчик
(Asteraceae) с каменистых предгорий Тянь-Шаня: хребты Каратау и Кыргызский,
1800–2000 м, резко континентальный климат, средняя температура природной зоны
12–17 °C, морозостойкость до −25 °C, почва каменистая и хорошо дренированная.
Корни идут не в пищу, а на каучук и инулин — поэтому в игре они и не еда.

Числа выведены не «на глаз», а из реальных агрономических данных по контрольной
группе культур TFC (свёкла, морковь, лук, картофель, капуста, томат, злаки,
люцерна…) с последующим сравнением с тем, как те же величины заданы в игре.
Полный разбор с таблицами и источниками — в отчёте
`tmp_docs/kok_sagyz_crop.md` в корне воркспейса.

**Температура.** По контрольной группе устойчиво выходит
`игровой min ≈ реальная морозостойкость + 3…5 °C`,
`игровой max = реальный оптимум + 4…5 °C` (потолок 31 °C). Проверка:
картофель (морозостойкость −2, оптимум 18) → −7…22; свёкла (−5, 23) → −10…27;
лук (−4, 22) → −5…26. Для кок-сагыза: −25 °C → min ≈ −15…−20, оптимум
15–20 °C → max = 26.

**Влажность.** `игровой min ≈ реальный min − 30…50`, `max ≈ реальный max + 10…20`,
но для культур, которым застой вреден, TFC верхнюю границу *опускает*: капуста
60…80 → 10…65, свёкла 55…75 → 10…70. Кок-сагыз засухоустойчив (глубокий
стержневой корень), но застой губит («избегать застоя весенних вод»): реальные
30–75 % НП → **20…75**.

**N / P / K — не агрономические величины, а игровые «тиры».** Линейная регрессия
«реальный вынос → игровое значение» по овощной подгруппе контрольной группы
даёт R² ≈ 0,10 по N и ≈ 0,11 по P (причём наклон по P **отрицательный** — то
есть шум), ≈ 0,21 по K. TFC намеренно сжимает диапазон (реальный N по овощным
40…80 кг/га → игровые 25…50) и в злаках инвертирует знак P и K: реально злаки P
и K потребляют, в игре «возвращают» — это осознанное игровое решение,
описанное в гайде TFC.

Значит кок-сагызу нельзя «подставить» реальные кг/га — его нужно поставить в тот
же тир. Ближайший аналог по биологии — **свёкла** (*Beta vulgaris*, тоже
Amaranthaceae, тоже корнеплод): игровые `40 / 30 / 50`. Реальный профиль
кок-сагыза (N ≈ 100, P ≈ 15, K ≈ 50–75 кг/га) ставит его по N **выше всех**
корнеплодов группы (верх овощного тира = 50) и по K **ниже всех** (низ = 40),
а по P оставляем как у аналога (30) — поскольку в TFC значение P с реальным не
коррелирует вовсе. Итого **50 / 30 / 40**. Контроль регрессией: подстановка
реальных значений даёт (47, 41, 42) → округление до сетки TFC даёт (50, 40, 40);
расхождение только по P — по той единственной переменной, которая в TFC никак не
связана с реальной.

Отдельно зафиксировано расхождение словаря «heavy feeder»: в садовой литературе
кок-сагыз называют тяжёлым кормильцем, но это относится к бедным садовым
грядкам; в пересчёте на кг/га он потребляет меньше, чем овощные культуры TFC.

### Что внутри

* **Java** — пакет `ru.tfc_aeronautics.crop`:
  `KokSagyzCrop` (константы), `KokSagyzCropBlock` (наследник TFC-овского
  `DefaultCropBlock`), `KokSagyzSeedItem` (свой `ItemNameBlockItem implements
  PlantableInfo`), `KokSagyzRegistration` (блоки, предметы, свой
  `BlockEntityType`). Клиент — `KokSagyzClientRegistration` в
  `src/client/java/ru/aeronautics/client/crop/`.
* **Датаген** — `generate/generate_kok_sagyz.py` (все JSON: климатический
  диапазон, blockstates, модели, лут-таблицы, worldgen, теги, страница
  гайда). Все числа — в одном месте, в константах генератора.
* **Рецепт замачивания** — `src/main/resources/data/tfc_aeronautics/recipe/barrel/kok_sagyz_roots_latex_clump.json`: тип `tfc:barrel_sealed`, 10 мБ `tfc_aeronautics:ethanol` + 1 `tfc_aeronautics:kok_sagyz_roots` дают 1 `tfc_aeronautics:latex_clump`, duration 7200 (как у TFC-овского замачивания папируса). Делается в закрытой бочке, жидкость при этом расходуется. Тип `tfc:barrel_instant` вместо `tfc:barrel_sealed` дал бы ещё и работу в чаше Create, но потерял бы «замачивание как процесс». Тот же переход есть в Create-смесителе: `src/main/resources/data/tfc_aeronautics/recipe/mixing/kok_sagyz_roots_latex_clump.json` (тип `create:mixing`, тот же состав: 1 корень + 10 мБ этанола → 1 каучук).
* **Ресурсы** — JSON в `src/generated/resources` (перегенерируются), плейсхолдерные
  текстуры в `src/main/resources/.../textures/` (коммитятся, чтобы их можно
  было перерисовать руками; датаген их не трогает).

### Ключевые технические решения

* **Свой `BlockEntityType` обязателен, и BE надо передавать свой тип вручную.**
  `TFCBlockEntities.CROP` собран из блоков TFC-овского enum'а `Crop`, его
  `validBlocks` иммутабелен, а проверка в `BlockEntity.validateBlockState` —
  это `type.validBlocks.contains(state.getBlock())`, так что чужой блок
  без своего типа BE просто не получает block entity, а рост культуры целиком
  живёт в BE.
  Тонкость: в MC 1.21.1 `BlockEntityType.BlockEntitySupplier.create` принимает
  **два** параметра `(BlockPos, BlockState)` — тип в него не передаётся, — и
  `CropBlockEntity::new` связывается с двухаргументным конструктором,
  который жёстко зашит на `TFCBlockEntities.CROP.get()`. Поле `type` в
  `BlockEntity` — `final`, сменить его позже нельзя. Поэтому нужен свой
  подкласс `KokSagyzCropBlockEntity extends CropBlockEntity`, который сам
  передаёт `CROP_BE.get()` в `super(...)`; всё остальное (рост, питание,
  урожай, expiry) наследуется от TFC без изменений.
* **Enum `Crop` расширить нельзя** — он закрыт, поэтому культура сделана
  поверх публичного API TFC (`DefaultCropBlock`, `DeadCropBlock`,
  `WildCropBlock`, `CropBlockEntity`).
* **Климатический диапазон — в data**, как у культур TFC:
  `data/tfc_aeronautics/tfc/climate_range/crop/kok_sagyz.json` (у TFC'овского
  `DataManager` путь с двойным `tfc`).
* **Страница гайда — в книге TFC**, файл
  `assets/tfc/patchouli_books/field_guide/<lang>/entries/food/kok_sagyz.json`.
  Мод-джар — ресурс-пак, Patchouli подхватывает файлы из всех паков, а
  зависимость от Patchouli в `mods.toml` не нужна.

### Как поменять числа

```bash
# 1. поправить константы в generate/generate_kok_sagyz.py и/или KokSagyzCrop.java
# 2. перегенерировать
python3 generate/generate.py --only kok-sagyz-all
# 3. пересобрать
./gradlew build
```

---

## 40. Достижения (advancements)

Мод поставляет три слоя достижений. Все JSON — руками, без датагена.

### 40.1. Починка сломанных достижений Create

Мод запрещает 46 рецептов (`BANNED_RECIPES` в `recipe/RecipeRemoval.java`) и
перекрывает 108 рецептов `data/create/recipe/**`. У Create 31 узел достижений
в табе «Recipes» содержит критерий `minecraft:recipe_unlocked` на заблокированный
рецепт — такой критерий не срабатывает **никогда**, и узел становится
недостижимым навсегда.

Починка: узел переопределяется по тому же пути в
`src/main/resources/data/create/advancement/recipes/**` — меняются ровно два id
рецепта (`criteria.has_the_recipe.conditions.recipe` и `rewards.recipes[0]`),
`has_item`/`parent`/`requirements` сохраняются как в апстриме. Наш ресурспак
имеет приоритет над ресурспаком Create, потому что в `neoforge.mods.toml` для
`create` и `tfc` объявлен `ordering="AFTER"`.

Остаются мёртвыми (чинить нечем): `create:depot` (предмет недоступен) и
`create:cuckoo_clock` (`minecraft:clock` убран из рецепта precision mechanism).

### 40.2. Кузнечная ветка в табе TFC `story`

Два узла вставляются в кузнечную ветку TFC (parent `tfc:story/metal_anvil`),
оформление — по TFC-стилю (`.title`/`.description` ключи, frame `challenge`/`goal`):

* **«Хламоковальня» / Heavy Metal** (`tfc_aeronautics:advancement/story/junk_anvil.json`)
  — секретное (frame `challenge`, `hidden: true`), за наковальню из
  `Metal.UNKNOWN` = `tfc_aeronautics:metal/anvil/unknown`; критерии —
  `recipe_unlocked` на `tfc_aeronautics:crafting/metal/anvil/unknown` и
  `inventory_changed` на сам предмет.
* **«Мечта Гефеста» / Gotta Forge 'Em All!**
  (`tfc_aeronautics:advancement/story/forge_them_all.json`) — 35 критериев
  `inventory_changed`, по одному на каждую наковальню (16 TFC: 7 каменных
  `tfc:rock/anvil/*` + 9 металлических `tfc:metal/anvil/*`, и 19 наших
  `tfc_aeronautics:metal/anvil/*`). `requirements` — 35 одиночных групп, то есть
  ИЛИ между группами.

### 40.3. Своя таба «TFC Aeronautics»

Вкладка создаётся root-достижением **без `parent`** и собственным фоном
`assets/tfc_aeronautics/textures/gui/advancements.png` (256×256). Вкладка в MC —
это именно background, поэтому фон должен быть уникальным, иначе таба
сольётся с чужой.

* `tfc_aeronautics:advancement/aeronautics/root.json` — root, критерий `minecraft:tick`.
* `tfc_aeronautics:advancement/aeronautics/latex_clump.json` — получение
  `tfc_aeronautics:latex_clump`.
* `tfc_aeronautics:advancement/aeronautics/composite.json` — создание
  `tfc_aeronautics:composite` (`recipe_unlocked` на `tfc_aeronautics:barrel/dry_composite`
  + `inventory_changed` на предмет).

### 40.4. Кастомный триггер и `anvil_plough`

Create выдаёт достижение `create:anvil_plough` из
`PloughMovementBehaviour#throwEntity`, но только для **ванильного**
`AnvilBlock`, которого в мире TFC нет. Наковальни TFC и наши имеют block entity,
а блоки с BE не падают — то есть до `FallingBlockEntity` они не дойдут никогда.
Поэтому выдача перенесена на `onBlockBroken` (плуг ломает блок под собой):

* `ru/tfc_aeronautics/advancement/GenericTrigger.java` — fire-and-forget триггер
  по образцу TFC (`SimpleCriterionTrigger`, без условий).
* `ru/tfc_aeronautics/advancement/AeronauticsAdvancements.java` —
  `DeferredRegister<CriterionTrigger<?>>` над `Registries.TRIGGER_TYPE`,
  регистрируется в `TFCAeronautics`.
* `ru/tfc_aeronautics/mixin/PloughMovementBehaviourMixin.java` — вызывает
  `tfc_aeronautics:anvil_plough`, когда плуг ломает наковальню (TFC или нашу).
* `data/create/advancement/anvil_plough.json` — переопределяет узел Create:
  триггер меняется на `tfc_aeronautics:anvil_plough`, иконка — на
  `tfc:rock/anvil/andesite` (ванильного `minecraft:chipped_anvil` в TFC нет).

### 40.5. Локализация

Ключи — `tfc_aeronautics.advancements.<tab>.<name>.title` / `.description`,
ru_ru и en_us. Переопределённые узлы Create сохраняют create-овские ключи
`advancement.create.*`, поэтому для них новых переводов не нужно.
