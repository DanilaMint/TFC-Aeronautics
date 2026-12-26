# Power Loom × Create

**Прогресс:** 8/9 ⏳ (код и сборка готовы, ждёт проверки в игре)

Совместимость `tfc:power_loom` с Create: приём вращения (stress impact 4 SU) на штатной порте
(`FACING.getClockWise()`) и загрузка/выгрузка предметов через funnel.

## Реализация
- [x] `power_loom/PowerLoomKineticBlockEntity.java` — `KineticBlockEntity` (Create) + `RotationSinkBlockEntity`
  (TFC): портирована логика тканья из TFC `LoomBlockEntity` / `PowerLoomBlockEntity`, скорость
  Create переводится в рад/тик `2π/1200` на RPM (порог π/2, толчок не чаще 20 тиков), NBT в ключах TFC,
  TFC-узел `SinkNode` сохранён.
- [x] `power_loom/PowerLoomKineticRegistration.java` — BE type `tfc_aeronautics:power_loom`, capability
  `IItemHandler` (сбоку: вход+выход; сверху: вход; снизу: выход; под `loomEnableAutomation`),
  `BlockStressValues.IMPACTS` = 4.0 SU.
- [x] `mixin/PowerLoomBlockMixin.java` — `IRotate` (`hasShaftTowards` только на порте,
  `getRotationAxis`), `newBlockEntity`/`getTicker` (свой BE; TFC-тип — legacy
  `PowerLoomBlockEntity::powerLoomTick`), `useItemOn`, гаечный ключ (`getRotatedBlockState`),
  `updateIndirectNeighbourShapes`.
- [x] `mixin/DeviceBlockMixin.java` — выпадение инвентаря нашего BE при сломе блока.
- [x] `TFCAeronautics.java` — вызов `PowerLoomKineticRegistration.register`.
- [x] `tfc_aeronautics.mixins.json` — оба миксина.
- [x] `client/power_loom/PowerLoomRenderer.java` — адаптация TFC-рендерера (вал, планки, челнок, ткань).
- [x] `client/power_loom/PowerLoomClientRegistration.java` — регистрация рендерера для нашего BE type.
- [x] Сборка: `./gradlew compileJava compileClientJava` проходит.

## Проверка
- [ ] Рантайм в Prism: Create-шахта/шестерня на порте крутит станок, stress 4×RPM; тканьё;
      funnel сверху/сбоку грузит вход, сбоку/снизу выгружает выход; хопперы как раньше; слом
      выбрасывает содержимое; ключ Create поворачивает.

## Известные ограничения
- Jade-строка прогресса TFC (`BlockEntityTooltips.POWER_LOOM`) работает только для
  `instanceof PowerLoomBlockEntity` — у нового BE её нет (Create-очки показывают скорость/stress).
- Старые `power_loom` из существующих миров остаются TFC-BE до слома/перестановки.
