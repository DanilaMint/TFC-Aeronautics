# Roadmap

Статус механик мода. Каждая подсистема — отдельный файл в [`plans/`](plans/).
Прогресс = выполнено / всего задач. ✓ — закрыто, ⏳ — в работе, ☐ — не начато.

**Итого:** 330 / 407 (≈ 81 %).

- [Metal Powders](plans/metal-powders.md) — 10/10 ✓
- [Industrial Composite](plans/industrial-composite.md) — 13/13 ✓
- [Resin](plans/resin.md) — 8/8 ✓
- [Rosin](plans/rosin.md) — 6/6 ✓
- [Tight Sheets](plans/tight-sheets.md) — 10/10 ✓
- [Press to Sheet (Create pressing double_ingot → sheet)](plans/press-to-sheet.md) — 27/27 ✓ (Python-генерация под `generate/`: `generate_pressing_double_ingot_recipes.py`; namespace `tfc_aeronautics:pressing/<metal>_double_ingot`, индустриальная альтернатива TFC-наковальне; зарегистрирован в `generate/generate.py` как leaf `pressing`)
- [Anvils (tier-1 downgrade для остальных металлов)](plans/anvil.md) — 19/19 ✓
- [Saw Blade](plans/saw-blade.md) — 8/8 ✓
- [Wrench Head](plans/wrench-head.md) — 7/8 ⏳ (texturing остаётся placeholder)
- [Impregnated Burlap Cloth](plans/impregnated-burlap-cloth.md) — 6/6 ✓
- [Heater](plans/heater.md) — 24/28 ⏳
- [Heat Dealers](plans/update-heaters.md) — 21/28 ⏳
- [Spirit Burner](plans/spirit-burner.md) — 0/26 ☐
- [Combustion Engine](plans/combustion-engine.md) — 0/22 ☐
- [Stamping Press](plans/stamping-press.md) — 32/35 ⏳
- [Condenser Coil](plans/condenser-coil.md) — 26/28 ⏳ (блок + модель + логика + тип рецепта `tfc_aeronautics:distillating` + миксин блокировки бака + ресурсы + JEI-категория — готово; ponder и готовые рецепты/жидкости — в следующей итерации)
- [Spout / Casting](plans/spout-casting.md) — 3/3 ✓
- [Basin × `tfc:barrel_instant`](plans/basin-barrel-instant.md) — 23/24 ⏳ (чаша Create сама исполняет instant-рецепты TFC; не закрыт рантайм-чек в Prism-лаунчере)
- [Quern / Millstone Sync](plans/quern-millstone-sync.md) — 9/9 ✓
- [Shaft Damage](plans/shaft-damage.md) — 6/7 ⏳
- [Worldgen](plans/worldgen.md) — 46/46 ✓
- [Ponder](plans/ponder.md) — 7/9 ⏳
- [Localization](plans/localization.md) — 32/37 ⏳
- [Chain Conveyor (TFC-aware)](plans/chain-conveyor.md) — ✓
- [Wooden Brackets (per-wood)](plans/wooden-bracket.md) — ✓ (Python-генерация под `generate/`: assets через `generate_wooden_bracket_assets.py`, recipes через `generate_wooden_bracket_recipes.py`, текстуры — `generate_wooden_bracket_textures.py` с verify `generate/verify_wooden_bracket_textures.py`; milling+quern рецепты — `generate_milling_recipes.py` + `generate_quern_food_recipes.py`; Java-классы datagen удалены; `src/generated/resources/` гитигнорится и перегенерируется перед `build`)
- [TFC FOOD + Create integration](plans/tfc-food-create-integration.md) — milling ✓, mixing ✓ (6 grain × `create:mixing` через `generate_mixing_recipes.py` + `BasinMixingFoodDataMixin` для rot timer sync)
- [Welding Depot](plans/welding-depot.md) — ✓ (5 вариантов, геометрия — placeholder под create:depot, верх — `tfc:block/metal/smooth/<metal>`; ждём .bbmodel от пользователя)
- [Wooden Wheels (per-wood, износ)](plans/wooden-wheel.md) — 12/13 ⏳ (20 предметов `wood/wheel/<wood>` на креплении offroad; прочность 256, износ 1/20 блока пути, ломается — исчезает с крепления; миксин в `WheelMountBlockEntity`; 3D-модель в Blockbench → OBJ, ждём экспорт; Python-генерация под `generate/`: `generate_wooden_wheel.py`)
- [Wooden Axle (TFC axle → Create shaft)](plans/wooden-axle.md) — ✓ (код готов, ждёт проверки в игре)
- [Power Loom × Create](plans/power-loom.md) — 8/9 ⏳ (Create-вращение на порте, stress impact 4 SU, funnel загрузка/выгрузка; ждёт проверки в игре)
