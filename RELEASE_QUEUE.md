# 📋 Vanilla Outsider: Better Dogs Release Queue & Backlog

This file tracks which built versions (from the central archive folder "E:\Minecraft Project\Vanilla Outsider Collections\Better Dogs all version\Archive Jar of all versions") have been manually uploaded to Modrinth/CurseForge.
Open this file in your editor and change `[ ]` to `[x]` when you publish a version.

## 🚀 Published & Backlog Queue

- [ ] **`5.0.76+26.3`** (2026-08-25) - **Milestone Backlog Pruning & Clean State Reset:** Successfully resolved all backlog items [BL-BD-001] to [BL-BD-007] and reset BACKLOG.md to a clean state.
- [ ] **`5.0.75+26.3`** (2026-08-25) - **Master Full-Suite Verification & Contract Audit:** Implemented `BetterDogsFullSuiteTest` running contract assertions across all 12 modular helper classes.
- [ ] **`5.0.74+26.3`** (2026-08-25) - **Data-Driven Tags & Zero-Allocation Performance Test Suite:** Added JUnit 5 assertions in `DataDrivenAndPerformanceTest` verifying FastRandom distribution, tag definitions, and helper fallbacks.
- [ ] **`5.0.73+26.3`** (2026-08-25) - **Zero-Allocation FastRandom & Loop Memory Overhaul:** Replaced static `new Random()` instances with `FastRandom.INSTANCE` and entity `RandomSource`, eliminated array allocations in breeding genetics.
- [ ] **`5.0.72+26.3`** (2026-08-25) - **Data-Driven Datapack Tags (Foliage, Treats, Seats):** Migrated puppy curiosity foliage, favorite treats, and seat candidates to `#curiosity_blocks`, `#treats`, and `#seats`.
- [ ] **`5.0.71+26.3`** (2026-08-25) - **Morning Gift Headless Unit Test Suite Expansion:** Added JUnit 5 assertions in `MorningGiftTest` verifying 100% full health, morning time window boundaries, and peaceful monster radius.
- [x] **`5.0.70+26.3`** (2026-08-25) - **Data-Driven Morning Gift Loot Tables:** Added datapack JSON tables in `loot_table/morning_gift/` for aggressive, pacifist, normal, and rare treasures with fallback generator.
- [x] **`5.0.69+26.3`** (2026-08-25) - **Morning Gift Qualification Conditions & Wake-Up Trigger:** Updated `WolfGiftHelper` to enforce morning window (0-2000 ticks) or bed wake-up, strict 100% full health, 1 gift/day limit, and 16m monster clearance.
- [x] **`5.0.68+26.3`** (2026-08-25) - **Fire Survival Headless Unit Test Suite Expansion:** Added JUnit 5 assertions in `WolfFireSurvivalTest` verifying water search math, sit-break cycles, and water drop safety.
- [x] **`5.0.67+26.3`** (2026-08-25) - **Safe Water Drop Cliff Bypass:** Added `isSafeWaterLanding` in `WolfCliffSafetyHelper` enabling wolves to safely jump into water bodies from riverbanks without cliff drop halts.
- [x] **`5.0.66+26.3`** (2026-08-25) - **Wolf Fire Survival AI (Goal & Extinguishing):** Implemented `WolfSeekWaterOnFireGoal` (16m water sprint at 1.4x speed, fallback panic at 1.3x, emergency break-sit toggle) and registered GameRules.
- [x] **`5.0.65+26.3`** (2026-08-25) - **Command & Listener Modularization:** Extracted `DogEntityCommandListener` and `DogBlockCommandListener` from `DogCommandManager` into dedicated single-purpose listeners.
- [x] **`5.0.64+26.3`** (2026-08-25) - **Tick & Health Modularization:** Extracted `WolfHealingHelper` and `WolfSoundHelper`, delegated guard/nemesis/particle ticks to domain helpers, and purged `WolfTickHelper`.
- [x] **`5.0.63+26.3`** (2026-08-25) - **Combat & Targeting Modularization:** Deconstructed composite `WolfCombatHooks` into isolated `WolfDamageHandler` and `WolfTargetingHandler` adhering strictly to Clean 1 File 1 Purpose Architecture.
- [x] **`5.0.62+26.3`** (2026-08-25) - **Guard Mode Headless Unit Test Suite Expansion:** Added JUnit 5 assertions in `GuardModePatrolTest` testing 4-parameter guard gating, off-hand rejection, and null safety.
- [x] **`5.0.61+26.3`** (2026-08-25) - **Legacy Bone Deduplication & Guard Sit Handler Fix:** Purged duplicate legacy bone block from `WolfInteractionHelper` and enabled normal non-sneak right-click sitting with bones on guard dogs.
- [x] **`5.0.60+26.3`** (2026-08-25) - **Guard Mode Gating & 6D Interaction Overhaul:** Enforced Shift-right-click requirement for Guard Mode bone toggling (releasing normal bone clicks for sit/stand toggling), added dual-direction bone consumption with Creative bypass, preserved seated posture on activation, and added personality sound pitch feedback.
- [x] **`5.0.59+26.3`** (2026-08-22) - **Hoover Ground Scavenger Quirk:** Dogs eat dropped food at full health with 160-tick digestion cooldown and personality weighting (Aggressive 70%, Normal 35%, Pacifist 10%).
- [ ] **`5.0.38+26.3`** (2026-08-19) - *(⚠️ Incompatible with Jade >= 26.2.11+ | Works on Jade < 26.2.10 or without Jade)* **Friendly Fire Dampening & Protection:** Added standing owner melee attack cancellation against owned dogs.

