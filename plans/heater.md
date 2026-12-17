# Heater

**Прогресс:** 24/28 ⏳

## Регистрация
- [x] block `tfc_aeronautics:heater` — `heater/HeaterBlock.java` (`Block implements IBE<HeaterBlockEntity>, IWrenchable`, props `LIT` + `HORIZONTAL_FACING`, light 14, analog signal 15, `mapColor STONE, strength 2.0/6.0, sound STONE, pushReaction BLOCK`)
- [x] item `tfc_aeronautics:heater`
- [x] `heater/HeaterBlockEntity.java` — `SmartBlockEntity implements IBellowsConsumer`, `ItemStackHandler(9)` (слоты 0..7 — нагрев, limit 1, gated by `HeatCapability.has`; слот 8 — топливо, limit 64), `FluidTank(2000 mB)`, `HeaterItemHandler`, `HeaterValueBehaviour` (ScrollValueBehaviour, INTERVAL=50, range 0..`Heat.maxVisibleTemperature()`, step 50°C)
- [x] `heater/HeaterRegistration.java`
- [x] capabilities `heater/HeaterCapabilities.java` — ItemHandler на всех гранях, FluidHandler только `Direction.DOWN`
- [x] value box `heater/HeaterValueBoxTransform.java` (`ValueBoxTransform.Sided`, `isSideActive` = `HORIZONTAL_FACING`)
- [x] blockstate `assets/tfc_aeronautics/blockstates/heater.json` (lit/unlit variants)

## Текстурирование
- [x] `assets/tfc_aeronautics/textures/block/heater_off.png`
- [x] `assets/tfc_aeronautics/textures/block/heater_on.png`
- [x] `assets/tfc_aeronautics/textures/block/heater_flame.png`
- [x] `assets/tfc_aeronautics/textures/block/heater_top_off.png`
- [x] `assets/tfc_aeronautics/textures/block/heater_top_on.png`
- [x] `assets/tfc_aeronautics/textures/block/heater_bottom.png`
- [x] `assets/tfc_aeronautics/textures/block/heater_side.png`

## Моделирование
- [x] `assets/tfc_aeronautics/models/block/heater_off.json`
- [x] `assets/tfc_aeronautics/models/block/heater_on.json`
- [x] `assets/tfc_aeronautics/models/item/heater.json`

## Логика

### Сервер
- [x] `heater/HeaterBlock.java` — block states (LIT, HORIZONTAL_FACING), IWrenchable
- [x] `heater/HeaterBlockEntity.java` — SmartBlockEntity, IBellowsConsumer, item/fluid handlers, HeaterValueBehaviour, частицы FLAME+SMOKE каждые 3 тика
- [x] `heater/HeaterItemHandler.java` — публичная обёртка над `ItemStackHandler`: извлечение только догретых предметов, топливо не извлекается (вынесена из `HeaterBlockEntity`, чтобы миксин воронки мог опознать нагреватель по типу capability)
- [x] `mixin/FunnelBlockEntityMixin.java` — воронка без фильтра забирает из нагревателя **всю партию одинаковых догретых предметов разом** (вместо одного предмета за цикл): при цели-`HeaterItemHandler` запрашиваемое количество поднимается с 1 до 64, режим остаётся `UPTO`
- [x] `heater/HeaterCapabilities.java` — IItemHandler все грани, IFluidHandler DOWN
- [x] `heater/HeaterValueBoxTransform.java` — UI transform для value-box
- [x] 8 слотов для нагреваемых предметов (0..7) + отдельный слот топлива (8) — параллельный нагрев всех слотов, свой `HeatingRecipe` на слот (`cachedRecipes[8]`), миграция NBT со старой раскладки 2 слотов
- [ ] Ускорить нагрев в 1.5 раз
- [x] Добавить возможность нагревать жидкостные баки для создания парового двигателя и дистиллятора — реализовано через шину `HeatDealer`, см. `plans/update-heaters.md`

### Клиент
Нет client-only файлов; анимированное пламя не реализовано (см. Текстурирование).

## Звуки
- [ ] Добавить звук при горении как у charcoal forge

## Ponder-сцены
- [ ] Сцена о загрузке и выгрузке топлива и предметов автоматически или вручную
- [ ] Сцена о плавлении предметов в жидкость

## Рецепт
- [x] `data/tfc_aeronautics/recipe/crafting/heater.json` — shaped-крафт `[" C ", "STS", " M "]`: `create:andesite_casing` + 2× лист чугуна (тег `c:sheets/cast_iron`) + `create:fluid_tank` + `create:precision_mechanism`, `show_notification: true`
