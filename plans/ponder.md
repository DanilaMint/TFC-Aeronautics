# Ponder

**Прогресс:** 7/9 ⏳

## Регистрация
- [x] `client/.../ponder/PonderRegistration.java` — `PonderIndex.addPlugin`
- [x] `client/.../ponder/PonderPlugin.java` — `getModId`, `registerScenes`, `registerTags`, `registerSharedText("hot_air_burn")`
- [x] `client/.../ponder/PonderScenes.java` — storyboard для heater и stamping_press
- [x] `client/.../ponder/PonderTags.java` — `KINETICS = tfc_aeronautics:kinetics`, title "Kinetics", description "Components built around Create's kinetic system"

## Логика

### Клиент
- [x] `client/.../ponder/scenes/HeaterScenes.java` — intro scene, basePlate 5×5, heater at `grid(2,1,2)`, 5×10×80 idle timing
- [x] `client/.../ponder/scenes/StampingPressScenes.java` — pressing scene, basePlate 5×5, press at `grid(2,1,2)`
- [x] `client/.../ponder/scenes/StampingPressScenes.java` — `clayworking` scene (лепка глины): фильтр = `tfc:ceramic/unfired_vessel`, в депо 7× `minecraft:clay_ball`, удар съедает 5 → в депо остаётся 2 глины, изделие уходит в выходной буфер депо
- [x] `client/.../ponder/scenes/TemplateScenes.java` — shared storyboard helpers

## Данные (NBT-схематики)
- [ ] `assets/tfc_aeronautics/ponder/heater/*.nbt` — папка создана, файлы отсутствуют
- [x] `assets/tfc_aeronautics/ponder/stamping_press/pressing.nbt` — создан
- [x] `assets/tfc_aeronautics/ponder/stamping_press/clayworking.nbt` — копия pressing.nbt
- [x] `assets/tfc_aeronautics/ponder/condenser_coil/distillating.nbt` — пол y=0 заменён на цоколь из `tfc:rock/cobble/diorite` (7×7), как в сценах пресса
- [x] `tmp/ponder_nbt.py` — stdlib-инструмент чтения/правки/записи Ponder-схем (round-trip всех схем байт в байт)
