# Better Dogs - Historical Changelog

## [1.7.37+1.20.1] - 2026-12-03

### Changed
- **DasikLibrary Command Framework v2 Migration ([BL-BD-023])**:
  - Upgraded `dasik_library_version` to `1.5.0+1.20.1` (`"dasik-library": ">=1.5.0"` in `fabric.mod.json` and `versionRange="[1.5.0,)"` in both `mods.toml` and `neoforge.mods.toml`, plus `BetterDogsAllVersionSidednessContractTest`).
  - Replaced manual `BOOL_MAP`/`INT_MAP`/`INT_BOUNDS` dispatch and duplicate Brigadier boilerplate in `BetterDogsCommand` with `ModCommandDispatcher.registerSuite("betterdogs", ...)` backed by `UniversalCommandRegistry` and a re-bindable `synchronized ensureBridgeBound()` `GameRuleCommandBridge` tracking `BD_STORM_ANXIETY`, `BD_HOOVER_QUIRK_ENABLED`, and `BD_INTERCEPTOR_OWNER_HEALTH_THRESHOLD`.
  - Wired `BetterDogsCommand.registerSuite()` into `BetterDogs.init()` across both Fabric and Forge and removed redundant `CommandRegistrationCallback` / `RegisterCommandsEvent` listeners from `BetterDogsFabric` and `BetterDogsNeoForge`.
  - Registered all 31 boolean (including unified `bd_horn_commands_enabled`) and 71 integer `GameRules.Key<T>` entries with `withStrictBounds(true)`, all 9 explicit `INT_BOUNDS` ranges, all 18 camelCase aliases, `BetterDogsCommandHelpBuilder` root hint and help builder, `BetterDogsSupportFooter`, 4-category null-safe `buildStatusMessage`, and `inspect` subcommand.
  - Slimmed `CommandSuggestionsHelper` into a single-source facade delegating to `BetterDogsCommand.getBridge()`, and updated `CommandSuiteTest` with `StubServerLevel` live `GameRules` wiring and `BL-BD-023` negative parity assertions.

## [1.7.36+1.20.1] - 2026-12-02

### Improved
- **Interactive Click-to-Suggest `/betterdogs` & `/bd` Help Commands ([BL-BD-066])**:
  - Ported `BetterDogsSupportFooter` and `BetterDogsCommandHelpBuilder` (`LEGACY_PERMISSION_LABEL = "(Permission 2)"`) into `net.vanillaoutsider.betterdogs.command` using 1.20.1 `ClickEvent.Action.SUGGEST_COMMAND`, `ClickEvent.Action.OPEN_URL`, and `HoverEvent.Action.SHOW_TEXT` with sibling-leaf `Component.empty()` composition and `Component.translatableWithFallback(...)` so static text, GOLD headers, and descriptions never inherit interactive click/hover styles.
  - Wired `BetterDogsCommand` root `.executes(...)` to `BetterDogsCommandHelpBuilder.buildRootHint(literalName)`, `executeHelp(...)` to `BetterDogsCommandHelpBuilder.buildHelpMessage(literalName)` + `BetterDogsSupportFooter::build`, and `executeStatus(...)` to append `BetterDogsSupportFooter::build` (zero `DasikSupportHelper` coupling) across Fabric and Forge.
  - Added 4-pillar `BetterDogsCommandInteractivityTest` (`LiteralContents` AST inspection, Java 17) covering null/slash fuzzing, 50-thread concurrency, license/sidedness source contract checks, and recursive Component AST positive/negative assertions.

## [1.7.25+1.20.1] - 2026-11-23

### Fixed
- **Sitting Pose State Desync During Movement & AI Transitions ([BL-BD-069])**:
  - **Reported By**: `Apeirohex` via Discord community support (credited in `CHANGELOG.md`).
  - Added single-purpose `WolfSittingPoseHelper` (against `net.minecraft.world.entity.animal.Wolf` using `getCommandSenderWorld()` and `BlockPathTypes` goal compatibility) and `WolfExtensions.betterdogs$isPerformingScoot()` seam for future `BL-BD-070` scoot behavior across Fabric and Forge, wired into `WolfMixin.betterdogs$onTick` (`syncSittingPoseOnTick`) to clear non-ordered sitting pose (`setInSittingPose(false)`) only on real server-side transitions when navigating, targeting, or moving beyond `1.0e-4` horizontal sqr / `0.15` vertical delta (preserving resting `-0.0784` gravity, `isOrderedToSit()`, and `isPassenger()`).
  - Updated `PersonalityFollowOwnerGoal` (`start()` unordered pose clear; `stop()` gated by `canEnterLazyRestingPose(...)` and `(0.0, dm.y, 0.0)` horizontal inertia zeroing so tick-0 follow deceleration does not immediately cancel lazy resting).
  - Wired `WolfMobMixin` (`setTarget` `@At("TAIL")`) and `WolfMixin.betterdogs$onHurt` (`clearSittingPoseOnDamage` after cancellation guards) to stand lazy-resting dogs up immediately upon combat targeting or non-cancelled damage.
  - Updated companion AI goals (`TamedWanderNearOwnerGoal`, `WanderlustGoal`, and `WolfSeekWaterOnFireGoal`) to clear stale unordered sitting poses, and bound `wasSitting` in `AvoidGhastFireballGoal`, `FleeExplodingHazardGoal`, and `WolfProjectileInterceptGoal` strictly to `isOrderedToSit()` so evasion never promotes lazy rests into permanent ordered sits.
  - Verified across Fabric and Forge with `SittingPoseStateTransitionTest` (`343/343`).

## [1.7.24+1.20.1] - 2026-11-23

### Fixed
- **Wild-Spawn Genetic Scale & Voice Pitch Persistence ([BL-BD-071])**:
  - **Reported By**: `@UnderscoreNash` via GitHub Issue #14 (credited in `CHANGELOG.md`).
  - Updated `WolfMixin.betterdogs$socialScale` initial sentinel from `1.0f` to `0.0f`, rolled `WolfScaleGeneticsHelper.generateWildWolfScale` inside server-side `WolfMixin.finalizeSpawn`, and persisted via `betterdogs$setSocialScale(wildScale)` for acoustic pitch modulation and `/betterdogs inspect`.
  - Guarded lazy `<= 0.0f` rolls in `WolfMixin.betterdogs$getSocialScale()` against client-side worlds (`getCommandSenderWorld().isClientSide`) so uninitialized client entities return `1.0f` without rolling divergent client genetics.
  - Sanitized `NaN`, non-positive (`<= 0`), and infinite float inputs to `1.0f` in `WolfMixin.betterdogs$setSocialScale`, `WolfPersistentData.writeToNbt`, and `WolfPersistentData.readSocialScaleFromNbt`, preserving legacy `1.0f` defaults when `BetterDogsSocialScale` is absent.
  - Added headless verification suite `ScalePersistenceTest` covering `Unsafe`-allocated `WolfMixin` lifecycle, breeding/runt/cure scale updates, `CompoundTag` round-trips, negative guards, 200-run chaos fuzz, 16-thread concurrency, `/betterdogs inspect`, and Pillar 5 contracts.
