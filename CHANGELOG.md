# Changelog - Vanilla Outsider: Better Dogs (MC 1.21.11)

## [1.7.35+1.21.11] - 2026-12-03

### Changed
- **DasikLibrary Command Framework v2 Migration (`BetterDogsCommand`, `CommandSuggestionsHelper`, `BetterDogs`, `BetterDogsFabric`, `BetterDogsNeoForge`) (BL-BD-023)**:
  - Migrated `/betterdogs` and `/bd` to `DasikLibrary` (`>= 1.5.0+1.21.11`) `ModCommandDispatcher.registerSuite`, `UniversalCommandRegistry`, and `GameRuleCommandBridge` with synchronized `ensureBridgeBound()` re-binding across all 90 canonical GameRules (27 booleans, 63 integers) and camelCase/short aliases.
  - Wired `BetterDogsCommand.registerSuite()` into common `BetterDogs.init()` right after `BetterDogsGameRules.init()` and removed duplicate loader-specific `CommandRegistrationCallback` / `RegisterCommandsEvent` listeners from `BetterDogsFabric` and `BetterDogsNeoForge`.
  - Enabled `withStrictBounds(true)` enforcing positive/percentage bounds (`bd_dog_play_fight_frequency` `[0, 72000]`, `bd_dog_play_fight_chance` `[0, 100]`, `bd_wolf_min_scale_percent` & `bd_wolf_max_scale_percent` `>= 1`) while preserving negative personality defaults (`bd_aggressive_health = -10`, `bd_paci_speed_percent = -10`) and unified `CommandSuggestionsHelper` onto `BetterDogsCommand.getBridge()` (closing the missing `bd_horn_commands_enabled` suggestion gap).
  - Preserved interactive `BetterDogsCommandHelpBuilder` click-to-suggest help/root hints, `BetterDogsSupportFooter`, 4-category `/betterdogs status`, and `/betterdogs inspect <targets>` with zero `DasikSupportHelper`, Fabric, or client imports in `common`.

## [1.7.34+1.21.11] - 2026-12-02

### Improved
- **Interactive Click-to-Suggest `/betterdogs` & `/bd` Help Commands**:
  - Updated the bare `/betterdogs` and `/bd` root hint to render a clickable, underlined `/betterdogs help` (or `/bd help`) suggestion with a hover tooltip instead of plain static text.
  - Upgraded `/betterdogs help` and `/bd help` so all 6 listed commands (`status`, `inspect`, `get`, `set`, `reset`, `reload`) auto-fill the chat input bar on click with clean hover tooltips while keeping plain descriptions and the clickable Discord / Ko-fi community footer on both `help` and `status`.

## [1.7.33+1.21.11] - 2026-12-02

### Fixed
- **Clarified Low-Health (`< 30% HP`) Trigger in YACL Flee Chance Descriptions (`en_us` & `id_id`)** *(Reported by Night Dragon(Jasmine) on Discord)*:
  - Special thanks to `Night Dragon(Jasmine)` on Discord for reporting the misleading YACL tooltip phrasing!
  - Updated `config.betterdogs.pacifistFleeChance.description`, `config.betterdogs.aggressiveFleeChance.description`, and `config.betterdogs.normalFleeChance.description` in `en_us.json` and `id_id.json` across Fabric and NeoForge to explicitly state `"flee from combat when low on health (under 30% HP)"` / `"kabur dari pertarungan saat darah rendah (di bawah 30% HP)"`, matching the GameRule descriptions and the other 14 locales.

## [1.7.32+1.21.11] - 2026-11-30

### Fixed
- **Hoover Ground-Food Quirk Rebalanced to Rare, Tamed-Only & GameRule-Toggleable** (`WolfDispositionHelper`, `EatGroundFoodGoal`, `BetterDogsGameRules`, `BetterDogsConfig`, `BetterDogsCommand`, `CommandSuggestionsHelper`, `YaclScreenHelper`, `en_us`/`id_id` lang) (BL-BD-072):
  - Reported by `@UnderscoreNash` in [GitHub Issue #15](https://github.com/Rifaditya/Vanilla-Outsider-Better-Dogs/issues/15) — thank you for catching full-health wolves eating dropped meat indiscriminately.
  - Tuned `WolfDispositionHelper.getHooverChance` bases (`AGGRESSIVE` `20`, `NORMAL` `12`, `PACIFIST` `5`) and narrowed `SALT_HOOVER` seeded offset to `[-10, 10]` (clamped `[0, 100]`) so the weighted tamed Hoover population rate sits around `~12.3%` (`[8%, 17%]`).
  - Added `WolfDispositionHelper.isHooverScavenger(UUID, WolfPersonality)` and gated `isHooverScavenger(Wolf)` so wild wolves (`wolf == null || !wolf.isTame()`) always return `false` while injured-wolf scavenging stays untouched.
  - Registered `BD_HOOVER_QUIRK_ENABLED` (`betterdogs:bd_hoover_quirk_enabled`, default `true`) across `BetterDogsGameRules`, `BetterDogsConfig` (`enableHooverQuirk`), `/betterdogs` & `/bd` (`get`/`set`/`reset`/`status` + tab suggestions), optional YACL client config screen, and `en_us`/`id_id` translations, and gated `EatGroundFoodGoal` (`canUse` & `canContinueToUse`) on `BetterDogsGameRules.isHooverQuirkEnabled(...)`.

## [1.7.31+1.21.11] - 2026-11-28

### Fixed
- **Null-Safe Blood Feud Target UUID Matching & Mixin Accessor Guards** (`WolfFriendlyFireHelper`, `WolfMobMixin`, `WolfMixin`) (BL-BD-056):
  - Promoted `WolfFriendlyFireHelper.targetsInBloodFeud` to public null- and empty-safe `matchesBloodFeudTarget(@Nullable Wolf, @Nullable Wolf)` and `matchesBloodFeudTarget(@Nullable WolfExtensions, @Nullable Wolf)` overloads checking non-null and non-empty values on both `feudTarget` and `target.getStringUUID()` with zero state mutation.
  - Replaced the raw `wolfExt.betterdogs$getBloodFeudTarget().equals(targetWolf.getStringUUID())` call in `WolfMobMixin.betterdogs$gatekeeperSetTarget` with `WolfFriendlyFireHelper.matchesBloodFeudTarget(wolfExt, targetWolf)` across Fabric and NeoForge.
  - Null-guarded `this.betterdogs$bloodFeudTarget` inside `WolfMixin.betterdogs$getBloodFeudTarget()` and `WolfMixin.betterdogs$hasBloodFeud()`.

## [1.7.30+1.21.11] - 2026-11-28

### Fixed
- **Guard Mode Patrol & Aggressive Target Leash Enforcement** (`WolfGuardGoal`, `AggressiveTargetGoal`) (BL-BD-048):
  - Added `@Override public void stop()` to `WolfGuardGoal` to immediately halt active patrol navigation (`this.wolf.getNavigation().stop()`) whenever guard patrol stops or is interrupted by leashing, while preserving guard anchor state (`betterdogs$isGuarding()`, `betterdogs$getGuardPos()`).
  - Hardened `AggressiveTargetGoal.isEligibleTarget(Wolf, LivingEntity)` and `AggressiveTargetGoal.canContinueToUse()` with `isLeashed()` checks so leashing a wolf mid-chase immediately drops aggressive hostile targeting across Fabric and NeoForge.

## [1.7.29+1.21.11] - 2026-11-28

### Fixed
- **Orphaned Invisible Interaction Seat Entities & Sitting Dogs Boarding Failure** (`DogCommandManager`, `MoveToVehicleGoal`, `ServerLevelMixin`, `WolfInteractMixin`) (BL-BD-045):
  - Added `DogCommandManager.prepareWolfForBoarding(Wolf)` (clearing both `setOrderedToSit(false)` and `setInSittingPose(false)`) and routed both `handleEntityUse` and `handleBlockUse` through it so sitting dogs stand up and navigate onto commanded chair/stair seats and vehicles.
  - Replaced `"betterdogs:seat"` string literals with `DogCommandManager.SEAT_ENTITY_TAG`, added `ORPHAN_SEAT_GRACE_TICKS = 200`, `isBetterDogsSeat`, `isActivelyTargetedByLiveWolf`, `shouldDiscardAbandonedSeat`, `discardIfAbandonedSeat`, `shouldSweepOrphanedSeatState`, and `shouldSweepOrphanedSeat`.
  - Updated `MoveToVehicleGoal` to abort immediately in `canContinueToUse()` when `this.wolf.isOrderedToSit()` is true, and to discard abandoned `"betterdogs:seat"` entities on out-of-range / no-space `canUse()` bailouts and non-mounted `stop()` timeouts/aborts with null-safe `getNavigation()` handling.
  - Added and registered `ServerLevelMixin` (`betterdogs$onTick`) to sweep orphaned `"betterdogs:seat"` entities past the `200`-tick grace period via `shouldSweepOrphanedSeat(level, entity)` using a lazy post-loop `toDiscard` list.

## [1.7.28+1.21.11] - 2026-11-28

### Fixed
- **Static `VEHICLE_TARGETS` Entity Heap Leak in `DogCommandManager` (`DogCommandManager`, `MoveToVehicleGoal`) (BL-BD-060)**:
  - Converted `DogCommandManager.VEHICLE_TARGETS` from strong `Entity` references to `WeakReference<Entity>` with bounded tracking (`MAX_TRACKED_VEHICLE_TARGETS = 1024`), automatic stale/removed entity pruning (`pruneStaleAndEnforceCap`), and atomic stale reference removal in `getVehicleTarget`.
  - Guarded `setVehicleTarget` against `null` UUIDs, `null` vehicles, and removed entities (`vehicle.isRemoved()`), and updated `MoveToVehicleGoal.canUse()` / `tick()` to clear invalid or non-living targets immediately before returning.

## [1.7.27+1.21.11] - 2026-11-27

### Fixed
- **Secondary Static Heap Memory Leak in `PackAudienceHelper` (`PackAudienceHelper`, `WolfMixin`) (BL-BD-044)**:
  - Routed spectator wag duration tracking in `PackAudienceHelper` (`applyAudienceReaction`, `getAudienceWagTicks(Wolf)`, `setAudienceWagTicks(Wolf, int)`, `isSpectating(Wolf)`) through entity-first `WolfExtensions` storage so live server entities no longer insert UUIDs into `AUDIENCE_WAG_TRACKER`, eliminating unbounded heap retention on unloaded or dead dogs across Fabric and NeoForge.
  - Bounded the headless/UUID fallback map `AUDIENCE_WAG_TRACKER` to `MAX_TRACKED_UUID_ENTRIES = 1024` and updated `WolfMixin.betterdogs$setSpectatorWagTicks` to purge any residual static UUID entry when ticks clamp or expire to `0`.

## [1.7.26+1.21.11] - 2026-11-27

### Fixed
- **Client Package Sidedness Isolation, Mixin `minVersion` & Bytecode Sidedness Contract Verification** (`compat/jade/client/*`, `config/client/*`, `fabric.mod.json`, `vanilla-outsider-better-dogs.mixins.json`, `BetterDogsAllVersionSidednessContractTest`) (BL-BD-057):
  - Relocated client-only Jade and ModMenu/YACL classes (`BetterDogsHealthElement`, `WolfHealthProvider`, `YaclScreenHelper`, `ModMenuIntegration`) into `compat.jade.client` and `config.client` subpackages with explicit `@Environment(EnvType.CLIENT)` annotations, updating `BetterDogsJadePlugin`, `ModMenuIntegration`'s `Class.forName(...)` reflection target, and `fabric.mod.json`'s `"modmenu"` entrypoint.
  - Added `"minVersion": "0.8"` to `vanilla-outsider-better-dogs.mixins.json`.
  - Hardened `BetterDogsAllVersionSidednessContractTest` by removing legacy compat/YACL bypasses, enforcing full-file client FQCN checks, adding a JVM constant-pool bytecode scanner (`testDynamicBytecodeConstantPoolScanner`), and asserting mixin `minVersion`, updated `modmenu` / `YaclScreenHelper` wiring, and absence of legacy un-isolated files.

## [1.7.25+1.21.11] - 2026-11-26

### Fixed
- **Inverted `SocialEvent.tick()` Expirations, Dead/Null Target Early-Exit Loops & Howl Timer Reset** (`scheduler/events/*.java`) (BL-BD-074):
  - Fixed all 9 `SocialEvent` classes returning `tickCount >= N` (causing tick-1 expiration under `DasikLibrary`'s `true = continue` contract) instead of `tickCount < N` (`BeggingDogEvent` `400`, `CorrectionDogEvent` `60`, `FetchDogEvent` `600`, `HowlDogEvent` `60`, `IdleCuriosityEvent` `300`, `RetaliationDogEvent` `100`, `SmallFightDogEvent` `200`, `WanderlustDogEvent` `600`, `ZoomiesDogEvent` `240`).
  - Changed the `target == null || !target.isAlive()` early guards in `CorrectionDogEvent` and `RetaliationDogEvent` from `return true;` to `return false;` so invalid or dead targets terminate cleanly (`EndReason.EXPIRED`) on tick 1 instead of looping indefinitely.
  - Added `this.timer = 0;` at the top of `HowlDogEvent.onStart(TickContext)` so reused instances start with a clean 60-tick duration.

## [1.7.24+1.21.11] - 2026-11-26

### Fixed
- **Baby Retaliation Target Filtering & Aggressive Puppy Provocation Damage Clamp** (`BabyBiteBackGoal`, `WolfFriendlyFireHelper`, `WolfMixin`) (BL-BD-050):
  - Fixed `BabyBiteBackGoal` passing `this.wolf` instead of `this.target` to `WolfFriendlyFireHelper`, which previously treated every tamed aggressive puppy as attacking itself and silently cancelled 100% of puppy retaliation hits while `BD_FRIENDLY_FIRE` was enabled.
  - Added `WolfFriendlyFireHelper.shouldCancelRetaliationDamage(...)` so aggressive puppies cleanly bite back owners, hostile mobs, wild/rival wolves, and Blood Feud rivals for `1.0F`, while protecting non-feud co-owned packmates when `BD_FRIENDLY_FIRE = true` and allowing pack hits when `BD_FRIENDLY_FIRE = false`.
  - Added `WolfMixin.betterdogs$clampProvocationDamage` (`@ModifyVariable` on `hurtServer` `amount`) and `WolfFriendlyFireHelper.shouldCancelDamage(wolf, source, amount)` so standing-owner direct melee provocation taps on `AGGRESSIVE` puppies are capped at `2.0f` HP (`MAX_AGGRESSIVE_BABY_PROVOCATION_DAMAGE`) with a `1.0f` non-lethal floor when `BD_FRIENDLY_FIRE = true`, while crouching owners, projectiles, non-aggressive/adult dogs, and `BD_FRIENDLY_FIRE = false` keep full vanilla behavior.

## [1.7.23+1.21.11] - 2026-11-23

### Fixed
- **Sitting Pose State Synchronization During Movement & AI Transitions** (`WolfSittingPoseHelper`, `PersonalityFollowOwnerGoal`, `WolfMixin`, `WolfMobMixin`) (BL-BD-069) *(Reported by Apeirohex on Discord)*:
  - Special thanks to `Apeirohex` on Discord for identifying and reporting wolves getting stuck visually seated while sliding, moving, or switching AI states!
  - Added single-purpose server-side synchronization (`WolfSittingPoseHelper`) in `WolfMixin.betterdogs$onTick` across Fabric and NeoForge to clear non-ordered sitting pose whenever a dog navigates, targets an enemy, or exceeds horizontal/vertical movement thresholds (preserving resting vertical gravity `-0.0784` and player-ordered/passenger/scoot sits with zero entity data spam while stationary).
  - Updated `WolfMobMixin.betterdogs$clearSittingPoseOnTarget` (`setTarget` tail hook), `WolfMixin.betterdogs$onHurtServer` (non-cancelled damage wake-up), `TamedWanderNearOwnerGoal.start()`, and `WanderlustGoal.start()` to clear unordered sitting poses cleanly upon combat or movement activation.
  - Guarded lazy resting entry in `PersonalityFollowOwnerGoal.stop()` via `WolfSittingPoseHelper.canEnterLazyRestingPose` and horizontal momentum zeroing `(0.0, dm.y, 0.0)`, and updated `WolfSeekWaterOnFireGoal`, `AvoidGhastFireballGoal`, `FleeExplodingHazardGoal`, and `WolfProjectileInterceptGoal` so unordered resting poses are never promoted into permanent player-ordered sits (`wasSitting`).

## [1.7.22+1.21.11] - 2026-11-23

### Fixed
- **Wild-Spawn Genetic Scale & Voice Pitch Persistence** (`WolfMixin`, `WolfPersistentData`) (BL-BD-071) *(Reported by @UnderscoreNash on GitHub Issue #14)*:
  - Special thanks to `@UnderscoreNash` for identifying and reporting the wolf size and voice pitch reset bug on GitHub Issue #14!
  - Initialized `WolfMixin.betterdogs$socialScale` at `0.0f` instead of `1.0f` and rolled wild wolves' genetic physical scale (`WolfScaleGeneticsHelper.generateWildWolfScale`) inside `betterdogs$onFinalizeSpawn` on the server across Fabric and NeoForge, syncing both `betterdogs$socialScale` and `Attributes.SCALE` (and derived `CanineGeneticsHelper.getModulatedVoicePitch` acoustic voice timbre).
  - Added a client-side guard to `WolfMixin.betterdogs$getSocialScale()` returning safe `1.0f` when uninitialized on clients before sync, while rolling and persisting via `betterdogs$setSocialScale(wildScale)` on server entities.
  - Sanitized `NaN`, non-positive (`<= 0`), and infinite float inputs to `1.0f` in `WolfMixin.betterdogs$setSocialScale`, `WolfPersistentData.writeToSaveData`/`writeToNbt`, and `WolfPersistentData.readSocialScaleFromSaveData`/`readSocialScaleFromNbt`, while preserving legacy `1.0f` saves missing `BetterDogsSocialScale`.

## [1.7.21+1.21.11] - 2026-11-19

### Fixed
- **Terrain-Safe Wolf Density-Boost Reinforcement Spawning (`WolfReinforcementSpawnHelper`, `WolfMixin`) (BL-BD-047)**:
  - Wired natural wolf density-boost reinforcement spawning (`BD_WOLF_SPAWN_DENSITY_BOOST` and `BD_WOLF_PACK_CLUSTER_SIZE`) into `WolfMixin.betterdogs$onFinalizeSpawn` via `WolfReinforcementSpawnHelper.tryTriggerDensityBoost(...)` across Fabric and NeoForge, restoring full multi-era parity with `26.x`.
  - Implemented independent per-wolf horizontal scatter (up to 4 attempts in `±8` blocks skipping `(0, 0)`), loaded-chunk guards (`hasChunkAt`) preventing `WorldGenRegion` / C2ME deadlocks, `MOTION_BLOCKING_NO_LEAVES` heightmap surface resolution within `|dy| <= 12` blocks, and bounded `+4..-4` local overhang floor fallback scans.
  - Enforced sturdy non-leaf floor validation, empty foot and head collision shapes, bounding-box clearance (`noCollision` with `0.20` XZ inflation), recursive `REINFORCEMENT` / non-null `groupData` exclusions, and strict rejection of fluids, fire, magma, campfires, powder snow, sweet berry bushes, cacti, cobwebs, and wither roses.

## [1.7.20+1.21.11] - 2026-11-19

### Fixed
- **Eliminated Inverted Aggressive Follow Teleport Clamping & Restored Catchup Parity (`PersonalityFollowOwnerGoal`, `WolfCatchupHelper`) (BL-BD-046)**:
  - Replaced the inverted `startDist > 16.0f -> 32.0f` clamp in `PersonalityFollowOwnerGoal.getTeleportThreshold()` with monotonic `calculateTeleportThreshold(startDist) = Math.max(startDist + 16.0f, 32.0f)`, restoring a full running catch-up window (`[25.0, 41.0)` blocks by default) before teleportation triggers.
  - Wired `PersonalityFollowOwnerGoal.calculateBaseStartDistance(Wolf)` to query `BetterDogsGameRules.getInt(...)` (`BD_AGGRO_FOLLOW_START`, `BD_PACI_FOLLOW_START`, `BD_NORMAL_FOLLOW_START`) with `ServerLevel.getGameRules()` priority and safe fallback preservation, added `recalcTimer` pathfinding throttling, removed the premature `navigation.stop()` inside `tick()` below `startDist`, and enforced `!isPassenger()`, `!isLeashed()`, and `!owner.isSpectator()` follow and teleport guards.
  - Lowered `BD_AGGRO_FOLLOW_START` / `aggressiveFollowStart` defaults from `50` to `25` blocks across `BetterDogsGameRules`, `BetterDogsConfig`, `BetterDogsCommand`, `YaclScreenHelper`, `WolfMixin`, `vanilla-outsider-better-dogs.json`, and `en_us`/`id_id` localizations (leaving combat chase distance `50` and detection range `20` untouched), and added `WolfCatchupHelper.getCatchupTeleportDistance(wolf, isFlying)` parity.

## [1.7.19+1.21.11] - 2026-11-18

### Fixed
- **Resolved Permanent Play Disqualification & Static UUID Heap Leaks (`SmallFightHelper`) (BL-BD-043)**:
  - Moved live entity play penalty, sparring cooldown, and hierarchy correction snap state to entity-first `WolfExtensions` storage (`SmallFightHelper`, `WolfMixin`) across Fabric and NeoForge, eliminating stale fallthrough to `PLAY_PENALTY_TRACKER` once penalty ticks reach `0` so dogs naturally regain play eligibility after their scuffle timeout.
  - Purged residual static UUID entries whenever live `Wolf` state is set, expired, or ticked down to `0` on server/headless worlds (preserving singleplayer client isolation), preventing unbounded static heap leaks on entity unload or death.
  - Bounded UUID-only headless fallback trackers (`PLAY_PENALTY_TRACKER`, `COOLDOWN_EXPIRY`, `ACTIVE_SESSIONS`, and synchronized `LAST_CORRECTION_DISCIPLINER`/`CORRECTION_SNAP_EXPIRY` pairs) to `MAX_TRACKED_UUID_ENTRIES = 1024` while preserving existing UUID test hooks and attacker-match guards.

## [1.7.18+1.21.11] - 2026-11-18

### Fixed
- **Morning Gifts Synchronized with Celestial Day Time & Bed Wake-Up (BL-BD-042)**:
  - Fixed an issue where `WolfGiftHelper.canDeliverGift` omitted the `isMorningOrWaking(level, owner)` time-of-day/wake-up gate and used raw integer division (`level.getDayTime() / 24000L`) for day counts across Fabric and NeoForge.
  - Added active daylight-cycle dimension checks (`hasDaylightCycle`) so non-skylight or fixed-time dimensions (such as the Nether and End) cleanly skip morning gift delivery without errors or gift spam.
  - Unified morning window and day-count math with `Math.floorMod` and `Math.floorDiv` (`getCelestialDayTime`, `calculateDayCount`, `isMorningOrWakingTicks`) to handle negative world times safely while preserving the once-per-day morning gift cooldown.

## [1.7.17+1.21.11] - 2026-11-18

### Fixed
- **Blood Feud Combat Resolution & Retaliation Deadlock (BL-BD-041)**:
  - Fixed an issue where a defending dog in a Blood Feud could not damage the aggressor because friendly-fire protection cancelled all counter-attacks from non-initiating wolves.
  - Implemented bidirectional blood feud damage exemption in `WolfFriendlyFireHelper` so both the initiator and defending target can inflict combat damage and conclude feuds naturally across Fabric and NeoForge.
  - Preserved full friendly-fire protection and lethal health clamping for all non-feuding co-owned packmates and third-party bystanders.

## [1.7.16+1.21.11] - 2026-11-16

### Fixed
- **Restored Full Vanilla-Client Dedicated Server Compatibility (BL-BD-064)**:
  - Special thanks to `QienSnowpoff` for identifying and reporting dedicated server desyncs when unmodded vanilla clients join modded servers!
  - **Dynamic Sound Event Decoupling**: Removed static `BuiltInRegistries.SOUND_EVENT` registration to prevent registry synchronization freezes on unmodded clients. Implemented dual sound routing in `WolfHowlAudioHelper`: sends direct variable-range sound packets to Better Dogs clients, and gracefully falls back to pitched-down vanilla baby wolf whines (`[0.50f, 0.80f]`) for vanilla clients.
  - **Capability Handshake**: Added `BetterDogsClientCapPayload` (`betterdogs:client_audio_cap`) clientbound play payload and receiver across Fabric and NeoForge for zero-overhead client mod detection via standard channels and local singleplayer addresses.
  - **Synced Entity Data & Mixin Hygiene**: Removed `BETTERDOGS$DATA_SUBDUED` and `BETTERDOGS$DATA_SPECTATOR_WAGGING` `EntityDataAccessor` slots and `WolfRendererMixin`, preserving internal tick logic, personality state, and NBT saves while eliminating entity tracker crashes on vanilla clients.
  - **Translatable Text Resilience**: Converted server-sent player notification components across `DogCommandManager` and `WolfInteractMixin` to `Component.translatableWithFallback` matching `en_us.json`, preventing untranslated translation key popups on unmodded clients.
  - **Advancement Fallbacks & Subtitles**: Added `"fallback"` text across all 15 husbandry advancement JSON definitions and added `"subtitles.betterdogs.entity.wolf.howl"` subtitle localization.

## [1.7.15+1.21.11] - 2026-11-15

### Fixed
- **Friendly-Fire GameRule Fallback Hardening & Toggle Regression Suite (`BL-BD-063`)**:
  - Aligned `WolfFriendlyFireHelper.shouldCancelDamage(...)` with explicit `boolean friendlyFireEnabled` gating before owner, Blood Feud, and packmate evaluation, and hardened `BetterDogsGameRules.getBoolean(...)` so missing or unavailable server `GameRules` always fall back safely to `fallback` (`true`).
  - Expanded `FriendlyFireTest` and `PackCivilWarImmunityTest` with live toggled `GameRuleMap` (`true` vs `false`), unavailable-`GameRules` fallback, and source contract assertions.

## [1.7.14+1.21.11] - 2026-11-14

### Fixed
- **Pacifist Defensive Retaliation AI** `HurtByTargetGoal.start()` **Wipe & 24m Tether Fixes** (BL-BD-062) *(Reported by Night Dragon(Jasmine) on Discord)*:
  - Special thanks to `Night Dragon(Jasmine)` for reporting Pacifist defensive retaliation behavior on Discord!
  - Overrode `start()` in `PacifistRevengeGoal` to preserve the validated owner-defense attacker across `super.start()`, preventing vanilla `HurtByTargetGoal.start()` from silently wiping `wolf.getTarget()` back to `null` whenever only the owner was struck, and rallying nearby non-Pacifist standing co-owned adult packmates within `16.0` blocks (`alertNearbyPackmates`).
  - Enforced the `24.0`-block (`576.0` squared) owner-defense tether identically in both `canUse()` and `canContinueToUse()` to eliminate 1-tick goal thrash loops at range boundaries while allowing self-defense when the owner is offline (`getOwner() == null`).
  - Added missing `!isAlive()`, `isInSittingPose()`, and `betterdogs$isSittingManually()` defender guards, `stop()` target/state cleanup, and `getSensing() == null` headless safety while keeping Creeper, domestic discipline (`AdultDisciplineHelper`), and co-owned civil-war immunity intact.

## [1.7.13+1.21.11] - 2026-11-14

### Fixed
- 🛡️ **Offline Owner UUID Ownership Parity & Wild Wolf `null == null` Immunity Fixes (`BL-BD-055`)**:
  - Eliminated remaining live `getOwner()` and `isOwnedBy()` ownership bypasses across `PacifistRevengeGoal`, `WolfFriendlyFireHelper`, `WolfProjectileInterceptGoal`, `OwnerHurtByTargetGoalMixin`, `SmallFightHelper`, `PlayChoreographyHelper`, and `WolfNemesisHelper` so co-owned tamed dogs stay protected when owners are offline or in another dimension.
  - Hardened `WolfFriendlyFireHelper.shouldCancelDamage()` to protect both direct and indirect co-owned packmate hits and UUID-matched owner hits, corrected the `bd_friendly_fire_protection` default-`true` polarity guard, rejected non-living environmental `null`/`null` damage sources, and preserved the `BL-BD-041` Blood Feud bypass.
  - Enforced strict tamed + UUID ownership checks in `WolfProjectileInterceptGoal.isHostileShooter()` and `PlayChoreographyHelper.isValidPlayPartner()` to prevent `null == null` wild wolf matches.
  - Added offline owner UUID killer and pack-broadcast matching in `WolfNemesisHelper.recordNemesis()`.

## [1.7.12+1.21.11] - 2026-11-13

### Fixed
- 🛡️ **Offline & Cross-Dimension Pack Co-Ownership Immunity Restored (`BL-BD-053`)**:
  - Fixed `PackAudienceHelper.isCoOwned()` relying exclusively on live entity owner references (`getOwner()`), which dropped Pack Civil War Immunity and domestic discipline owner checks whenever the owner was offline or in another dimension.
  - Updated `isCoOwned()` to enforce tamed status on both wolves and compare persistent owner UUIDs via `PlayChoreographyHelper.getOwnerUUID()`, while rejecting untamed wild wolves and `null == null` matches.

## [1.7.11+1.21.11] - 2026-11-05

### Fixed
- 🐺 **Untamed Wild Wolves Wandering & Roaming AI Restored (BL-BD-040)**:
  - Fixed an issue where natural wild wolves and wild pack leaders in the world became completely immobile statues after spawning due to custom goal registration unconditionally stripping `WaterAvoidingRandomStrollGoal`.
  - Implemented `WildWolfWanderGoal` restoring vanilla-parity ambient wandering for untamed wolves.
  - Ensured seamless dynamic goal deactivation when tamed, seamlessly transitioning to `TamedWanderNearOwnerGoal` with zero stroll duplication or conflicts.

## [1.7.10+1.21.11] - 2026-11-05

### Fixed
- 🐶 **Multi-Puppy Litter Sibling Taming & Ownership Inheritance (BL-BD-039)**:
  - Fixed an issue where extra sibling puppies in litters larger than 1 spawned untamed, unowned, and frozen in place.
  - Sibling puppies now inherit full taming status, owner reference, and blended collar colors deterministic of their parents.
  - Ensured wild wolves breeding preserves 100% untamed parity with zero owner or collar assignments.

## [1.7.9+1.21.11] - 2026-11-05

### Fixed
- 🐺 **Chorus Howl Follower Response & Double Sound Fix (BL-BD-038)**:
  - Resolved unreachable chorus howl follower logic by adding `canJoinHowl()` gating and removing blocking tick requirements.
  - Resolved double sound playback bug by cleanly separating initiator howling in `start()` from follower harmonic response, eliminating duplicate sound and advancement calls in `canUse()`.
  - Added quiet-howler and guarding state filters to chorus candidate discovery, ensuring ineligible dogs never retain active howling ticks.

## [1.7.8+1.21.11] - 2026-11-04

### Fixed
- 🐾 **Tamed Pack Clumping Freeze Resolved (BL-BD-036)**:
  - Fixed an infinite per-tick idle loop in TamedWanderNearOwnerGoal where 10 failed random stroll candidates caused the goal to return 
ull, freezing all co-owned dogs in place.
  - Implemented directed fallback navigation towards the owner within reach, guaranteeing dogs always receive a valid destination and wander naturally.
- 💨 **Overlapping Wolf Push Physics Separation (BL-BD-037)**:
  - Added an overlap separation guard (< 1.5 blocks) to WolfPushMixin, allowing vanilla entity collision physics to continuously separate overlapping dogs on flat ground.
  - Preserved cliff-safety edge protection for standing dogs beyond the immediate collision boundary.
- ✨ **Play Choreography Frequency & Particle Cooldown (BL-BD-049)**:
  - Wired d_play_choreography_frequency (default: 2400 ticks / 2 min) into PlayChoreographyHelper, OrbitSparringGoal, and PlayChaseGoal.
  - Added post-play cooldown tracking on participating dogs, terminating the non-stop 2-second loop of tag chases, orbit sparring, and happy villager particle bursts.

## [1.7.7+1.21.11] - 2026-11-04

### Added
- ⚙️ **Configurable Sparring Frequency & Probability (BL-BD-035)**:
  - Added new GameRule `bd_dog_play_fight_frequency` (default: 400 ticks / ~20s, range: 0–72000 ticks) controlling base initiation check interval.
  - Added new GameRule `bd_dog_play_fight_chance` (default: 100%, range: 0–100%) controlling initiation success probability.
  - Setting either `bd_dog_play_fight_frequency` or `bd_dog_play_fight_chance` to `0` cleanly disables sparring with zero-crash bound protection.
  - Full synchronization with `BetterDogsConfig`, YetAnotherConfigLib (YACL) GUI screens, and Brigadier `/betterdogs get/set` command suite with tab completions.

### Fixed
- 🛡️ **Pack Infighting Civil War Immunity (BL-BD-035)**:
  - **Domestic Dispute Muzzle**: Silenced vanilla `alertOthers()` alarm cascades between co-owned tamed dogs during hierarchy snaps and playful sparring.
  - **Root Target Gatekeeper**: Intercepted and blocked `Mob.setTarget()` from acquiring co-owned tamed packmates as combat targets unless bound to a Blood Feud vendetta.
  - **Pacifist Revenge Protection**: Ensured Pacifist personality dogs never trigger retaliation or alert alarms against co-owned packmates when nipped.
  - **Social Targeting Confinement**: Confined `SocialAction.PLAY_FIGHT` strictly to tracked social targets, preventing cascading domino pack massacres.

## [1.7.6+1.21.11] - 2026-10-30

### Added
- 🛡️ **5-Pillar Testing & Runtime Verification (BL-BD-018 - Step 2)**: Pillars 2, 3 & 4 Verification Harness.
  - Pillar 2 Concurrency Load Harness: Verified lock-free thread safety under 50,000 concurrent operations across personality UUID rolling, ballistic intercept trajectory prediction, Brigadier command suggestions, and genetics stat inheritance.
  - Pillar 3 Brigadier AST & Permission Contract: Headless validation of root /betterdogs and alias /bd command trees, full subcommand routing, and operator permission guards.
  - Pillar 4 Headless Simulation GameTests: Verified GameRule registration lifecycle, null-level fallback getters, anti-one-shot damage mitigation clamping, and 10-generation genetics bounds.

## [1.7.5+1.21.11] - 2026-10-24

### Added
- 🛡️ **Ballistic Interceptor (BL-BD-021 - Step 6)**: Multi-Era Parity Verification & Full Production Release.
  - Verified 5-Pillar testing suite: mathematical intercept fuzzing, concurrency load, dynamic GameRule AST bindings, and Knot runtime sidedness.
  - Full multi-era parity across all 6 version anchors (1.20.1, 1.21.1, 1.21.11, 26.1.2, 26.2, 26.3).

## [1.7.4+1.21.11] - 2026-10-24

### Added
- 🛡️ **Ballistic Interceptor (BL-BD-021 - Step 5)**: Heroic Sacrifice Damage Routing, Anti-One-Shot Protection & Sensory Polish.
  - Anti-One-Shot Protection: Guardian dogs absorbing fatal projectile damage intended for their low-health owner are clamped to 1.0 HP rather than dying instantly, provided their health was >= 3.0 HP.
  - Applied 20-tick post-intercept invulnerability buffer to allow dog recovery.
  - Wolf armor durability degradation: Intercepted projectile impact damages worn wolf armor rather than flesh.
  - Sensory Feedback: Block sound cues (`SHIELD_BLOCK`) and critical spark particles (`CRIT`) confirm successful ballistic interception.

## [1.7.3+1.21.11] - 2026-10-24

### Added
- 🛡️ **Ballistic Interceptor (BL-BD-021 - Step 4)**: AI Goal Registration in WolfMixin.
  - Registered `WolfProjectileInterceptGoal` at Priority 1 in custom wolf goals.
  - Intercept routine seamlessly co-exists with existing high-priority avoidance and protective survival goals.

## [1.7.2+1.21.11] - 2026-10-24

### Added
- 🛡️ **Ballistic Interceptor (BL-BD-021 - Step 3)**: Canine Intercept AI Goal Implementation.
  - Implemented `WolfProjectileInterceptGoal`: Priority `1` bodyguard AI goal scanning 14m sphere around owner for incoming hostile projectiles.
  - Emergency unseat scramble: Sitting guardian dogs dynamically break sitting posture if within 2.5m of low-health owner to execute life-saving interceptions.
  - Sprint & Leap Maneuvre: 1.6x sprint speed navigation towards calculated intercept coordinate with explosive 3D hop impulse (`dx * 0.45`, `0.35` vertical boost) when within 3m and <= 6 ticks to impact.

## [1.7.1+1.21.11] - 2026-10-24

### Added
- 🛡️ **Ballistic Interceptor (BL-BD-021 - Step 2)**: Dynamic GameRules, Config Synchronization & Localization.
  - Added `betterdogs:bd_projectile_intercept` (default: `true`) to toggle canine projectile interception.
  - Added `betterdogs:bd_interceptor_owner_health_threshold` (default: `10` HP / 5 hearts) defining owner health threshold for heroic interceptions.
  - Omni-channel Brigadier & translation keys with aliases (`projectileIntercept`, `interceptorOwnerHealthThreshold`) across all version anchors.

## [1.7.0+1.21.11] - 2026-10-24

### Added
- 🎯 **Ballistic Interceptor (BL-BD-021 - Step 1)**: Trajectory Intercept Mathematical Solver & Disposition Affinity.
  - Closed-form Time of Closest Approach (TCA) 3D raycast solver calculating incoming projectile threats targeting the owner.
  - Cylinder collision detection against owner bounding box (r ≤ 1.25m, Δy in [-0.5, 2.0]m) with bounded reaction lookahead.
  - Pre-impact interception waypoint calculation (P_intercept = P_proj + max(0.0, τ - 1.0) · V).
  - Deterministic canine archetype defense affinities: Guardian (85%), Fearless (75%), Adventurer (40%), Playful (20%), Glutton (15%), Lazy (5%).

## [1.6.0+1.21.11] - 2026-10-24

### Added
- ☄️ **Ballistic Evasion Reflex (BL-BD-020)**: Athletic canines now dynamically calculate trajectories of incoming heavy ballistic projectiles (Ghast fireballs, Blaze fireballs, Wither skulls) and perform agile lateral dodge hops before impact.
- 🦘 **Emergency Scramble for Sitting Dogs**: Sitting dogs in direct incoming projectile trajectories (d_⟂ ≤ 1.5m, τ ≤ 20 ticks) break posture to perform an emergency scramble jump to safety, safely returning to their sitting pose once danger has passed.
- 🛡️ **Intelligent Cliff & Lava Hazard Avoidance**: Lateral dodge calculations evaluate ground safety at the landing destination, automatically inverting the dodge impulse if one side is blocked by lava, fire, or sheer cliffs.
- 💨 **Sensory Cues & Archetype Nuance**: Dodges are punctuated by crisp puff particles and vocal cues. Courageous **Fearless** dogs pant with athletic confidence rather than panic-whining.
- ⚙️ **Dynamic GameRules**: Fully customizable via `betterdogs:bd_ballistic_evasion_enabled`, `betterdogs:bd_evasion_reaction_ticks`, and `betterdogs:bd_evasion_lateral_impulse`.

## [1.5.0+1.21.11] - 2026-10-23

### Added
- Canine Explosive Reflex: dogs detect primed TNT, end crystals, and swelling creepers, sprinting away at 1.7x speed (BL-BD-006).
- Emergency Blast Scramble: sitting dogs break posture to evade explosions within 4 blocks and safely return to sitting after danger clears.
- Dynamic GameRules: etterdogs:bd_canine_explosive_reflex_enabled, etterdogs:bd_hazard_flee_radius, etterdogs:bd_flee_speed_multiplier.

## [1.4.0+1.21.11] - 2026-10-23

### Added
- 🐾 **Extensible Canine Personality Archetypes (BL-BD-013)**: Implemented 6 distinct canine personality archetypes governing AI priority, roaming boundaries, threat responses, and baseline stat scaling:
  - **Guardian**: Defensive sentinel that vigilantly guards its owner and prioritizes close-range threats.
  - **Playful**: Highly energetic pup with extra sprint speed (+15%), enthusiastic zoomies, and frequent sparring invitations.
  - **Adventurer**: Inquisitive scout with an extended 16-block roaming radius, high stamina, and exploration sniffing.
  - **Glutton**: Food-focused dog that begs frequently and swiftly scarfs down dropped treats.
  - **Lazy**: Relaxed hearth companion that stays within 4 blocks of its owner, sleeps near fires and beds, and takes its time standing up.
  - **Fearless**: Courageous protector completely immune to creeper panic and explosion flee reflexes.
- 🎲 **Deterministic UUID Hashing & Distribution Modes**: Dogs deterministically roll their personality archetype based on 64-bit UUID hashing with splitmix64 mixing. Controlled via dynamic GameRules `bd_personality_archetypes_enabled` and `bd_personality_distribution_mode` (Balanced 1/6 uniform or Guardian-heavy weighted).
- 💾 **Dual-Layer Persistence**: Archetype data is seamlessly stored across both entity save data (`betterdogs:canine_archetype`) with safe fallback to Guardian.
- 🌐 **Comprehensive Localization**: Added translatable names, descriptions, and GameRule entries for all 6 canine archetypes in `en_us.json`.

## [1.3.0+1.21.11] - 2026-10-21

### Added
- 🧬 **Canine Physical Genetics Suite (BL-BD-012)**: Introduced dynamic physical breeding genetics modeled after equine inheritance. Offspring inherit movement speed, max health, and physical scale from parents via intermediate Gaussian distributions ((parent_1 + parent_2) / 2 + N(0, σ²)) with saturated bounds.
- 📐 **Dynamic Physical & Hitbox Scaling**: Wolves feature persistent `generic.scale` attributes varying between 0.70x and 1.30x (configurable via `bd_wolf_min_scale_percent` and `bd_wolf_max_scale_percent`), with dynamic hitbox synchronization so miniature dogs fit in tight crawlspaces while giant mastiffs block wide paths.
- 🔊 **Acoustic Scale Pitch Timbre Modulation**: Dog vocalizations (barking, whining, growling, howling) dynamically adjust pitch inversely proportional to scale (pitch = base / √(scale)), granting deep resonant booms to towering hounds and bright, squeaky barks to lap dogs.
- 🔍 **Genetics Inspection Command Suite**: Added `/bd inspect` and `/betterdogs inspect` allowing players to examine their dogs' physical genetic stats (scale, movement speed, current/max health, and acoustic timbre factor).
- ⚙️ **Configurable GameRules & Parameters**: Added `betterdogs:bd_dog_genetics_enabled` and `betterdogs:bd_max_scale_deviation` GameRules with full backward-compatible translation aliases.

## [1.2.0+1.21.11] - 2026-10-19

### Added
- 🐕 **Dog Play Choreography AI Suite**: Tamed co-owned dogs of the same pack now engage in coordinated play routines including follow-the-leader chase loops, synchronized zoomies, and circular orbit sparring.
- 🔄 **Safe Vector Navigation & Orbit Sparring**: Playful dogs calculate smooth circular orbit trajectories around their play partner with automatic cliff edge, lava, fire, and thermal hazard avoidance.
- ⚙️ **Configurable Play Choreography Controls**: Added GameRules `betterdogs:bd_dog_play_choreography_enabled`, `betterdogs:bd_play_choreography_frequency`, and `betterdogs:bd_max_play_distance` alongside config file options.

## [1.1.2+1.21.11] - 2026-10-19

### Fixed
- 🐛 **GameRule Identifier Crash Resolution**: Fixed illegal character crashes in GameRule registration by standardizing all identifiers to valid lowercase namespaced keys.

### Fixed
- 🐺 **Safe Teleportation & Crash Resolution (GitHub Issue #8)**: Fixed a server crash (`NoSuchMethodError: Wolf.randomTeleport`) during owner-follow teleportation by introducing `WolfTeleportHelper` and replacing unsafe vanilla calls with ground-traced safe teleportation bounds.

## [1.1.0+1.21.11] - 2026-10-03

### Added
- 🐕 **Harmless Pack Play Sparring AI Suite**: Tamed co-owned dogs of the same pack can now initiate safe, playful sparring sessions featuring playful circles, dynamic pouncing, spectator dog reactions, and tail-wagging.
- 🐺 **Adult Discipline & Hierarchy Correction Snap**: Calm adult dogs deliver non-lethal hierarchy correction snaps (0.5 hearts to adults, 0 damage to puppies with gentle growl) when pounced upon excessively (3-5 pounces), silencing pack alerts and suppressing retaliation.
- ⏱️ **Play Timeout Penalties & Mood Postures**: Disciplined dogs receive a 10-minute play timeout penalty, adopting a subdued tail posture and emitting gentle submissive whines when petted.
- 🍖 **Comforting Treat Soothing**: Feeding disciplined dogs comforting treats (bones, cooked/raw meats) soothes their mood and reduces timeout penalties by up to 10% per treat.
- 👥 **Pack Audience Reactions**: Nearby packmate dogs within 6 blocks spectate sparring matches with excited tail wags.
- 🏆 **Advancements & GameRules**: Added `Roughhousing` and `Know Your Place` husbandry advancements, accompanied by `betterdogs:dogPlayFighting` and `betterdogs:playPenaltyMinutes` GameRules.

## [1.0.94+1.21.11]
### Added
- 🏛️ **Dasik Library Integration** (`dasik-library-1.0.0+1.21.11`):
  - Wired `DynamicGameRuleManager` in `BetterDogsGameRules.java` for dynamic registration and unified access.
  - Connected `SocialLinks` in `BetterDogsCommand.java` for support and community links.
  - Linked `GeneticsEngine` and `EntityGenetics` in `WolfGeneticsHelper.java` for unified genetics foundation.

### Added
- 🌐 **Italian (`it_it`) Localization & Player Guide (11-Language Suite Complete)**:
  - Added complete `assets/betterdogs/lang/it_it.json` matching all 653 translation keys.
  - Added localized player guide in `Doc/Players/index_it_it.md`.

## [1.0.88+1.21.11]
### Added
- 🌐 **Korean (`ko_kr`) Localization & Player Guide**:
  - Added complete `assets/betterdogs/lang/ko_kr.json` matching all 653 translation keys.
  - Added localized player guide in `Doc/Players/index_ko_kr.md`.

## [1.0.87+1.21.11]
### Added
- 🌐 **French (`fr_fr`, `fr_ca`) Localization & Player Guide**:
  - Added complete `assets/betterdogs/lang/fr_fr.json` and `fr_ca.json` matching all 653 translation keys.
  - Added localized player guide in `Doc/Players/index_fr_fr.md`.

## [1.0.86+1.21.11]
### Added
- 🌐 **Japanese (`ja_jp`) Localization & Player Guide**:
  - Added complete `assets/betterdogs/lang/ja_jp.json` matching all 653 translation keys.
  - Added localized player guide in `Doc/Players/index_ja_jp.md`.

## [1.0.85+1.21.11]
### Added
- 🌐 **Portuguese (`pt_br`, `pt_pt`) Localization & Player Guide**:
  - Added complete `assets/betterdogs/lang/pt_br.json` and `pt_pt.json` matching all 653 translation keys.
  - Added localized player guide in `Doc/Players/index_pt_br.md`.

## [1.0.84+1.21.11]
### Added
- 🌐 **German (`de_de`) Localization & Player Guide**:
  - Added complete `assets/betterdogs/lang/de_de.json` matching all 653 translation keys.
  - Added localized player guide in `Doc/Players/index_de_de.md`.

## [1.0.83+1.21.11]
### Added
- 🌐 **Spanish (`es_es`, `es_mx`) Localization & Player Guide**:
  - Added complete `assets/betterdogs/lang/es_es.json` and `es_mx.json` matching all 653 translation keys.
  - Added localized player guide in `Doc/Players/index_es_es.md`.

## [1.0.82+1.21.11]
### Added
- 🌐 **Russian (`ru_ru`) Localization & Player Guide**:
  - Added complete `assets/betterdogs/lang/ru_ru.json` matching all 653 translation keys.
  - Added localized player guide in `Doc/Players/index_ru_ru.md`.

## [1.0.81+1.21.11]
### Added
- 🌐 **Traditional Chinese (zh_tw, zh_hk) Localization & Player Guide**:
  - Added complete ssets/betterdogs/lang/zh_tw.json and zh_hk.json matching all 653 translation keys.
  - Added localized player guide in Doc/Players/index_zh_tw.md.

## [1.0.80+1.21.11]
### Added
- 🌐 **Simplified Chinese (zh_cn) Localization & Player Guide**:
  - Added complete ssets/betterdogs/lang/zh_cn.json matching all 653 translation keys.
  - Added localized player guide in Doc/Players/index_zh_cn.md.

## [1.0.79+1.21.11]
### Added
- 🌐 **Indonesian (id_id) Full Parity Localization & Player Guide**:
  - Synchronized complete ssets/betterdogs/lang/id_id.json matching all 653 translation keys with zero untranslated strings.
  - Added localized Indonesian player guide in Doc/Players/index_id_id.md.
  - Stripped legacy UTF-8 BOM encoding for pure standard UTF-8 compliance.

## [1.0.78+1.21.11] - 2026-08-22
### Added
- 🍖 **Hoover / Ground Food Scavenger Quirk (`WolfDispositionHelper.java` & `EatGroundFoodGoal.java`)**:
  - Implemented the Hoover behavioral quirk where dogs eagerly scavenge dropped food items from the ground even when at 100% full health.
  - **Base Personality Rates**: Aggressive (70%), Normal (35%), Pacifist (10%) with [-100%, +100%] UUID variance offset.
  - **Digestion Cooldown**: Enforced a 160 ticks (8 seconds) cooldown between ground food snacks at full health to prevent vacuuming item stacks.
  - **Posture Safety**: Fully respects sitting commands (`isOrderedToSit()`); seated dogs will never break posture.

## [1.0.77+1.21.11] - 2026-08-22
### Changed
- 🧬 **Full-Spectrum [-100%, +100%] UUID Behavioral Variance** (`WolfDispositionHelper.java`):
  - Expanded individual dog UUID offset range to [-100%, +100%] (clamped to [0%, 100%]).
  - Applied base personality values:
    - **Fetch Reluctance**: Aggressive (10%), Normal (30%), Pacifist (60%).
    - **Storm Fearlessness**: Aggressive (80%), Normal (40%), Pacifist (10%).
    - **Quiet Howling**: Aggressive (10%), Normal (25%), Pacifist (60%).

## [1.0.76+1.21.11] - 2026-08-22
### Changed
- 🧬 **Additive Modifier Behavioral Quirk Model** (`WolfDispositionHelper.java`):
  - Implemented additive modifier variance model with wide personality spread:
    - **Fetch Reluctance**: Aggressive (0–5%), Normal (3–18%), Pacifist (15–45%).
    - **Storm Fearlessness**: Aggressive (90–100%), Normal (10–35%), Pacifist (0–15%).
    - **Quiet Howling**: Aggressive (0–10%), Normal (5–30%), Pacifist (25–65%).
  - Combined personality baseline percentages with deterministic UUID offsets (±10% to ±20%).

## [1.0.75+1.21.11] - 2026-08-22
### Added
- 🧬 **Personality + UUID Seeded Behavioral Variance** (`WolfDispositionHelper.java`):
  - Deterministically seeded individual behavioral nuances using 64-bit bit-mixing hashing over `UUID` + `WolfPersonality` + behavior salt (zero NBT storage).
  - ~5% of dogs are organically reluctant to fetch sticks; non-fetchers either curiously tilt their heads (`setIsInterested(true)`) or naturally ignore nearby thrown sticks.
  - ~10% of dogs are naturally fearless during thunderstorms, bypassing storm panic and whimpering.
  - ~15% of dogs are quiet observers who refrain from participating in nocturnal group howling choruses.

## [1.0.74+1.21.11] - 2026-08-22
### Changed
- ✨ **Subtle Particle Feedback for Fetch & Gift Delivery (`WolfFetchHelper.java`, `WolfGiftHelper.java`)**:
  - Reduced excessive happy villager particle burst when dogs return fetched sticks from 6 to a subtle 2 particles with tight spread (`0.15`) and gentle velocity (`0.02`).
  - Reduced morning scavenged gift delivery particle burst from 8 to 2 subtle particles, adhering to Vanilla Outsider aesthetic standards.

## [1.0.73+1.21.11] - 2026-08-18
### Fixed
- 🖼️ **Mod Icon Asset Restoration**:
  - Restored `assets/vanilla-outsider-better-dogs/icon.png` and mirrored it to `assets/betterdogs/icon.png`, resolving the blank default cube icon issue in Fabric Loader and Modrinth launcher.

## [1.0.72+1.21.11] - 2026-08-18 [YANKED - MISSING MOD ICON]
### Removed
- 🧹 **Obsolete Asset Namespace Cleanup**:
  - Purged legacy `assets/vanilla-outsider-better-dogs/` folder to optimize JAR distribution size and eliminate asset duplication.
  - Normalized `assets/betterdogs/lang/en_us.json` to clean 2-space indentation.

## [1.0.71+1.21.11] - 2026-08-18
### Changed
- ⚡ **Hot-Path Zero-Allocation Optimizations (`WolfSafetyMixin.java`, `WolfGuardGoal.java`)**:
  - Replaced intermediate `Vec3` lookahead allocations with direct primitive coordinate math (`Mth.floor`) in cliff safety loops.
  - Replaced `new AABB(guardPos).inflate(4.0)` with direct coordinate `AABB` instantiation in the Pacifist guard soothing aura loop.

## [1.0.70+1.21.11] - 2026-08-18
### Added
- 🥩 **Autonomous Ground Feeding Merit Tracking & Advancement** (`EatGroundFoodGoal.java`):
  - Pre-filtered disliked/refused food items during ground food entity search scans.
  - Tracked feeding count (`feedCount`) on dogs consuming dropped food from the ground.
  - Added treat affinity rolling, zoomies trigger (120 ticks), and advancement dispatch (`favorite_treat`, `zoomies`) to the dog's online owner upon eating dropped favorite treats.

## [1.0.69+1.21.11] - 2026-08-18
### Fixed
- 📜 **Adoption Flow Polish & 6D Interaction Guarding (`WolfAdoptionHelper.java`, `WolfInteractMixin.java`)**:
  - Enforced strict `InteractionHand.MAIN_HAND` debounce across all adoption validation predicates and interaction handlers.
  - Required `Shift + Right-Click` with Paper for cancelling adoption listings, preventing empty-handed shift-click petting from accidentally cancelling adoption status.

## [1.0.68+1.21.11] - 2026-08-18
### Added
- 🐺 **Harmonic Chorus Howl Audio Polish** (`WolfHowlHelper.java`):
  - Implemented randomized harmonic pitch variations (0.85F to 1.20F) for cascading pack chorus howls with native `SoundEvents.WOLF_HOWL`.

## [1.0.67+1.21.11] - 2026-08-17
### Fixed
- 🛡️ **Aggressive Target Goal Creeper Suicide Prevention** (`AggressiveTargetGoal.java`):
  - Bound target predicate in constructor to filter out Creepers (suicide prevention) and Ghasts (unreachable flight) before target evaluation.
  - Tethered aggressive monster engagement within the owner's detection radius (`bd_aggro_detect_range`, default 16 blocks).

## [1.0.66+1.21.11] - 2026-08-17
### Fixed
- 🐾 **Post-Taming Personality Stat Re-Application (`TamableAnimalMixin.java`, `WolfAdoptionHelper.java`)**:
  - Prevented vanilla tame health reset from clobbering personality attributes (`MAX_HEALTH`, `ATTACK_DAMAGE`, `MOVEMENT_SPEED`, `SCALE`) upon taming.
  - Fully restored newly tamed dog health to 100% of its personality max health upon successful taming.
  - Enhanced adoption flow to re-apply personality stats and automatically un-sit the dog (`wolf.setOrderedToSit(false)`).

## [1.0.65+1.21.11] - 2026-08-17
### Added
- 📐 **Visual Entity Scaling Synchronization (`WolfPersonalityStatHelper.java`, `WolfMixin.java`)**:
  - Bound genetic physical scale directly to vanilla `Attributes.SCALE`, seamlessly syncing hitbox and visual model rendering on 1.21.11.

## [1.0.64+1.21.11] - 2026-08-17
### Fixed
- 🐕 **Multi-Puppy Litter Spawning & Co-Parent Inheritance Fix (`WolfLitterHelper.java`, `CommandSuggestionsHelper.java`)**:
  - Fixed coordinate calculation for extra litter siblings (puppies 2–4): siblings now spawn in a safe ±0.4-block cluster adjacent to `parentA` rather than (0, 0, 0) in the void.
  - Implemented 50/50 co-parent collar color inheritance: extra puppies roll a 50% chance to inherit Parent A's collar dye and 50% chance to inherit Parent B's collar dye.
  - Linked wild puppy pack hierarchy: untamed puppies seamlessly inherit their mother's pack leader UUID upon birth.
  - Cleaned up wildcard imports in `CommandSuggestionsHelper.java`.

## [1.0.63+1.21.11] - 2026-08-17
### Fixed
- 🐾 **Petting & Guard Mode Interaction Disentanglement (`WolfGuardHelper.java`, `WolfPettingHelper.java`, `WolfInteractMixin.java`)**:
  - Re-mapped Guard Mode sentinel post toggling to strictly require holding a **Bone** (`Items.BONE`) while sneaking, consuming 1 Bone per toggle (with creative bypass).
  - Activating Guard Mode now automatically un-sits the dog (`wolf.setOrderedToSit(false)`) so it immediately begins its designated territory patrol.
  - Shift + Right-Click with an **Empty Hand** is now exclusively reserved for intimate human-canine interactions (petting, clearing anger, soothing thunderstorm anxiety).
  - Added a 20-tick (1-second) anti-spam debounce on petting to prevent audio and particle spam when holding right-click.

## [1.0.62+1.21.11] - 2026-08-16
### Added
- 🌍 **Expanded Biome Spawning & Dynamic Climate Variants (`BetterDogsSpawning.java`, `WolfCoatVariantHelper.java`)**:
  - Registered wild wolf spawning across expanded biomes (Plains, Savanna, Savanna Plateau, Windswept Savanna, Badlands, Wooded Badlands, Eroded Badlands, Meadow) using Fabric Biome API (`BiomeModifications.addSpawn`).
  - Integrated dynamic climate coat variant resolution (`WolfCoatVariantHelper`): Savanna packs spawn as Spotted, Badlands packs as Striped/Rusty, Plains/Meadow as Woods/Pale, with a 10% stray diversity roll.
  - Implemented dynamic climate-personality trait biasing and immediate spawn-time wild pack cluster synchronization, electing dominant Alpha leaders and linking pack follower UUIDs.
- Added automated test suite `WolfSpawnTest`.

## [1.0.61+1.21.11] - 2026-08-16
### Fixed
- 🚨 **Resolved Startup Crash (Superclass Mixin Target Mismatch)**:
  - Removed illegal `@Inject(method = "doHurtTarget")` from `WolfMixin.java` which failed Knot Mixin class transformation at bootstrap because `Wolf` does not declare `doHurtTarget` (it is inherited from `Mob.class`).
  - Moved the `4.0 HP` sustenance kill healing cleanly inside `HuntWhenHurtGoal.java` in pure Java, guaranteeing 100% crash-free bootstrap.
  - Supersedes yanked versions `1.0.56+1.21.11` through `1.0.60+1.21.11`.

## [1.0.60+1.21.11] - 2026-08-16 [YANKED / BROKEN ON STARTUP]
### Added
- 🌲 **Wanderlust Roaming AI** (`WanderlustGoal.java`):
  - Tamed dogs occasionally experience spontaneous exploratory wandering surges (1 in 400 calm ticks, lasting 10 seconds / 200 ticks).
  - Explores the surrounding environment safely within an expanded 28-block perimeter from their owner.
  - Strictly respects sit commands, leash state, guard mode, and cancels immediately if threats arise or owner moves beyond 32 blocks.
- Added automated test suite `WanderlustTest`.

## [1.0.59+1.21.11] - 2026-08-16 [YANKED / BROKEN ON STARTUP]
### Added
- ⚔️ **Wild Wolf Pack War & Territorial Rivalry Matrix (`WildWolfPackWarGoal.java`, `WildWolfFollowLeaderGoal.java`, `WildWolfTerritorialGoal.java`)**:
  - Implemented dynamic wild pack alpha election and follower synchronization (`WildWolfFollowLeaderGoal`).
  - Added territorial howling standoffs between rival wild packs evaluating configured GameRule matrix chances (`bd_terr_*_war`, `bd_terr_*_merge`).
  - During pack wars, followers fight enemy pack followers within 16 blocks while alphas duel 1v1 (`WildWolfPackWarGoal`).
  - Upon alpha defeat/yield (health < 20%), remaining pack members submit and merge under the victorious alpha (`WolfTerritorialRivalryHelper`).
- Added automated test suite `PackWarTest`.

## [1.0.58+1.21.11] - 2026-08-16 [YANKED / BROKEN ON STARTUP]
### Added
- 🤺 **Play Fighting & Social Sparring AI** (`SmallFightGoal.java`):
  - Tamed dogs of the same pack engage in harmless playful sparring/tussles with mock pounces and circling.
  - Spawns happy villager particles, plays panting/playful shake sounds, and deals 0 damage.
  - Concludes after ~6-7 seconds and applies a mutual 30-second cooldown (`betterdogs$setPlayFightCooldown(600)`).
  - Respects player sit commands and immediately breaks off if combat starts.
- Added automated test suite `SmallFightTest`.

## [1.0.57+1.21.11] - 2026-08-16 [YANKED / BROKEN ON STARTUP]
### Added
- 🩸 **Entity-to-Entity Blood Feud AI (`BloodFeudGoal.java`, `bd_blood_feud_percent`)**:
  - Implemented persistent wolf-to-wolf vendettas by entity UUID.
  - Wolves form lasting blood feuds upon severe disciplinary escalation (`bd_blood_feud_percent`, default 5%) or when a packmate is harmed.
  - Feuding wolves hunt down and duel their nemesis within 20 blocks until one perishes, bypassing standard friendly fire between rivals while respecting player sit commands.
- Added automated test suite `BloodFeudTest`.

## [1.0.56+1.21.11] - 2026-08-16 [YANKED / BROKEN ON STARTUP]
### Added
- 🐺 **Desperate Low-Health Wild Wolf Hunting (`HuntWhenHurtGoal.java`, `bd_wild_hunt_health_threshold`)**:
  - Wild wolves no longer indiscriminately massacre livestock at 100% full health.
  - Injured wild wolves with health falling below `bd_wild_hunt_health_threshold` (default `50%`) enter desperate hunting mode, targeting small prey (Sheep, Rabbits, Chickens, Foxes) within 16 blocks.
  - Slaying prey in low-health hunting mode directly grants `4.0 HP` (2 hearts) sustenance healing to simulate feasting on the kill.
- Added automated test suite `WildHuntTest`.

## [1.0.55+1.21.11] - 2026-08-16
### Added
- 💥 **Aggressive Puppy Retaliation & Bite Back AI (`BabyBiteBackGoal.java`, `bd_baby_retaliate_percent`)**:
  - Aggressive puppies no longer purely whine submissively when disciplined or attacked; they now retaliate with snap bites and growls.
  - Gated by `bd_baby_retaliate_percent` (default `50%`) upon adult discipline or incoming damage.
  - Delivers a 1.0 HP (0.5 heart) feisty snap nip with attack swing animation and growl sound before resuming normal behavior.
- Added automated test suite `BabyRetaliationTest`.

## [1.0.54+1.21.11] - 2026-08-16
### Added
- 🥩 **Feeding-Gated Merits & Gift System (`WolfGiftGoal.java`, `WolfGiftHelper.java`, `WolfPersistentData.java`)**:
  - Implemented persistent feeding merits tracking (`feedCount`) incremented each time the dog is fed.
  - Dogs require ≥ 10 feeding merits (`bd_gift_feed_threshold`) before bringing gifts, consuming 10 merits upon delivery.
  - Added accidental player attack demerit penalty (`bd_demerit_accidental_attacks`) resetting accumulated merits upon friendly fire.
- 🐾 **Follower Pack Spacing Offset** (`PersonalityFollowOwnerGoal.java`):
  - Implemented `FollowerSpacingCache` and dynamic √(N-1) pack spread offset expanding follower start/stop distances, eliminating clustering and crowding at the player's feet.
  - Added GameRules `bd_tamed_pack_spread_multiplier` (default `100`) and `bd_tamed_pack_spread_max` (default `50`).
- 🌸 **Puppy Curiosity AI** (`BabyCuriosityGoal.java`):
  - Puppies explore natural vegetation, inspect interesting flora, and observe critters when idle.
- Added automated test suites `WolfGiftMeritsTest` and `BabyCuriosityTest`.

## [1.0.53+1.21.11] - 2026-08-16
### Added
- 🪑 **Dog Mounting & Vehicle/Seat Boarding Command Suite (`DogCommandManager.java`, `MoveToVehicleGoal.java`, `BetterDogsTags.java`)**:
  - Implemented stick/command item interaction allowing players crouching with a command item (Stick, Blaze Rod, Breeze Rod) to select an owned tamed dog and command it to board a vehicle (Boat, Minecart, Horse, Camel, Saddled Pig/Strider) or stair/chair block within 12 blocks.
  - Added `MoveToVehicleGoal` enabling dogs to navigate at 1.25x speed directly to the targeted seat and mount smoothly.
  - Added shift-right-click dismounting command when interacting with a seated dog using a command item.
  - Registered `#vanilla-outsider-better-dogs:command_items` item tag.
  - Added namespaced boolean GameRule `bd_allow_unrestricted_dog_riding` (default: `false`).
  - Added automated unit test suite `DogCommandTest`.

## [1.0.52+1.21.11] - 2026-08-16
### Added
- ⚡ **Full Brigadier `/betterdogs` & `/bd` In-Game Command Suite (`BetterDogsCommand.java`, `CommandSuggestionsHelper.java`)**:
  - Implemented complete in-game Brigadier command tree with root `/betterdogs` and convenient short alias `/bd`.
  - **Welcome & Help** (`/betterdogs`, `/betterdogs help`): Displays formatted syntax reference and command guides for players and administrators.
  - **Categorized Companion Status** (`/betterdogs status`): Visual, color-coded diagnostic overview displaying active states across Personalities & Stats, Environmental Safety, Combat/Tactics, and Genetics/Breeding.
  - **Rule Querying with Flexible Resolution** (`/betterdogs get <rule>`): Queries active GameRule values with full tab completion and shorthand matching (e.g., `cliff_safety` resolves to `bd_cliff_safety`).
  - **Permission-Gated Rule Modification** (`/betterdogs set <rule> <val>`): Allows operators (Permission Level 2) to dynamically adjust boolean toggles and integer modifiers on the fly.
  - **Factory Reset & State Sync** (`/betterdogs reset`, `/betterdogs reload`): Instantly restores all 80+ companion GameRules to factory defaults or confirms active state synchronization.
  - Added automated unit test suite `CommandSuiteTest`.

## [1.0.51+1.21.11] - 2026-08-16
### Added
- 🏆 **Dedicated 13 Husbandry Advancements Tree** (`WolfAdvancementHelper.java`):
  - Implemented 13 custom advancements nested under Vanilla's Husbandry tree (`minecraft:husbandry/tame_an_animal`):
    - **Man's Best Companion** (`tame_wolf`, Task): Tame a canine companion with an authentic personality.
    - **Who's a Good Dog?** (`pet_dog`, Task): Pet a tamed dog with an empty hand.
    - **Safe and Sound** (`soothe_dog`, Task): Soothe a trembling or weather-panicked dog during a thunderstorm.
    - **Gourmet Canine** (`favorite_treat`, Task): Discover and feed your companion their individual favorite treat.
    - **The Zoomies** (`zoomies`, Task): Trigger a sprint burst by giving your dog its favorite snack.
    - **Fetch Master** (`fetch_stick`, Task): Throw a stick and have your dog retrieve it for you.
    - **Sentinel on Duty** (`guard_mode`, Task): Place a loyal dog on sentinel guard patrol mode.
    - **Morning Surprise** (`morning_gift`, Task): Receive a morning gift from your sleeping companion.
    - **Second Chance** (`adopt_dog`, Task): Successfully adopt a listed dog using an adoption paper certificate.
    - **Pack Conductor** (`horn_command`, Task): Command a pack of dogs using a Goat Horn.
    - **Genetic Restoration** (`cure_inbred`, Goal): Cure an inbred runt defect with a Golden Apple.
    - **Nocturnal Symphony** (`chorus_howl`, Goal): Witness or participate in a nocturnal pack chorus howl under the moonlight.
    - **Apex Dynasty** (`giant_lineage`, Challenge): Successfully breed a giant-scale (1.25x+) companion dog through generational lineage.
  - Added automated unit test suite `AdvancementCriteriaTest`.

## [1.0.50+1.21.11] - 2026-08-16
### Added
- ❄️ **Dynamic Climate Coat Biome Variants** (`WolfCoatVariantHelper.java`):
  - Implemented dynamic climate-appropriate coat textures mapped across biome temperatures: Freezing (Snowy/Ashen), Cold Taiga (Pale/Black/Chestnut/Ashen), Temperate Forest (Woods/Pale), Warm Jungle (Rusty), and Hot Savanna/Badlands/Desert (Spotted/Striped).
  - Implemented 50/50 puppy breeding adaptation: puppies born in new biomes have a 50% chance to inherit their parents' coat variant and a 50% chance to adapt their coat to the local biome's climate temperature.
  - Gated under `bd_dynamic_climate_variants` GameRule (default: `true`).
  - Added automated unit test suite `ClimateVariantTest`.

## [1.0.49+1.21.11] - 2026-08-16
### Added
- 💬 **Configurable Subtitle & Actionbar Feedback Options (`WolfFeedbackHelper.java`, `BetterDogsGameRules.java`)**:
  - Added namespaced boolean GameRule `bd_actionbar_feedback` (default: `false`) to give players and server hosts full control over companion HUD notifications.
  - When disabled (`false`), HUD/actionbar subtitle text is kept clean and unobtrusive while preserving all natural in-world particle bursts and authentic sound effects.
  - Gated text notifications include: Taming Personality Announcements, Adoption Listing/Cancellation/Adoption alerts, Guard Mode Coordinate Status, and Morning Gift Arrivals.
  - Added automated unit test suite `SubtitleFeedbackTest`.

## [1.0.48+1.21.11] - 2026-08-16
### Added
- 🐺 **Wild Pack Dynamics & Territorial Chorus Howling (`WolfHowlHelper.java`, `GroupHowlGoal.java`, `WildWolfTerritorialGoal.java`)**:
  - Implemented nocturnal skyward chorus howling where wolves tilt their heads skyward (pitch -45°) for 3 seconds (60 ticks), prompting nearby pack members within 24 blocks to join in sequential chorus with natural randomized pitch variations.
  - Full moon phases significantly increase the frequency of nocturnal pack howling.
  - Implemented untamed pack territorial dynamics where wild wolves encountering rival wolves within 12 blocks perform threat posturing: Aggressive wolves aggressively challenge and stalk intruders, Pacifist wolves yield and retreat, and Normal wolves hold territorial standoff boundaries.
  - Added automated unit test suite `WildPackDynamicsTest`.

## [1.0.47+1.21.11] - 2026-08-16
### Added
- 🐾 **Puppy Mischief & Adult Disciplinary Correction AI (`WolfMischiefHelper.java`, `BabyMischiefGoal.java`, `AdultCorrectionGoal.java`)**:
  - Puppies playfully bound and stalk towards nearby adult wolves (within 8 blocks) or small critters (chickens, rabbits) at 1.2× speed, nipping playful tail/paw bounces.
  - Adult dogs discipline overly hyperactive misbehaving puppies with a low warning growl (`SoundEvents.WOLF_GROWL`) and a harmless 0-damage disciplinary tap.
  - Disciplined puppies immediately whimper softly (`SoundEvents.WOLF_WHINE`) and enter an 8-second (160 ticks) calm submissive state before resuming normal play.
  - Added automated unit test suite `PuppyMischiefTest`.

## [1.0.46+1.21.11] - 2026-08-16
### Added
- 🎾 **Stick Fetching AI & Favorite Treat Zoomies (`WolfFetchHelper.java`, `WolfFetchGoal.java`, `ZoomiesGoal.java`)**:
  - Implemented stick-throwing fetch mini-game where companion dogs actively track down dropped sticks within 16 blocks at 1.25× speed, pick them up, and return them directly to the owner's feet with happy barks and green sparkles (`ParticleTypes.HAPPY_VILLAGER`).
  - Implemented favorite treat "zoomies" behavior where dogs fed their individual favorite treat enter a 6-second (120 ticks) burst of playful 1.5× sprint loops around the owner with heart/cloud/sparkle trails.
  - Added automated unit test suite `FetchAndZoomiesTest`.

## [1.0.45+1.21.11] - 2026-08-16
### Added
- 🎁 **Morning Gift Bringing AI (`WolfGiftHelper.java`, `WolfGiftGoal.java`)**:
  - Healthy, full-health companion dogs sleeping near their owner wake up and deliver daily morning gifts upon the owner waking from bed.
  - Implemented personality-themed foraging loot pools:
    - **Aggressive**: Bone, Leather, Rotten Flesh, Rabbit Hide, Spider Eye, Arrow.
    - **Pacifist**: Sweet Berries, Apple, Dandelion, Poppy, Honeycomb, Wheat Seeds.
    - **Normal**: Stick, Feather, Flint, String, Clay Ball.
    - **5% Rare Treasure Tier**: Gold Nugget, Emerald, Name Tag, Bone Meal.
  - Companion approaches owner, drops item drop entity at player's feet, barks happily with green sparkle particles (`ParticleTypes.HAPPY_VILLAGER`), and displays Action Bar notice.
  - Tracks `BetterDogsLastGiftDay` SaveData & NBT key ensuring exactly 1 gift delivery per in-game day.
  - Added automated unit test suite `MorningGiftTest`.

## [1.0.44+1.21.11] - 2026-08-15
### Added
- 📄 **Paper Adoption Ownership Transfer System**:
  - Sneak (Shift) + Right-clicking a tamed dog with `Items.PAPER` lists the dog for adoption (`WolfAdoptionHelper`).
  - Added ambient subtle green/golden sparkles (`ParticleTypes.HAPPY_VILLAGER`) and Action Bar notification indicating the dog is up for adoption.
  - Another player can adopt the listed dog by Sneak (Shift) + Right-clicking with an empty hand, transferring full ownership with heart explosion FX (`ParticleTypes.HEART`) and chime celebration (`SoundEvents.PLAYER_LEVELUP`).
  - The original owner can cancel adoption listing at any time by Sneak + Right-clicking again.
  - Added automated unit test suite `AdoptionSystemTest`.

## [1.0.43+1.21.11] - 2026-08-15
### Added
- 🛡️ **Guard Mode & Sentinel Patrol AI**:
  - Sneak (Shift) + Right-clicking a tamed dog with an empty hand toggles anchored Guard Mode on/off at its current location (`WolfGuardHelper`).
  - Added modern Action Bar HUD feedback displaying `"Guard Mode: Active (X, Y, Z)"` or `"Guard Mode: Inactive"` with shield FX (`ParticleTypes.ENCHANT`) and armor chime.
  - Implemented personality-scaled patrol radii: Aggressive (12-block combat patrol), Pacifist (4-block perimeter + periodic Regeneration I aura), Standard (8-block territory patrol).
  - Dogs actively patrol between waypoints within their assigned territory and automatically leash/sprint back if pushed or lured outside (`WolfGuardGoal`).
  - Added automated unit test suite `GuardModePatrolTest`.

## [1.0.42+1.21.11] - 2026-08-15
### Added
- 🍏 **Golden Apple Inbred Curing Interaction**:
  - Feeding a Golden Apple or Enchanted Golden Apple to an inbred runt dog completely cleanses inbred status (`WolfCureHelper`).
  - Restores full adult size scale potential (≥ 1.0x scale) and full personality combat attributes (removing runt penalties).
  - Enchanted Golden Apples grant temporary Absorption and Regeneration status buffs.
  - Added rewarding celebration FX: green sparkle burst (`ParticleTypes.HAPPY_VILLAGER`) and uplifting level-up chime (`SoundEvents.PLAYER_LEVELUP`).
  - Added automated unit test suite `InbredCureTest`.

## [1.0.41+1.21.11] - 2026-08-15
### Added
- 🧪 **Inbreeding Lineage Tracking & Runt Stat Penalties**:
  - Implemented 1-generation immediate family lineage tracking storing parent UUIDs (`parentUUID1`, `parentUUID2`) on all dogs.
  - Automatically detects parent-child and sibling (full/half) incestuous pairings upon breeding (`WolfInbreedingHelper`).
  - Marked inbred dogs receive authentic runt debuffs: adult scale capped to 0.70x–0.80x, -25% Max Health, -25% Attack Damage, and -15% Movement Speed.
  - Added visual smoke tell: dense smoke puff on birth and subtle ambient smoke particles while moving.
  - Added automated unit test suite `InbreedingLineageTest`.

## [1.0.40+1.21.11] - 2026-08-15
### Added
- 🐕 **Variable Multi-Puppy Litter Sizes**:
  - Implemented realistic canine litter sizes rolling 1 to 4 puppies (`bd_wolf_litter_max_size`, `WolfLitterHelper`).
  - Sibling puppies independently roll personality and adult scale genetics from parents, inheriting owner and mother collar color.
  - Added subtle celebration birth FX with heart particles and gentle high-pitched puppy whimpers (`SoundEvents.WOLF_AMBIENT`).
  - Added automated unit test suite `VariableLitterTest`.

## [1.0.39+1.21.11] - 2026-08-15
### Added
- 📏 **Parental Size Inheritance & Scale Variance**:
  - Implemented mathematical adult size inheritance from parents with natural ±10% genetic variance (`WolfScaleGeneticsHelper`).
  - Clamped strictly between `bd_wolf_min_scale_percent` (0.70x) and `bd_wolf_max_scale_percent` (1.45x).
  - Added natural Gaussian bell-curve generation for freshly spawned wild wolves.
  - Added automated unit test suite `ScaleGeneticsTest`.

## [1.0.38+1.21.11] - 2026-08-15
### Added
- 🧬 **Genetic Personality Inheritance**:
  - Implemented weighted parental trait inheritance when breeding tamed wolves (`WolfGeneticsHelper`).
  - **Same-Trait Parents**: 80% chance to inherit parent personality (`bd_breed_same_chance`), with 10% mutation chance (`bd_breed_same_other_chance`).
  - **Mixed-Trait Parents**: 40% Parent A (`bd_breed_mixed_dominant_chance`), 40% Parent B (`bd_breed_mixed_recessive_chance`), 20% Normal dilution (`bd_breed_diluted_normal_chance`).
  - Added automated unit test suite `GeneticsInheritanceTest`.

## [1.0.37+1.21.11] - 2026-08-15
### Added
- 💖 **Personality Dynamic Stat Scaling & Attribute Modifiers**:
  - Dynamically recalculates max health, attack damage, and base movement attributes when personalities are assigned or loaded (`WolfPersonalityStatHelper`).
  - **Aggressive Dogs**: Enhanced attack power (`bd_aggro_damage`), speed scaling (`bd_aggro_speed_percent`), and configured health (`bd_aggro_health`).
  - **Pacifist Dogs**: High-vitality guardians with increased max health (`bd_paci_health`) and gentle damage (`bd_paci_damage`).
  - Added automated unit test suite `PersonalityStatScalingTest`.

## [1.0.36+1.21.11] - 2026-08-15
### Added
- 🚀 **Fast-Travel Sprint Catchup & Dimension Teleport Sync**:
  - Implemented dynamic catch-up sprint speed scaling (up to 2.0x base speed) whenever owners travel rapidly on mounts (horses, donkeys, camels), boats, minecarts, elytra, or high-speed sprinting (`bd_fast_travel_catchup`).
  - Added interdimensional portal teleport sync helper `WolfCatchupHelper.syncOwnerDimensionTeleport` (`bd_sync_owner_teleport`).
  - Added automated unit test suite `FastTravelCatchupTest`.

## [1.0.35+1.21.11] - 2026-08-15
### Added
- 🛡️ **Friendly Fire Protection & Owner Damage Safeguards**:
  - Intercepts and completely cancels accidental player weapon sweeps, stray projectiles/arrows, and direct owner melee hits against owned dogs.
  - Intercepts and cancels friendly infighting between dogs belonging to the same owner.
  - Fully configurable via the namespaced `bd_friendly_fire` GameRule (defaults to `false` = protected; setting `true` enables vanilla damage).
  - Added automated unit test suite `FriendlyFireTest`.

## [1.0.34+1.21.11] - 2026-08-15
### Added
- 😡 **3-Day Nemesis Memory & Pack Vendetta Combat AI**:
  - Tamed wolves now remember and avenge fallen pack mates or owners killed by hostile mobs.
  - When a tamed wolf dies in combat, the killer's `EntityType` is broadcast to all pack wolves belonging to the same owner within 64 blocks, persisting for 3 in-game days (72,000 game ticks, controlled by `bd_nemesis_duration_days`).
  - Added `WolfNemesisTargetGoal` prioritizing the pack's active Nemesis mob type at highest targeting priority.
  - Added automated unit test suite `NemesisGrudgeTest`.

## [1.0.33+1.21.11] - 2026-08-15
### Fixed
- 🥩 **Full-HP Wolf Breeding & Food Refusal Fix**:
  - Corrected `DogTreatHelper.shouldRefuseFood` logic so tamed wolves at full health can still be fed meat to enter breeding love mode (`canFallInLove()`) or grow baby puppies (`isBaby()`).
  - Food refusal now strictly activates when wolves are adult, at full HP, and unable to breed (already in love or on breeding cooldown).

## [1.0.32+1.21.11] - 2026-08-15
### Fixed
- 💥 **Startup Crash Fix**: Fixed `InvalidInjectionException: Invalid descriptor on WolfMixin->@Inject::betterdogs$writeNbt` on Minecraft 1.21.11 by migrating entity serialization hooks from legacy `CompoundTag` to native `net.minecraft.world.level.storage.ValueOutput` (`addAdditionalSaveData`) and `ValueInput` (`readAdditionalSaveData`).
- Supersedes and replaces broken builds `1.0.28+1.21.11` through `1.0.31+1.21.11`.

## [1.0.31+1.21.11] - 2026-08-15 [BROKEN / CRASHED ON STARTUP]
> **CRITICAL FAILURE**: Crashed on game initialization with `InvalidInjectionException: Invalid descriptor on WolfMixin->@Inject::betterdogs$writeNbt(Lnet/minecraft/class_2487;...)V! Expected (Lnet/minecraft/class_11372;...)V`. Minecraft 1.21.11 changed entity serialization parameters from `CompoundTag` to `ValueOutput` / `ValueInput`. Superseded by `[1.0.32+1.21.11]`.
### Added
- 📯 **Acoustic Goat Horn Commands & Pack Horn Overrides**:
  - Implemented tactical acoustic pack commanding via Goat Horn variants across a 64-block range (`bd_horn_command_range`).
  - **Ponder Horn**: Emits an Assemble/Rally signal directing following dogs to path to the sounding player's location (`WolfHornGoal`).
  - **Yearn Horn**: Issues a Stand Up/Resume Follow order commanding sitting dogs to immediately stand and follow.
  - **Sing Horn**: Issues a Hold/Sit command ordering active dogs to sit and clearing all combat targets.
  - **Feel Horn**: Emits a 30-second Pacifist/Calm override (`bd_horn_override_duration`) suppressing aggressive hostile target acquisition.
  - **Seek Horn**: Directs the pack to hunt down and attack the owner's crosshair target or nearest hostile monster.
  - Added automated unit test suite `GoatHornCommandTest`.

## [1.0.30+1.21.11] - 2026-08-15 [BROKEN / CRASHED ON STARTUP]
> **CRITICAL FAILURE**: Crashed on game initialization with `InvalidInjectionException: Invalid descriptor on WolfMixin->@Inject::betterdogs$writeNbt(CompoundTag)`. Superseded by `[1.0.32+1.21.11]`.
### Added
- 🖐️ **Shift + Right-Click Petting & Soothe Calming Mechanic**:
  - Owners can now crouch and right-click their tamed dogs with an empty hand to gently pet them.
  - Petting calms active anger, emits comforting heart and note particles with whimper/pant vocalizations, and soothes thunderstorm anxiety for 10 minutes (12,000 game ticks).
  - Added automated unit test suite `PettingSootheTest`.

## [1.0.29+1.21.11] - 2026-08-15 [BROKEN / CRASHED ON STARTUP]
> **CRITICAL FAILURE**: Crashed on game initialization with `InvalidInjectionException: Invalid descriptor on WolfMixin->@Inject::betterdogs$writeNbt(CompoundTag)`. Superseded by `[1.0.32+1.21.11]`.
### Added
- ⚡ **Thunderstorm Anxiety & Shelter Seeking AI**:
  - Tamed dogs exhibit realistic anxiety during thunderstorms, whimpering and actively seeking covered indoor shelter blocks.
  - Added personality-based storm anxiety scaling (Pacifists experience 3x anxiety, Aggressive dogs remain fearless on guard).

## [1.0.28+1.21.11] - 2026-08-15 [BROKEN / CRASHED ON STARTUP]
> **CRITICAL FAILURE**: Crashed on game initialization with `InvalidInjectionException: Invalid descriptor on WolfMixin->@Inject::betterdogs$writeNbt(CompoundTag)`. Reintroduced legacy `CompoundTag` parameter descriptors into `WolfMixin.java`. Superseded by `[1.0.32+1.21.11]`.
### Added
- 🥩 **Food Refusal & Favorite Treats Begging AI**:
  - Tamed dogs now refuse player-fed food when at full health with a head-tilt animation and whimper response.
  - Dogs discover a permanent favorite treat affinity upon feeding, granting +100% bonus healing and enhanced begging behavior.

## [1.0.27+1.21.11] - 2026-08-15
### Added
- 🍖 **Autonomous Ground Food Foraging & Healing**:
  - Injured tamed dogs automatically detect and seek dropped meat items within 10 blocks to heal themselves.
  - Added food item classification respecting raw and cooked food GameRule toggles.

## [1.0.26+1.21.11] - 2026-08-15
### Added
- 🐺 **Tactical Pack Flanking Encirclement AI**:
  - Implemented multi-angle pack encirclement AI allowing dogs targeting the same entity to spread out into distinct flanking slots rather than clumping.
  - Added line-of-sight and clear terrain raycasting for tactical approach maneuvers.

## [1.0.25+1.21.11] - 2026-08-15
### Changed
- 🛡️ **Single-Purpose Architecture Alignment**:
  - Decoupled cliff edge safety and thermal hazard helpers into dedicated single-responsibility classes (`WolfCliffSafetyHelper` and `WolfHazardHelper`).

## [1.0.24+1.21.11] - 2026-08-15
### Added
- 🔥 **Emergency Thermal Safety & Hazard Evasion**:
  - Implemented automatic evasive backstep when standing within 1 block of Lava, Fire, Magma, or lit Campfires.
  - Implemented autonomous water-seeking extinguish response when burning.
  - Added automated test suite `HazardReactionTest`.

## [1.0.23+1.21.11] - 2026-08-15
### Added
- 🔥 **Active Hazard Detour Navigation**:
  - Implemented `AvoidHazardsGoal` inspecting forward path nodes and intercepting navigation when trajectories lead into Lava, Fire, Magma, or lit Campfires.
  - Prioritized hazard safety at priority 2 in wolf goal selection.
  - Added automated test suite `HazardDetourTest`.

## [1.0.22+1.21.11] - 2026-08-15
### Added
- 🔥 **Thermal Hazard Identification Utility**:
  - Implemented `WolfHazardHelper` providing centralized thermal scanning and classification for Lava, Fire, Soul Fire, Magma Blocks, and lit Campfires (`CampfireBlock.LIT`).
  - Added fast radius-based proximity checks for hazard avoidance navigation.
  - Added automated test suite `HazardDetectionTest`.

## [1.0.21+1.21.11] - 2026-08-14
### Added
- 🏔️ **Cliff Edge Fall Safety Navigation**:
  - Implemented dynamic drop height probing (`WolfSafetyMixin` and `WolfSafetyHelper`) that halts forward navigation, zeroes horizontal momentum, and triggers sneak stance when approaching lethal ledge drops (>3 blocks down).
  - Implemented push collision protection (`WolfPushMixin`) preventing entities and mobs from shoving sitting or standing dogs over cliff edges or into hazards.
  - Implemented combat ledge retreat: wolves break pursuit if their combat target plunges over a cliff.
  - Controlled by GameRule `bd_cliff_safety` (default: `true`).

## [1.0.20+1.21.11] - 2026-08-14
### Fixed
- 💥 **Startup Crash Fix**: Fixed `InvalidInjectionException: Invalid descriptor on WolfMixin->@Inject::betterdogs$writeNbt` on Minecraft 1.21.11 by removing obsolete `addAdditionalSaveData(CompoundTag)` injections superseded by the 1.21.11 serialization system.

## [1.0.19+1.21.11] - 2026-08-14 [BROKEN / CRASHED ON STARTUP]
> **CRITICAL FAILURE**: Crashed on game initialization with `org.spongepowered.asm.mixin.injection.throwables.InvalidInjectionException: Invalid descriptor on WolfMixin->@Inject::betterdogs$writeNbt(CompoundTag)`. Minecraft 1.21.11 changed entity serialization parameters from `CompoundTag` to `ValueOutput` (`class_11372`). Superseded by `[1.0.20+1.21.11]`.
### Changed
- 🎨 **Bold Yellow Category Header**: Styled the `BETTER_DOGS` GameRules category name with bold yellow formatting (`ChatFormatting.BOLD, ChatFormatting.YELLOW`) to seamlessly match vanilla category headers in the Edit Game Rules UI screen.

## [1.0.18+1.21.11] - 2026-08-14
### Added
- 🏷️ **Dedicated 'Better Dogs' GameRules Category**:
  - Registered custom `BETTER_DOGS` category so all 80+ mod GameRules appear in their own section in the in-game world creation and edit gamerules menu.
  - Aligned all `en_us.json` GameRule titles and tooltip description keys (`gamerule.bd_*`).

## [1.0.17+1.21.11] - 2026-08-14
### Added
- 🤺 **Pacifist Defensive Retaliation AI** (`PacifistRevengeGoal`):
  - Pacifist wolves now defensively counter-attack hostiles that deal damage directly to the wolf or its owner (`getLastHurtByMob()`).
  - Strict non-aggression: Pacifist wolves will not assist offensive owner attacks and will never target friendly puppies or creepers.

## [1.0.16+1.21.11] - 2026-08-14
### Fixed
- 💥 **Startup Crash Fix**: Fixed `NoClassDefFoundError: net/minecraft/class_1928$class_5198` (`GameRules.Category`) on Minecraft 1.21.11 by configuring native `minecraft_version=1.21.11` dependencies and registering rules with the 1.21.11 `GameRuleCategory` API.

## [1.0.15+1.21.11] - 2026-08-14 [BROKEN / CRASHED ON STARTUP]
> **CRITICAL FAILURE**: Crashed on game initialization with `java.lang.NoClassDefFoundError: net/minecraft/class_1928$class_5198` (`GameRules.Category`). Subproject was compiled against 1.21.1 mappings instead of 1.21.11 where `GameRules.Category` was replaced by `GameRuleCategory`. Superseded by `[1.0.16+1.21.11]`.
### Added
- ⚙️ **80+ GameRules Registry Foundation**:
  - Implemented `BetterDogsGameRules` registering all 80+ namespaced GameRules via Fabric API `GameRuleRegistry.register("bd_*", ...)`.
  - Added NPE-safe static helper accessors `BetterDogsGameRules.getBoolean()` and `BetterDogsGameRules.getInt()`.
  - Added automated test suite `BetterDogsGameRulesTest` asserting registry keys and null-safety.

## [1.0.14+1.21.11] - 2026-08-14
### Changed
- **NBT & DNA Determinism Alignment**: Harmonized `WolfPersistentData` constants and deterministic DNA seed salt (`^ 5829103L`).
- **Exact Minecraft Target Constraint**: Updated `fabric.mod.json` `minecraft` dependency bound to target exact version `"minecraft": "1.21.11"`.

## [1.0.13+1.21.11] - 2026-08-14
### Added
- ⚔️ **Combat AI & Target Selection Mixins**:
  - `OwnerHurtTargetGoalMixin`: Enforces strict Pacifist combat ethics (Pacifist dogs never initiate or assist offensive player attacks; non-aggressive puppies skip offensive targets).
  - `OwnerHurtByTargetGoalMixin`: Implements the domestic Mercy Rule (adult dogs will not attack pet puppies even if the owner took damage from puppy discipline).
  - `HurtByTargetGoalMixin`: Silences pack-wide alarm broadcasts during domestic puppy scuffles.

## [1.0.12+1.21.11] - 2026-08-14
### Added
- 🖼️ **Mod Icon Asset**: Deployed official `icon.png` (235 KB) into `assets/vanilla-outsider-better-dogs/` and registered it in `fabric.mod.json`.
- 📜 **License Packaging**: Embedded GNU GPLv3 `LICENSE` file into release JAR distribution.
- 🎵 **Sound Resources & Audio**: Added `sounds.json` and custom wolf howling audio tracks (`howl1.ogg`, `howl2.ogg`).
- 🌐 **Base Localization**: Deployed `lang/en_us.json` resource bundle.
- 📦 **Dependency Declaration**: Added `"fabric-api": "*"` explicitly to `fabric.mod.json`.

## [1.0.11+1.21.11] - 2026-08-14
### Added
- 💣 **`FleeCreeperGoal` (100% 26.2 Parity)**: Tamed wolves detect ignited or swelling Creepers within 10 blocks and sprint away at `1.5x` speed with smoke particle trails.
- 🩹 **`WolfFleeLowHealthGoal` (100% 26.2 Parity)**: Wolves below 30% health automatically retreat from combat to preserve life.

## [1.0.10+1.21.11] - 2026-08-14
### Changed
- **Wolf Movement & Sprint Speed Boost**: Upgraded `PersonalityFollowOwnerGoal` base follow speed modifier from `1.0` to `1.25` (fast trot), with `1.35x` sprint catch-up multiplier when > 8 blocks away.

## [1.0.9+1.21.11] - 2026-08-14
### Fixed
- **`fabric.mod.json` `${version}` Expansion Fix**: Added `processResources` property expansion block into `build.gradle`.

## [1.0.8+1.21.11] - 2026-08-14
### Fixed
- 💥 **Taming Particle Level Crash Fix** (`NoSuchMethodError`): Replaced `wolf.level()` with `wolf.getCommandSenderWorld()`.

## [1.0.7+1.21.11] - 2026-08-14
### Fixed
- 💥 **`TamedWanderNearOwnerGoal` Crash Fix** (`NoSuchMethodError`): Replaced `owner.position()` with primitive getters.

## [1.0.6+1.21.11] - 2026-08-14
### Fixed
- 💥 **Taming Crash Fix** (`NoSuchMethodError`): Replaced `wolf.level()` with `wolf.getRandom()`.

## [1.0.5+1.21.11] - 2026-08-14
### Added
- **Proactive `AggressiveTargetGoal`** (`NearestAttackableTargetGoal<Monster>`).

## [1.0.4+1.21.11] - 2026-08-13
### Fixed
- **Entity AI Goal Registration** (`Wolf.registerGoals`).

## [1.0.3+1.21.11] - 2026-08-13
### Fixed
- 💥 **1.21.11 Launch Crash Resolution** (`MixinTransformerError`).

## [1.0.2+1.21.11] - 2026-08-13
### Added
- **Personality Combat AI & Target Selection** (`PersonalityTargetGoal`).

## [1.0.1+1.21.11] - 2026-08-13
### Added
- **Personality Follow & Teleport AI System** (`PersonalityFollowOwnerGoal`).

## [1.0.0+1.21.11] - 2026-08-13
### Added
- Initial subproject setup for Minecraft 1.21.11.
