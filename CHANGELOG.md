# Changelog - Vanilla Outsider: Better Dogs (MC 1.20.1)

## [1.7.37+1.20.1] - 2026-12-03

### Changed
- **DasikLibrary Command Framework v2 Migration (`BetterDogsCommand`, `CommandSuggestionsHelper`, `BetterDogs`, `BetterDogsFabric`, `BetterDogsNeoForge`) (BL-BD-023)**:
  - Migrated `/betterdogs` and `/bd` to `DasikLibrary` (`>= 1.5.0+1.20.1`) `ModCommandDispatcher.registerSuite`, `UniversalCommandRegistry`, and `GameRuleCommandBridge` with synchronized `ensureBridgeBound()` re-binding across all 102 canonical GameRules (31 booleans including unified `bd_horn_commands_enabled`, 71 integers) and all 18 camelCase/short aliases.
  - Wired `BetterDogsCommand.registerSuite()` into common `BetterDogs.init()` right after `BetterDogsGameRules.init()` and removed duplicate loader-specific `CommandRegistrationCallback` / `RegisterCommandsEvent` listeners from `BetterDogsFabric` and `BetterDogsNeoForge`.
  - Enabled `withStrictBounds(true)` preserving all 9 bounded integer ranges alongside unbounded rules and negative personality defaults (`bd_aggressive_health = -10`, `bd_paci_speed_percent = -10`), and unified `CommandSuggestionsHelper` onto `BetterDogsCommand.getBridge()`.
  - Preserved interactive `BetterDogsCommandHelpBuilder` click-to-suggest help/root hints, `BetterDogsSupportFooter`, 4-category null-safe `/betterdogs status`, and `/betterdogs inspect <targets>` with zero `DasikSupportHelper`, Fabric, or client imports in `common`.

## [1.7.36+1.20.1] - 2026-12-02

### Improved
- **Interactive Click-to-Suggest `/betterdogs` & `/bd` Help Commands**:
  - Updated the bare `/betterdogs` and `/bd` root hint to render a clickable, underlined `/betterdogs help` (or `/bd help`) suggestion with a hover tooltip instead of plain static text.
  - Upgraded `/betterdogs help` and `/bd help` so all 6 listed commands (`status`, `inspect`, `get`, `set`, `reset`, `reload`) auto-fill the chat input bar on click with clean hover tooltips while keeping plain descriptions and the clickable Discord / Ko-fi community footer on both `help` and `status`.

## [1.7.35+1.20.1] - 2026-12-02

### Fixed
- **Clarified Low-Health (< 30% HP) Trigger in YACL Flee Chance Descriptions** *(Reported by Night Dragon(Jasmine) on Discord)*:
  - Special thanks to `Night Dragon(Jasmine)` on Discord for pointing out that the Pacifist flee chance description previously said "when threatened", which could be misread as fleeing at full health instead of only when low on health.
  - Updated `config.betterdogs.aggressiveFleeChance.description`, `config.betterdogs.pacifistFleeChance.description`, and `config.betterdogs.normalFleeChance.description` in `en_us` and `id_id` across both asset namespaces (`assets/betterdogs/lang/` and `assets/vanilla-outsider-better-dogs/lang/`) to clearly specify fleeing from combat when low on health (under 30% HP).

## [1.7.34+1.20.1] - 2026-11-30

### Fixed
- **Hoover Ground-Food Quirk Rebalance, Tamed-Only Ownership Gate & GameRule Toggle** (`WolfDispositionHelper`, `EatGroundFoodGoal`, `BetterDogsGameRules`, `BetterDogsConfig`, `BetterDogsCommand`, `CommandSuggestionsHelper`, `YaclScreenHelper`) (BL-BD-072) *(Reported by @UnderscoreNash on GitHub Issue #15)*:
  - Special thanks to `@UnderscoreNash` for reporting healthy wolves eating dropped meat off the ground on GitHub Issue #15!
  - Narrowed `WolfDispositionHelper.getHooverChance` from `70/35/10 + [-100, +100]` (~30–60% incidence) down to `20/12/5 + [-10, +10]` clamped `[0, 100]` (~12.34% weighted tamed population rate) and added `isHooverScavenger(UUID, WolfPersonality)`.
  - Gated `WolfDispositionHelper.isHooverScavenger(Wolf)` strictly to tamed dogs (`wolf == null || !wolf.isTame()` returns `false`), ensuring healthy wild wolves only scavenge when injured.
  - Registered `BD_HOOVER_QUIRK_ENABLED` (`betterdogs:bd_hoover_quirk_enabled`, aliases `betterdogs:bdHooverQuirkEnabled` / `betterdogs:hooverQuirkEnabled`, default `true`) in `BetterDogsGameRules` with `isHooverQuirkEnabled(Level)`, and gated `EatGroundFoodGoal.canUse()` / `canContinueToUse()` on `BetterDogsGameRules.isHooverQuirkEnabled(level) && WolfDispositionHelper.isHooverScavenger(this.wolf)` using `getCommandSenderWorld()` while keeping hurt-wolf scavenging intact.
  - Wired `enableHooverQuirk` across `BetterDogsConfig`, `vanilla-outsider-better-dogs.json`, `/betterdogs` & `/bd` (`get`/`set`/`reset`/`status`), `YaclScreenHelper`, and all 4 `en_us`/`id_id` translation files (`assets/betterdogs/lang` and `assets/vanilla-outsider-better-dogs/lang`).
  - Expanded `WolfDispositionTest`, `GroundFeedingTest`, `BetterDogsGameRulesTest` (`124 -> 125` keys), and `CommandSuiteTest` covering 10,000-UUID statistical bounds `[8%, 17%]`, wild-vs-tamed gating, dual-polarity `EatGroundFoodGoal` + `GameRules` behavior, and Brigadier command parity.

## [1.7.33+1.20.1] - 2026-11-29

### Fixed
- **Null-Safe Blood Feud Target UUID Matching & Mixin Accessor Guards** (`WolfFriendlyFireHelper`, `WolfMobMixin`, `WolfMixin`) (BL-BD-056):
  - Promoted `WolfFriendlyFireHelper.targetsInBloodFeud` to public null- and empty-safe `matchesBloodFeudTarget(@Nullable Wolf, @Nullable Wolf)` and `matchesBloodFeudTarget(@Nullable WolfExtensions, @Nullable Wolf)` overloads checking both `feudTarget` and `target.getStringUUID()` with zero state mutation.
  - Replaced the raw `wolfExt.betterdogs$getBloodFeudTarget().equals(targetWolf.getStringUUID())` dereference in `WolfMobMixin.betterdogs$gatekeeperSetTarget` with `WolfFriendlyFireHelper.matchesBloodFeudTarget(wolfExt, targetWolf)`.
  - Null-guarded `this.betterdogs$bloodFeudTarget` inside `WolfMixin.betterdogs$getBloodFeudTarget()` and `WolfMixin.betterdogs$hasBloodFeud()`.
  - Expanded `BloodFeudTest` (`NullFeudStubWolf` via `sun.misc.Unsafe`, Java 17 compatible) verifying null/empty feud targets, null/empty target UUIDs, matching/mismatching pairs, zero state mutation, and a `common/src/main/java` source-contract scan.

## [1.7.32+1.20.1] - 2026-11-28

### Fixed
- **Guard Mode Patrol & Aggressive Target Leash Enforcement** (`WolfGuardGoal`, `AggressiveTargetGoal`) (BL-BD-048):
  - Added `@Override public void stop()` to `WolfGuardGoal` to immediately halt active patrol navigation (`this.wolf.getNavigation().stop()`) whenever guard patrol stops or is interrupted by leashing, while preserving guard anchor state (`betterdogs$isGuarding()`, `betterdogs$getGuardPos()`).
  - Hardened `AggressiveTargetGoal.isEligibleTarget(Wolf, LivingEntity)` and `AggressiveTargetGoal.canContinueToUse()` with `isLeashed()` checks so leashing a wolf mid-chase immediately drops aggressive hostile targeting across Fabric and Forge.

## [1.7.31+1.20.1] - 2026-11-28

### Fixed
- **Orphaned `"betterdogs:seat"` Interaction Entities & Unsit Boarding Lifecycle (`DogCommandManager`, `MoveToVehicleGoal`, `ServerLevelMixin`, `WolfInteractMixin`) (BL-BD-045)**:
  - Added `DogCommandManager.prepareWolfForBoarding(wolf)` (`setOrderedToSit(false)` and `setInSittingPose(false)`) and routed both `handleEntityUse` and `handleBlockUse` through it so sitting dogs cleanly stand up before navigating to commanded chairs or vehicles.
  - Added `SEAT_ENTITY_TAG`, `ORPHAN_SEAT_GRACE_TICKS = 200`, `isBetterDogsSeat`, `isActivelyTargetedByLiveWolf`, `shouldDiscardAbandonedSeat`, `discardIfAbandonedSeat`, `shouldSweepOrphanedSeatState`, and `shouldSweepOrphanedSeat`, wired `isBetterDogsSeat` into `isSitTarget` and `WolfInteractMixin` dismount cleanup, and pruned stale `VEHICLE_TARGETS` entries for dead, unloaded, mounted, or sitting wolves.
  - Updated `MoveToVehicleGoal` to abort cleanly when `wolf.isOrderedToSit()` becomes true in `canContinueToUse()` and to discard abandoned unoccupied `"betterdogs:seat"` entities on out-of-range/full checks in `canUse()` and navigation abort/timeout in `stop()` (leaving mounted seats and vanilla vehicles untouched).
  - Created and registered `ServerLevelMixin` (`vanilla-outsider-better-dogs.mixins.json`) sweeping loaded server levels every `100` ticks via a lazy post-loop `toDiscard` list gated by `DogCommandManager.shouldSweepOrphanedSeat` so newly spawned or actively targeted seats survive past the `200`-tick grace window while orphaned seats are cleaned safely.
  - Expanded `DogCommandTest` (`StubWolf` mutable state without `Unsafe` `entityData` or bare `Entity.discard()` calls) verifying `ORPHAN_SEAT_GRACE_TICKS`, `shouldSweepOrphanedSeatState`/`shouldSweepOrphanedSeat`, negative parity (untagged `Interaction`, vanilla `Boat`, occupied/targeted seats), `prepareWolfForBoarding`, and `MoveToVehicleGoal` sit-abort cleanup.

## [1.7.30+1.20.1] - 2026-11-28

### Fixed
- **Strong Static `Entity` Reference Leak in `DogCommandManager.VEHICLE_TARGETS`** (`DogCommandManager`, `MoveToVehicleGoal`) (BL-BD-060):
  - Converted `DogCommandManager.VEHICLE_TARGETS` from strong `Map<UUID, Entity>` to `Map<UUID, WeakReference<Entity>>` with `MAX_TRACKED_VEHICLE_TARGETS = 1024`, `getTrackedVehicleTargetCount()`, and `pruneStaleAndEnforceCap(UUID)` to eliminate unbounded JVM heap retention when commanded vehicles or dogs are unloaded, discarded, or die.
  - Guarded `setVehicleTarget` (`dogUuid == null`, `vehicle == null || vehicle.isRemoved()` -> remove) and `getVehicleTarget` (`dogUuid == null`, `ref == null`, `target == null || target.isRemoved()` -> atomic `VEHICLE_TARGETS.remove(dogUuid, ref)`).
  - Updated `MoveToVehicleGoal.canUse()` and `tick()` to call `DogCommandManager.clearVehicleTarget(this.wolf.getUUID())` whenever the tracked vehicle target is `null` or `!target.isAlive()`.
  - Ported `DogCommandTest` coverage (Java 17 compatible) verifying live target lifecycle, `WeakReference` GC reclamation, reflective `Entity.removalReason = DISCARDED` auto-prune/rejection, `MAX_TRACKED_VEHICLE_TARGETS = 1024` bounding, `null` negative parity, and `MoveToVehicleGoal` cleanup.

## [1.7.29+1.20.1] - 2026-11-27

### Fixed
- **Secondary Static Heap Memory Leak in `PackAudienceHelper`** (`PackAudienceHelper`, `WolfMixin`) (BL-BD-044):
  - Migrated spectator tail-wag tracking in `PackAudienceHelper.applyAudienceReaction` to entity-first `setAudienceWagTicks(Wolf, int)` storage backed by `WolfExtensions.betterdogs$setSpectatorWagTicks(...)`, eliminating unbounded static `AUDIENCE_WAG_TRACKER` UUID allocations for live in-game wolves.
  - Added bounded fallback map cap (`MAX_TRACKED_UUID_ENTRIES = 1024`) via `enforceAudienceMapCap(...)` and `getTrackedAudienceWagCount()`, `isSpectating(Wolf)`, and entity-first `getAudienceWagTicks(Wolf)` / `setAudienceWagTicks(Wolf, int)` overloads.
  - Updated `WolfMixin.betterdogs$setSpectatorWagTicks(int)` to defensively purge any residual `PackAudienceHelper` UUID entry when clamping to `0` on server/null levels.
  - Added `OfflineStubWolf.setIsInterested`/`isInterested` support in `PackCivilWarImmunityTest` and `BL-BD-044` entity-first, negative parity, and bounded-map regression tests in `SmallFightTest`.

## [1.7.28+1.20.1] - 2026-11-27

### Fixed
- **Multi-Loader Client Compat Isolation, Mixin `minVersion` & `dasik-library >= 1.4.2` Manifest Parity** (`BetterDogsHealthElement`, `WolfHealthProvider`, `BetterDogsJadePlugin`, `YaclScreenHelper`, `ModMenuIntegration`, `fabric.mod.json`, `mods.toml`, `neoforge.mods.toml`, `vanilla-outsider-better-dogs.mixins.json`) (BL-BD-057):
  - Relocated client-only Jade and config UI classes (`BetterDogsHealthElement`, `WolfHealthProvider` with `@Environment(EnvType.CLIENT)`, `YaclScreenHelper`, and `ModMenuIntegration`) into `compat.jade.client` and `config.client` subpackages, updated `BetterDogsJadePlugin` and `ModMenuIntegration`'s `Class.forName` target, and updated `fabric.mod.json`'s `"modmenu"` entrypoint to `net.vanillaoutsider.betterdogs.config.client.ModMenuIntegration`.
  - Added `"minVersion": "0.8"` to `vanilla-outsider-better-dogs.mixins.json` to eliminate Forge 1.20.1 SpongePowered Mixin `0.8.5` startup error logs.
  - Tightened `dasik-library` minimum dependency bounds to `>=1.4.2` (`fabric.mod.json`) and `[1.4.2,)` (`mods.toml`, `neoforge.mods.toml`).
  - Upgraded `BetterDogsAllVersionSidednessContractTest` with a compiled-bytecode constant pool scanner, full-source client FQCN checks, and strict manifest/entrypoint/isolation assertions with zero legacy bypasses.

## [1.7.27+1.20.1] - 2026-11-26

### Fixed
- **SocialEvent Duration Expiration, Dead/Null Target Early-Exit Loops & Howl Timer Reset** (`BeggingDogEvent`, `CorrectionDogEvent`, `FetchDogEvent`, `HowlDogEvent`, `IdleCuriosityEvent`, `RetaliationDogEvent`, `SmallFightDogEvent`, `WanderlustDogEvent`, `ZoomiesDogEvent`) (BL-BD-074):
  - Fixed all 9 `SocialEvent.tick(TickContext)` implementations returning inverted `>= N` conditions under `DasikLibrary`'s `true = continue` `EntitySocialScheduler` contract, restoring their full authored durations (`< 400`, `< 60`, `< 600`, `< 60`, `< 300`, `< 100`, `< 200`, `< 600`, `< 240`).
  - Fixed `CorrectionDogEvent` and `RetaliationDogEvent` returning `true` instead of `false` when `target == null || !target.isAlive()`, preventing infinite scheduler loops on null or dying targets.
  - Added `this.timer = 0;` reset at the top of `HowlDogEvent.onStart(TickContext)` so reused or preempted `HowlDogEvent` instances always start cleanly at tick `0`.
  - Tightened `dasik-library` minimum dependency bounds to `>=1.4.0` (`fabric.mod.json`) and `[1.4.0,)` (`mods.toml`, `neoforge.mods.toml`) to enforce `EntitySocialScheduler` contract compatibility.

## [1.7.26+1.20.1] - 2026-11-26

### Fixed
- **Baby Retaliation Target Filtering & Aggressive Puppy Provocation Damage Clamp** (`BabyBiteBackGoal`, `WolfFriendlyFireHelper`, `WolfMixin`) (BL-BD-050):
  - Fixed `BabyBiteBackGoal` passing `this.wolf` instead of `this.target` to `WolfFriendlyFireHelper`, which previously treated every tamed aggressive puppy as attacking itself and silently cancelled 100% of puppy retaliation hits while `BD_FRIENDLY_FIRE` was enabled.
  - Added `WolfFriendlyFireHelper.shouldCancelRetaliationDamage(...)` so aggressive puppies cleanly bite back owners, hostile mobs, wild/rival wolves, and Blood Feud rivals for `1.0F`, while protecting non-feud co-owned packmates when `BD_FRIENDLY_FIRE = true` and allowing pack hits when `BD_FRIENDLY_FIRE = false`.
  - Added `WolfMixin.betterdogs$clampProvocationDamage` (`@ModifyVariable` on `hurt` `amount`) and `WolfFriendlyFireHelper.shouldCancelDamage(wolf, source, amount)` so standing-owner direct melee provocation taps on `AGGRESSIVE` puppies are capped at `2.0f` HP (`MAX_AGGRESSIVE_BABY_PROVOCATION_DAMAGE`) with a `1.0f` non-lethal floor when `BD_FRIENDLY_FIRE = true`, while crouching owners, projectiles, non-aggressive/adult dogs, and `BD_FRIENDLY_FIRE = false` keep full vanilla behavior.

## [1.7.25+1.20.1] - 2026-11-23

### Fixed
- **Sitting Pose State Synchronization During Movement & AI Transitions** (`WolfSittingPoseHelper`, `PersonalityFollowOwnerGoal`, `WolfMixin`, `WolfMobMixin`) (BL-BD-069) *(Reported by Apeirohex on Discord)*:
  - Special thanks to `Apeirohex` on Discord for identifying and reporting wolves getting stuck visually seated while sliding, moving, or switching AI states!
  - Added single-purpose server-side synchronization (`WolfSittingPoseHelper`) in `WolfMixin.betterdogs$onTick` across Fabric and Forge to clear non-ordered sitting pose whenever a dog navigates, targets an enemy, or exceeds horizontal/vertical movement thresholds (preserving resting vertical gravity `-0.0784` and player-ordered/passenger/scoot sits with zero entity data spam while stationary).
  - Updated `WolfMobMixin.betterdogs$clearSittingPoseOnTarget` (`setTarget` tail hook), `WolfMixin.betterdogs$onHurt` (non-cancelled damage wake-up), `TamedWanderNearOwnerGoal.start()`, and `WanderlustGoal.start()` to clear unordered sitting poses cleanly upon combat or movement activation.
  - Guarded lazy resting entry in `PersonalityFollowOwnerGoal.stop()` via `WolfSittingPoseHelper.canEnterLazyRestingPose` and horizontal momentum zeroing `(0.0, dm.y, 0.0)`, and updated `WolfSeekWaterOnFireGoal`, `AvoidGhastFireballGoal`, `FleeExplodingHazardGoal`, and `WolfProjectileInterceptGoal` so unordered resting poses are never promoted into permanent player-ordered sits (`wasSitting`).

## [1.7.24+1.20.1] - 2026-11-23

### Fixed
- **Wild-Spawn Genetic Scale & Voice Pitch Persistence** (`WolfMixin`, `WolfPersistentData`) (BL-BD-071) *(Reported by @UnderscoreNash on GitHub Issue #14)*:
  - Special thanks to `@UnderscoreNash` for identifying and reporting the wolf size and voice pitch reset bug on GitHub Issue #14!
  - Initialized `WolfMixin.betterdogs$socialScale` at `0.0f` instead of `1.0f` and rolled wild wolves' genetic physical scale (`WolfScaleGeneticsHelper.generateWildWolfScale`) inside `WolfMixin.finalizeSpawn` on the server across Fabric and Forge, persisting `betterdogs$socialScale` for `CanineGeneticsHelper.getModulatedVoicePitch` acoustic voice timbre and `/betterdogs inspect`.
  - Added a client-side guard (`getCommandSenderWorld().isClientSide`) to `WolfMixin.betterdogs$getSocialScale()` returning safe `1.0f` when uninitialized on clients, while rolling and persisting via `betterdogs$setSocialScale(wildScale)` on server entities.
  - Sanitized `NaN`, non-positive (`<= 0`), and infinite float inputs to `1.0f` in `WolfMixin.betterdogs$setSocialScale`, `WolfPersistentData.writeToNbt`, and `WolfPersistentData.readSocialScaleFromNbt`, while preserving legacy `1.0f` saves missing `BetterDogsSocialScale`.

## [1.7.23+1.20.1] - 2026-11-20

### Fixed
- **EntityRaycastHelper ClipContext Null Entity NPE Safety ([BL-BD-068])**:
  - Replaced ambiguous `level.clip(new ClipContext(..., (Entity) null))` in `EntityRaycastHelper.hasLineOfSight` with entity-free voxel traversal via `BlockGetter.traverseBlocks` using `CollisionContext.empty()`.
  - Resolves latent `NullPointerException: Cannot invoke "net.minecraft.class_1297.method_21752()" because "$$0" is null` during line-of-sight checks without an active entity on MC 1.20.1, 1.21.1, and 1.21.11.

## [1.7.22+1.20.1] (Broken) - 2026-11-19

### Fixed
- **Terrain-Safe Wolf Density-Boost Reinforcement Spawning (`WolfReinforcementSpawnHelper`, `WolfMixin`) (BL-BD-047)**:
  - Wired natural wolf density-boost reinforcement spawning (`BD_WOLF_SPAWN_DENSITY_BOOST` and `BD_WOLF_PACK_CLUSTER_SIZE`) into `WolfMixin.finalizeSpawn` via `WolfReinforcementSpawnHelper.tryTriggerDensityBoost(...)` across Fabric and Forge/NeoForge, restoring full multi-era parity with `26.x`.
  - Implemented independent per-wolf horizontal scatter (up to 4 attempts in `±8` blocks skipping `(0, 0)`), loaded-chunk guards (`hasChunkAt`) preventing `WorldGenRegion` / C2ME deadlocks, `MOTION_BLOCKING_NO_LEAVES` heightmap surface resolution within `|dy| <= 12` blocks, and bounded `+4..-4` local overhang floor fallback scans.
  - Enforced sturdy non-leaf floor validation, empty foot and head collision shapes, bounding-box clearance (`noCollision` with `0.20` XZ inflation), recursive `REINFORCEMENT` / non-null `groupData` exclusions, and strict rejection of fluids, fire, magma, campfires, powder snow, sweet berry bushes, cacti, cobwebs, and wither roses.

## [1.7.21+1.20.1] - 2026-11-19

### Fixed
- **Registered 12 Missing GameRules & Eliminated `/betterdogs status` and `/betterdogs reset` NullPointerExceptions (`BetterDogsGameRules`, `BetterDogsCommand`, `CommandSuggestionsHelper`) (BL-BD-067)**:
  - Assigned and registered all 12 previously uninitialized `GameRules.Key<?>` fields (`BD_DOG_GENETICS_ENABLED`, `BD_MAX_SCALE_DEVIATION`, `BD_ARCHETYPES_ENABLED`, `BD_ARCHETYPE_DISTRIBUTION_MODE`, `BD_CANINE_EXPLOSIVE_REFLEX_ENABLED`, `BD_HAZARD_FLEE_RADIUS`, `BD_FLEE_SPEED_MULTIPLIER`, `BD_BALLISTIC_EVASION_ENABLED`, `BD_EVASION_REACTION_TICKS`, `BD_EVASION_LATERAL_IMPULSE`, `BD_PROJECTILE_INTERCEPT`, `BD_INTERCEPTOR_OWNER_HEALTH_THRESHOLD`) in `BetterDogsGameRules.init()` along with all 24 `DynamicGameRuleManager` snake_case and camelCase aliases.
  - Refactored `BetterDogsCommand` to populate rule maps lazily and idempotently via `ensureRulesPopulated()` (protecting against classloading before `BetterDogsGameRules.init()`), added null-safe key and `rules.getRule(...)` guards across `executeStatus`, `executeGet`, `executeSet`, and `executeReset` so NPEs cannot occur even on partial/synthetic `GameRules`, aligned `bd_max_scale_deviation` default from `25` to `30`, and wired all 10 remaining missing rules with `[min, max]` integer range validation in `executeSet`.
  - Updated `CommandSuggestionsHelper` (`BOOLEAN_RULES`, `INTEGER_RULES`, and canonical camelCase-to-snake_case normalization in `normalizeRuleName`) so `/betterdogs get` and `/betterdogs set` consistently resolve, suggest, and validate all 12 rules and their aliases.

## [1.7.20+1.20.1] - 2026-11-19

### Fixed
- **Eliminated Inverted Aggressive Follow Teleport Clamping & Restored Catchup Parity (`PersonalityFollowOwnerGoal`, `WolfCatchupHelper`) (BL-BD-046)**:
  - Replaced the inverted `startDist > 16.0f -> 32.0f` clamp in `PersonalityFollowOwnerGoal.getTeleportThreshold()` with monotonic `calculateTeleportThreshold(startDist) = Math.max(startDist + 16.0f, 32.0f)`, restoring a full running catch-up window (`[25.0, 41.0)` blocks by default) before teleportation triggers.
  - Wired `PersonalityFollowOwnerGoal.calculateBaseStartDistance(Wolf)` to query `BetterDogsGameRules.getInt(...)` (`BD_AGGRO_FOLLOW_START`, `BD_PACI_FOLLOW_START`, `BD_NORMAL_FOLLOW_START`) with server `GameRules` priority and safe fallback preservation, added `recalcTimer` pathfinding throttling, removed the premature `navigation.stop()` inside `tick()` below `startDist`, and enforced `!isPassenger()`, `!isLeashed()`, and `!owner.isSpectator()` follow and teleport guards.
  - Lowered `BD_AGGRO_FOLLOW_START` / `aggressiveFollowStart` defaults from `50` to `25` blocks across `BetterDogsGameRules`, `BetterDogsConfig`, `BetterDogsCommand`, `YaclScreenHelper`, `WolfMixin`, `vanilla-outsider-better-dogs.json`, and `en_us`/`id_id` localizations (leaving combat chase distance `50` and detection range `20` untouched), and added `WolfCatchupHelper.getCatchupTeleportDistance(wolf, isFlying)` parity.

## [1.7.19+1.20.1] - 2026-11-18

### Fixed
- **Resolved Permanent Play Disqualification & Static UUID Heap Leaks (`SmallFightHelper`) (BL-BD-043)**:
  - Moved live entity play penalty, sparring cooldown, and hierarchy correction snap state to entity-first `WolfExtensions` storage (`SmallFightHelper`, `WolfMixin`) across Fabric and NeoForge, eliminating stale fallthrough to `PLAY_PENALTY_TRACKER` once penalty ticks reach `0` so dogs naturally regain play eligibility after their scuffle timeout.
  - Purged residual static UUID entries whenever live `Wolf` state is set, expired, or ticked down to `0` on server/headless worlds (preserving singleplayer client isolation), preventing unbounded static heap leaks on entity unload or death.
  - Bounded UUID-only headless fallback trackers (`PLAY_PENALTY_TRACKER`, `COOLDOWN_EXPIRY`, `ACTIVE_SESSIONS`, and synchronized `LAST_CORRECTION_DISCIPLINER`/`CORRECTION_SNAP_EXPIRY` pairs) to `MAX_TRACKED_UUID_ENTRIES = 1024` while preserving existing UUID test hooks and attacker-match guards.

## [1.7.18+1.20.1] - 2026-11-18

### Fixed
- **Morning Gifts Synchronized with Celestial Day Time & Bed Wake-Up (BL-BD-042)**:
  - Fixed an issue where `WolfGiftHelper.canDeliverGift` omitted the `isMorningOrWaking(level, owner)` time-of-day/wake-up gate and used raw integer division (`level.getDayTime() / 24000L`) for day counts across Fabric and NeoForge.
  - Added active daylight-cycle dimension checks (`hasDaylightCycle`) so non-skylight or fixed-time dimensions (such as the Nether and End) cleanly skip morning gift delivery without errors or gift spam.
  - Unified morning window and day-count math with `Math.floorMod` and `Math.floorDiv` (`getCelestialDayTime`, `calculateDayCount`, `isMorningOrWakingTicks`) to handle negative world times safely while preserving the once-per-day morning gift cooldown.

## [1.7.17+1.20.1] - 2026-11-18

### Fixed
- **Blood Feud Combat Resolution & Retaliation Deadlock (BL-BD-041)**:
  - Fixed an issue where a defending dog in a Blood Feud could not damage the aggressor because friendly-fire protection cancelled all counter-attacks from non-initiating wolves.
  - Implemented bidirectional blood feud damage exemption in `WolfFriendlyFireHelper` so both the initiator and defending target can inflict combat damage and conclude feuds naturally across Fabric and NeoForge.
  - Preserved full friendly-fire protection and lethal health clamping for all non-feuding co-owned packmates and third-party bystanders.

## [1.7.16+1.20.1] - 2026-11-16

### Fixed
- **Restored Full Vanilla-Client Dedicated Server Compatibility (BL-BD-064)**:
  - Special thanks to `QienSnowpoff` for identifying and reporting dedicated server desyncs when unmodded vanilla clients join modded servers!
  - **Dynamic Sound Event Decoupling**: Removed static `BuiltInRegistries.SOUND_EVENT` and `Registries.SOUND_EVENT` registration to prevent registry synchronization freezes on unmodded clients. Implemented dual sound routing in `WolfHowlAudioHelper`: sends direct variable-range sound packets to Better Dogs clients, and gracefully falls back to pitched-down vanilla wolf whines (`[0.50f, 0.80f]`) for vanilla clients.
  - **Multi-Loader Capability Handshake & Forge Handshake Hygiene**: Added optional client capability channel (`betterdogs:client_audio_cap`) receiver on Fabric with raw channel detection, and configured Forge 47.1.106 handshake bypass via `displayTest="IGNORE_SERVER_VERSION"` (`IExtensionPoint.DisplayTest`) and `NetworkHooks.getConnectionData(...)` client query.
  - **Synced Entity Data & Mixin Hygiene**: Removed `BETTERDOGS$DATA_SOCIAL_SCALE`, `BETTERDOGS$DATA_SUBDUED`, and `BETTERDOGS$DATA_SPECTATOR_WAGGING` `EntityDataAccessor` slots and `WolfRendererMixin`, preserving internal tick logic, genetics, personality state, and NBT saves while eliminating entity tracker crashes on vanilla clients.
  - **Translatable Text Resilience**: Converted server-sent player notification components across `DogCommandManager` and `WolfInteractMixin` to `Component.translatableWithFallback` matching `en_us.json`, preventing untranslated translation key popups on unmodded clients.
  - **Advancement Fallbacks & Subtitles**: Added `"fallback"` text across all 15 husbandry advancement JSON definitions and added `"subtitles.betterdogs.entity.wolf.howl"` subtitle localization.

## [1.7.15+1.20.1] - 2026-11-15

### Fixed
- **Friendly-Fire GameRule Polarity & Server Lookup Fallback Fixes (`BL-BD-063`)**:
  - Fixed inverted `BD_FRIENDLY_FIRE` (`bd_friendly_fire_protection`) evaluation and `false` fallback in `WolfFriendlyFireHelper.shouldCancelDamage(...)` so `true` (default) actively protects tamed dogs from accidental owner and co-owned packmate hits and `false` disables friendly-fire cancellation.
  - Updated `BetterDogsGameRules.getBoolean(...)` on server levels to query `level.getGameRules()` directly and return the caller's `fallback` (`true`) when `GameRules` or rule keys are unavailable instead of letting `DynamicGameRuleManager.getBoolean(...)` swallow exceptions/nulls to `false`.
  - Expanded `FriendlyFireTest` and `PackCivilWarImmunityTest` with live toggled `GameRules` (`true` vs `false`), unregistered/null fallback, and source contract checks.

## [1.7.14+1.20.1] - 2026-11-14

### Fixed
- **Pacifist Defensive Retaliation AI** `HurtByTargetGoal.start()` **Wipe & 24m Tether Fixes** (BL-BD-062) *(Reported by Night Dragon(Jasmine) on Discord)*:
  - Special thanks to `Night Dragon(Jasmine)` for reporting Pacifist defensive retaliation behavior on Discord!
  - Overrode `start()` in `PacifistRevengeGoal` to preserve the validated owner-defense attacker across `super.start()`, preventing vanilla `HurtByTargetGoal.start()` from silently wiping `wolf.getTarget()` back to `null` whenever only the owner was struck, and rallying nearby non-Pacifist standing co-owned adult packmates within `16.0` blocks (`alertNearbyPackmates`).
  - Enforced the `24.0`-block (`576.0` squared) owner-defense tether identically in both `canUse()` and `canContinueToUse()` to eliminate 1-tick goal thrash loops at range boundaries while allowing self-defense when the owner is offline (`getOwner() == null`).
  - Added missing `!isAlive()`, `isInSittingPose()`, and `betterdogs$isSittingManually()` defender guards, `stop()` target/state cleanup, and `getSensing() == null` headless safety while keeping Creeper, domestic discipline (`AdultDisciplineHelper`), and co-owned civil-war immunity intact.

## [1.7.13+1.20.1] - 2026-11-14

### Fixed
- 🛡️ **Offline Owner UUID Ownership Parity & Wild Wolf `null == null` Immunity Fixes (`BL-BD-055`)**:
  - Eliminated remaining live `getOwner()` / `isOwnedBy()` ownership bypasses and `null == null` wild-wolf edge cases across `WolfFriendlyFireHelper` (protecting direct and indirect co-owned wolf hits plus offline/cross-dimension owner UUID matches while never cancelling non-living environmental `null`/`null` damage and keeping `BL-BD-041` Blood Feud overrides intact), `PacifistRevengeGoal`, `WolfProjectileInterceptGoal`, `OwnerHurtByTargetGoalMixin`, `SmallFightHelper`, `PlayChoreographyHelper`, and `WolfNemesisHelper`.
  - Enforced UUID-first `PackAudienceHelper.isCoOwned()` / `PlayChoreographyHelper.getOwnerUUID()` ownership evaluation across combat protection, projectile interception, sparring, play choreography, and nemesis grudge broadcasting while owners are offline or in another dimension.

## [1.7.12+1.20.1] - 2026-11-13

### Fixed
- 🛡️ **Offline & Cross-Dimension Pack Co-Ownership Immunity Restored (`BL-BD-053`)**:
  - Fixed `PackAudienceHelper.isCoOwned()` relying exclusively on live entity owner references (`getOwner()`), which dropped Pack Civil War Immunity and domestic discipline owner checks whenever the owner was offline or in another dimension.
  - Updated `isCoOwned()` to enforce tamed status on both wolves and compare persistent owner UUIDs via `PlayChoreographyHelper.getOwnerUUID()`, while rejecting untamed wild wolves and `null == null` matches.

## [1.7.11+1.20.1] - 2026-11-05

### Fixed
- 🐺 **Untamed Wild Wolves Wandering & Roaming AI Restored (BL-BD-040)**:
  - Fixed an issue where natural wild wolves and wild pack leaders in the world became completely immobile statues after spawning due to custom goal registration unconditionally stripping `WaterAvoidingRandomStrollGoal`.
  - Implemented `WildWolfWanderGoal` restoring vanilla-parity ambient wandering for untamed wolves.
  - Ensured seamless dynamic goal deactivation when tamed, seamlessly transitioning to `TamedWanderNearOwnerGoal` with zero stroll duplication or conflicts.

## [1.7.10+1.20.1] - 2026-11-05

### Fixed
- 🐶 **Multi-Puppy Litter Sibling Taming & Ownership Inheritance (BL-BD-039)**:
  - Fixed an issue where extra sibling puppies in litters larger than 1 spawned untamed, unowned, and frozen in place.
  - Sibling puppies now inherit full taming status, owner reference, and blended collar colors deterministic of their parents.
  - Ensured wild wolves breeding preserves 100% untamed parity with zero owner or collar assignments.

## [1.7.9+1.20.1] - 2026-11-05

### Fixed
- 🐺 **Chorus Howl Follower Response & Double Sound Fix (BL-BD-038)**:
  - Resolved unreachable chorus howl follower logic by adding `canJoinHowl()` gating and removing blocking tick requirements.
  - Resolved double sound playback bug by cleanly separating initiator howling in `start()` from follower harmonic response, eliminating duplicate sound and advancement calls in `canUse()`.
  - Added quiet-howler and guarding state filters to chorus candidate discovery, ensuring ineligible dogs never retain active howling ticks.

## [1.7.8+1.20.1] - 2026-11-04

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

## [1.7.7+1.20.1] - 2026-11-04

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

## [1.7.6+1.20.1] - 2026-10-30

### Added
- 🛡️ **5-Pillar Testing & Runtime Verification (BL-BD-018 - Step 2)**: Pillars 2, 3 & 4 Verification Harness.
  - Pillar 2 Concurrency Load Harness: Verified lock-free thread safety under 50,000 concurrent operations across personality UUID rolling, ballistic intercept trajectory prediction, Brigadier command suggestions, and genetics stat inheritance.
  - Pillar 3 Brigadier AST & Permission Contract: Headless validation of root /betterdogs and alias /bd command trees, full subcommand routing, and operator permission guards.
  - Pillar 4 Headless Simulation GameTests: Verified GameRule registration lifecycle, null-level fallback getters, anti-one-shot damage mitigation clamping, and 10-generation genetics bounds.

## [1.7.5+1.20.1] - 2026-10-24

### Added
- 🛡️ **Ballistic Interceptor Suite (BL-BD-021)**: Multi-Era Parity Verification & Full Production Release.
  - Closed-form Time of Closest Approach (TCA) 3D raycast solver calculating incoming projectile threats targeting the owner.
  - Cylinder collision detection against owner bounding box ($r \le 1.25$m, $\Delta y \in [-0.5, 2.0]$m) with bounded reaction lookahead.
  - Deterministic canine archetype defense affinities: Guardian (85%), Fearless (75%), Adventurer (40%), Playful (20%), Glutton (15%), Lazy (5%).
  - Implemented `WolfProjectileInterceptGoal`: Priority `1` bodyguard AI goal scanning 14m sphere around low-health owner for incoming hostile projectiles.
  - Emergency unseat scramble: Sitting guardian dogs dynamically break sitting posture if within 2.5m of low-health owner to execute life-saving interceptions.
  - Heroic Sacrifice Damage Routing & Anti-One-Shot Protection: Guardian dogs absorbing fatal projectile damage intended for their low-health owner are clamped to 1.0 HP rather than dying instantly (if health >= 3.0 HP), with a 20-tick post-intercept invulnerability buffer and `SHIELD_BLOCK` sound / `CRIT` particles.
  - Added GameRules `betterdogs:bd_projectile_intercept` (default: `true`) and `betterdogs:bd_interceptor_owner_health_threshold` (default: `10` HP).

## [1.6.0+1.20.1] - 2026-10-24

### Added
- ☄️ **Ballistic Evasion Reflex (BL-BD-020)**: Athletic canines now dynamically calculate trajectories of incoming heavy ballistic projectiles (Ghast fireballs, Blaze fireballs, Wither skulls) and perform agile lateral dodge hops before impact.
- 🦘 **Emergency Scramble for Sitting Dogs**: Sitting dogs in direct incoming projectile trajectories ($d_{\perp} \le 1.5$m, $\tau \le 20$ ticks) break posture to perform an emergency scramble jump to safety, safely returning to their sitting pose once danger has passed.
- 🛡️ **Intelligent Cliff & Lava Hazard Avoidance**: Lateral dodge calculations evaluate ground safety at the landing destination, automatically inverting the dodge impulse if one side is blocked by lava, fire, or sheer cliffs.
- 💨 **Sensory Cues & Archetype Nuance**: Dodges are punctuated by crisp puff particles and vocal cues. Courageous **Fearless** dogs pant with athletic confidence rather than panic-whining.
- ⚙️ **Dynamic GameRules**: Fully customizable via `betterdogs:bd_ballistic_evasion_enabled`, `betterdogs:bd_evasion_reaction_ticks`, and `betterdogs:bd_evasion_lateral_impulse`.

## [1.5.0+1.20.1] - 2026-10-23

### Added
- 💥 **Canine Explosive Reflex ([BL-BD-006])**:
  - Implemented `FleeExplodingHazardGoal` evasive sprint response away from active explosion threats (primed TNT, End Crystals, swelling Creepers).
  - Added emergency blast scramble breaking sitting postures if within 4 blocks of impending detonation.
  - Added `HazardDetectionHelper` for fast spatial hazard classification.
  - Added dynamic game rules `bd_canine_explosive_reflex_enabled`, `bd_hazard_flee_radius`, and `bd_flee_speed_multiplier`.

## [1.4.0+1.20.1] - 2026-10-23

### Added
- 🎭 **Extensible Canine Personality Archetypes ([BL-BD-013])**:
  - Implemented 6 distinct canine archetypes: Guardian, Playful, Adventurer, Glutton, Lazy, and Fearless.
  - Added deterministic 64-bit seed hashing from UUID to assign archetypes upon taming.
  - Fearless dogs stand their ground against ignited Creepers without fleeing.
  - Adventurer dogs roam further with expanded follow boundaries; Lazy dogs lounge and sit autonomously.
  - Added dynamic game rules `bd_personality_archetypes_enabled` and `bd_personality_distribution_mode`.

## [1.3.0+1.20.1] - 2026-10-21

### Added
- 🧬 **Canine Physical Genetics & Acoustic Voice Pitch Timbre ([BL-BD-012])**:
  - Implemented continuous Gaussian genetic inheritance for movement speed, maximum health, and physical body scaling.
  - Added acoustic voice pitch modulation inversely proportional to body scale via `WolfSoundMixin`.
  - Added `/betterdogs inspect <targets>` command to inspect real-time traits and acoustic timbre.
  - Added dynamic game rules `bd_dog_genetics_enabled` and `bd_max_scale_deviation`.

## [1.2.0+1.20.1] - 2026-10-19

### Added
- 🐕 **Dog Play Choreography AI Suite ([BL-BD-010])**:
  - Implemented `PlayChaseGoal` follow-the-leader chase loops with playful vocalizations and particles.
  - Implemented `OrbitSparringGoal` circular sparring navigation around play partners.
  - Added `PlayChoreographyHelper` for play readiness, hazard checks, and orbit calculations.
  - Added configurable game rules and client options for play frequency and maximum play distance.

## [1.1.2+1.20.1] - 2026-10-17

### Fixed
- ⚙️ **GameRule Standard Identifier Normalization ([BL-BD-025])**: Standardized GameRule identifiers to lowercase snake_case (`bd_dog_play_fighting` and `bd_play_penalty_minutes`) to prevent startup registration issues across platforms while maintaining backward compatibility with legacy translation keys.

## [1.1.1+1.20.1] - 2026-10-12

### Fixed
- 🐺 **Safe Teleportation & Crash Resolution (GitHub Issue #8)**: Fixed a server crash (`NoSuchMethodError: Wolf.randomTeleport`) during owner-follow teleportation by introducing `WolfTeleportHelper` and replacing unsafe vanilla calls with ground-traced safe teleportation bounds.

## [1.1.0+1.20.1] - 2026-10-03

### Added
- 🐾 **Pack Play Sparring & Social Dynamics AI Suite ([BL-BD-001])**:
  - Implemented `SmallFightGoal` harmless play sparring between co-owned companion dogs.
  - Added hierarchy correction dynamics and `AdultDisciplineHelper` alert silencing.
  - Added `PackAudienceHelper` for nearby packmate spectator cheering and tail-wagging.
  - Added comforting treat feeding soothing interaction in `DogTreatHelper`.
  - Added new Husbandry advancements: Roughhousing & Know Your Place.
  - Added dynamic game rules `bd_dog_play_fighting` and `bd_play_penalty_minutes`.

## [1.0.98+1.20.1]
### Added
- 🐾 **Multi-Era Parity Alignment**:
  - Full Jade HUD compatibility suite (`BetterDogsJadePlugin`, `WolfInfoProvider`, `WolfHealthProvider`, `InbredStatusProvider`).
  - YACL v3 client configuration GUI screen helper (`BetterDogsConfig`, `YaclScreenHelper`) with ModMenu integration.
  - 9 Criteria Triggers for advancements (`TameWolfPersonality`, `GuardWolfPersonality`, `InbredWolf`, `OutcrossRunt`, `CureInbred`, `WolfLitter`, `PutUpForAdoption`, `OnPatrol`, `SelfService`).
  - 9 Hive Mind Scheduler Dog Events hooking into Dasik Library's `SocialEventRegistry` (`Begging`, `Correction`, `Fetch`, `Howl`, `IdleCuriosity`, `Retaliation`, `SmallFight`, `Wanderlust`, `Zoomies`).
  - New AI goals: `PathToSoundLocationGoal`, `WildWolfHuntGoal`, and `WolfSeekWaterOnFireGoal`.

## [1.0.91+1.20.1]
### Added
- 🧪 **Uninstallation & Posture Safety Test Suite**: Added automated headless unit tests (`WolfUninstallationTest.java`) verifying transient attribute modifier isolation, Guard Mode uninstallation sitting serialization, and sneak flag auto-sanitization.

## [1.0.90+1.20.1]
### Changed
- 🧬 **Transient Attribute Modifiers**: Migrated personality health, damage, and speed scaling from persistent base attribute overrides to transient `AttributeModifier` instances (`addTransientModifier()`). Modifiers are never serialized to disk by vanilla Minecraft, completely preserving vanilla world balance if the mod is removed.
- 🩹 **Base Stat Healer**: Automatically restores corrupted or over-inflated vanilla base attributes back to standard defaults upon loading.

## [1.0.89+1.20.1]
### Fixed
- 🛡️ **Guard Mode Uninstallation Sitting Guard**: Ensured that dogs actively in Guard Mode serialize `"Sitting": true` to chunk save data. If Better Dogs is uninstalled, vanilla will safely station the dog at its post in a sitting posture rather than having it endlessly chase or teleport to the owner.

## [1.0.88+1.20.1]
### Fixed
- 🛑 **Cliff Safety Sneak Purge**: Removed accidental `shiftKeyDown` flag toggling from cliff edge avoidance, preventing wolves from getting locked in a phantom crouching/sneaking state.
- 🩹 **Entity Load Sanitizer**: Automatically cleanses any lingering sneak flags from tamed wolves upon chunk/world load.

## [1.0.87+1.20.1]
### Changed
- 🏛️ **Dasik Library Integration**: Migrated Better Dogs to declare and consume `dasik-library` (MC 1.20.1) as a mandatory runtime dependency per the Universal Dasik Library Law.

## [1.0.86+1.20.1]
### Added
- 🌐 **Italian (it_it) Localization & Player Guide (11-Language Suite Complete)**:
  - Added complete `assets/betterdogs/lang/it_it.json` matching all 653 translation keys.
  - Added localized player guide in `Doc/Players/index_it_it.md`.
## [1.0.85+1.20.1]
### Added
- 🌐 **Korean (ko_kr) Localization & Player Guide**:
  - Added complete `assets/betterdogs/lang/ko_kr.json` matching all 653 translation keys.
  - Added localized player guide in `Doc/Players/index_ko_kr.md`.
## [1.0.84+1.20.1]
### Added
- 🌐 **French (fr_fr, fr_ca) Localization & Player Guide**:
  - Added complete `assets/betterdogs/lang/fr_fr.json` and `fr_ca.json` matching all 653 translation keys.
  - Added localized player guide in `Doc/Players/index_fr_fr.md`.
## [1.0.83+1.20.1]
### Added
- 🌐 **Japanese (ja_jp) Localization & Player Guide**:
  - Added complete `assets/betterdogs/lang/ja_jp.json` matching all 653 translation keys.
  - Added localized player guide in `Doc/Players/index_ja_jp.md`.
## [1.0.82+1.20.1]
### Added
- 🌐 **Portuguese (pt_br, pt_pt) Localization & Player Guide**:
  - Added complete `assets/betterdogs/lang/pt_br.json` and `pt_pt.json` matching all 653 translation keys.
  - Added localized player guide in `Doc/Players/index_pt_br.md`.
## [1.0.81+1.20.1]
### Added
- 🌐 **German (de_de) Localization & Player Guide**:
  - Added complete `assets/betterdogs/lang/de_de.json` matching all 653 translation keys.
  - Added localized player guide in `Doc/Players/index_de_de.md`.
## [1.0.80+1.20.1]
### Added
- 🌐 **Spanish (es_es, es_mx) Localization & Player Guide**:
  - Added complete `assets/betterdogs/lang/es_es.json` and `es_mx.json` matching all 653 translation keys.
  - Added localized player guide in `Doc/Players/index_es_es.md`.
## [1.0.79+1.20.1]
### Added
- 🌐 **Russian (ru_ru) Localization & Player Guide**:
  - Added complete `assets/betterdogs/lang/ru_ru.json` matching all 653 translation keys.
  - Added localized player guide in `Doc/Players/index_ru_ru.md`.
## [1.0.78+1.20.1]
### Added
- 🌐 **Traditional Chinese (zh_tw, zh_hk) Localization & Player Guide**:
  - Added complete `assets/betterdogs/lang/zh_tw.json` and `zh_hk.json` matching all 653 translation keys.
  - Added localized player guide in `Doc/Players/index_zh_tw.md`.
## [1.0.77+1.20.1]
### Added
- 🌐 **Simplified Chinese (zh_cn) Localization & Player Guide**:
  - Added complete `assets/betterdogs/lang/zh_cn.json` matching all 653 translation keys.
  - Added localized player guide in `Doc/Players/index_zh_cn.md`.
## [1.0.76+1.20.1]
### Added
- ?? **Indonesian (id_id) Full Parity Localization & Player Guide**:
  - Synchronized complete `assets/betterdogs/lang/id_id.json` matching all 653 translation keys with zero untranslated strings.
  - Added localized Indonesian player guide in `Doc/Players/index_id_id.md`.
  - Stripped legacy UTF-8 BOM encoding for pure standard UTF-8 compliance.
## [1.0.75+1.20.1] - 2026-08-22
### Added
- 🍖 **Hoover / Ground Food Scavenger Quirk (`WolfDispositionHelper.java` & `EatGroundFoodGoal.java`)**:
  - Implemented the Hoover behavioral quirk where dogs eagerly scavenge dropped food items from the ground even when at $100\%$ full health.
  - **Base Personality Rates**: Aggressive ($70\%$), Normal ($35\%$), Pacifist ($10\%$) with $[-100\%, +100\%]$ UUID variance offset.
  - **Digestion Cooldown**: Enforced a $160\text{ ticks}$ ($8\text{ seconds}$) cooldown between ground food snacks at full health to prevent vacuuming item stacks.
  - **Posture Safety**: Fully respects sitting commands (`isOrderedToSit()`); seated dogs will never break posture.

## [1.0.74+1.20.1] - 2026-08-22
### Changed
- 🧬 **Full-Spectrum [-100%, +100%] UUID Behavioral Variance (`WolfDispositionHelper.java`)**:
  - Expanded individual dog UUID offset range to $[-100\%, +100\%]$ (clamped to $[0\%, 100\%]$).
  - Applied base personality values:
    - **Fetch Reluctance**: Aggressive ($10\%$), Normal ($30\%$), Pacifist ($60\%$).
    - **Storm Fearlessness**: Aggressive ($80\%$), Normal ($40\%$), Pacifist ($10\%$).
    - **Quiet Howling**: Aggressive ($10\%$), Normal ($25\%$), Pacifist ($60\%$).

## [1.0.73+1.20.1] - 2026-08-22
### Changed
- 🧬 **Additive Modifier Behavioral Quirk Model (`WolfDispositionHelper.java`)**:
  - Implemented additive modifier variance model with wide personality spread:
    - **Fetch Reluctance**: Aggressive ($0\text{--}5\%$), Normal ($3\text{--}18\%$), Pacifist ($15\text{--}45\%$).
    - **Storm Fearlessness**: Aggressive ($90\text{--}100\%$), Normal ($10\text{--}35\%$), Pacifist ($0\text{--}15\%$).
    - **Quiet Howling**: Aggressive ($0\text{--}10\%$), Normal ($5\text{--}30\%$), Pacifist ($25\text{--}65\%$).
  - Combined personality baseline percentages with deterministic UUID offsets ($\pm 10\%$ to $\pm 20\%$).

## [1.0.72+1.20.1] - 2026-08-22
### Added
- 🧬 **Personality + UUID Seeded Behavioral Variance (`WolfDispositionHelper.java`)**:
  - Deterministically seeded individual behavioral nuances using 64-bit bit-mixing hashing over `UUID` + `WolfPersonality` + behavior salt (zero NBT storage).
  - ~5% of dogs are organically reluctant to fetch sticks; non-fetchers either curiously tilt their heads (`setIsInterested(true)`) or naturally ignore nearby thrown sticks.
  - ~10% of dogs are naturally fearless during thunderstorms, bypassing storm panic and whimpering.
  - ~15% of dogs are quiet observers who refrain from participating in nocturnal group howling choruses.
- Added automated test suite `WolfDispositionTest`.

## [1.0.71+1.20.1] - 2026-08-22
### Changed
- ✨ **Subtle Particle Feedback for Fetch & Gift Delivery (`WolfFetchHelper.java`, `WolfGiftHelper.java`)**:
  - Reduced excessive happy villager particle burst when dogs return fetched sticks from 6 to a subtle 2 particles with tight spread (`0.15`) and gentle velocity (`0.02`).
  - Reduced morning scavenged gift delivery particle burst from 8 to 2 subtle particles, adhering to Vanilla Outsider aesthetic standards.

## [1.0.70+1.20.1] - 2026-08-18
### Fixed
- 🖼️ **Mod Icon Asset Restoration**:
  - Restored `assets/vanilla-outsider-better-dogs/icon.png` and mirrored it to `assets/betterdogs/icon.png`, resolving the blank default cube icon issue in Fabric Loader and Modrinth launcher.

## [1.0.69+1.20.1] - 2026-08-18 [YANKED - MISSING MOD ICON]
### Removed
- 🧹 **Obsolete Asset Namespace Cleanup**:
  - Purged legacy `assets/vanilla-outsider-better-dogs/` folder to optimize JAR distribution size and eliminate asset duplication.
  - Normalized `assets/betterdogs/lang/en_us.json` to clean 2-space indentation.

## [1.0.68+1.20.1] - 2026-08-18
### Changed
- ⚡ **Hot-Path Zero-Allocation Optimizations (`WolfSafetyMixin.java`, `WolfGuardGoal.java`)**:
  - Replaced intermediate `Vec3` lookahead allocations with direct primitive coordinate math (`Mth.floor`) in cliff safety loops.
  - Replaced `new AABB(guardPos).inflate(4.0)` with direct coordinate `AABB` instantiation in the Pacifist guard soothing aura loop.

## [1.0.67+1.20.1] - 2026-08-18
### Added
- 🥩 **Autonomous Ground Feeding Merit Tracking & Advancement (`EatGroundFoodGoal.java`)**:
  - Pre-filtered disliked/refused food items during ground food entity search scans.
  - Tracked feeding count (`feedCount`) on dogs consuming dropped food from the ground.
  - Added treat affinity rolling, zoomies trigger (120 ticks), and advancement dispatch (`favorite_treat`, `zoomies`) to the dog's online owner upon eating dropped favorite treats.

## [1.0.66+1.20.1] - 2026-08-18
### Fixed
- 📜 **Adoption Flow Polish & 6D Interaction Guarding (`WolfAdoptionHelper.java`, `WolfInteractMixin.java`)**:
  - Enforced strict `InteractionHand.MAIN_HAND` debounce across all adoption validation predicates and interaction handlers.
  - Required `Shift + Right-Click` with Paper for cancelling adoption listings, preventing empty-handed shift-click petting from accidentally cancelling adoption status.

## [1.0.65+1.20.1] - 2026-08-18
### Added
- 🐺 **Custom Chorus Howl SoundEvent Registration (`BetterDogsSoundEvents.java`, `sounds.json`, `WolfHowlHelper.java`)**:
  - Registered `betterdogs:entity.wolf.howl` in `BuiltInRegistries.SOUND_EVENT` (Fabric) and `RegisterEvent` (NeoForge) to provide authentic wolf howling for Minecraft 1.20.1.
  - Defined `sounds.json` mapping pitch-modulated canine vocalizations (`minecraft:mob/wolf/whine`, `minecraft:mob/wolf/growl`) with subtitle support.
  - Implemented natural harmonic pitch spread ($0.85\text{F}$ to $1.20\text{F}$) for cascading pack chorus howls.

## [1.0.64+1.20.1] - 2026-08-17
### Fixed
- 🛡️ **Aggressive Target Goal Creeper Suicide Prevention (`AggressiveTargetGoal.java`)**:
  - Bound target predicate in constructor to filter out Creepers (suicide prevention) and Ghasts (unreachable flight) before target evaluation.
  - Tethered aggressive monster engagement within the owner's detection radius (`bd_aggro_detect_range`, default 16 blocks).

## [1.0.63+1.20.1] - 2026-08-17
### Fixed
- 🐾 **Post-Taming Personality Stat Re-Application (`TamableAnimalMixin.java`, `WolfAdoptionHelper.java`)**:
  - Prevented vanilla tame health reset from clobbering personality attributes (`MAX_HEALTH`, `ATTACK_DAMAGE`, `MOVEMENT_SPEED`, `SCALE`) upon taming.
  - Fully restored newly tamed dog health to 100% of its personality max health upon successful taming.
  - Enhanced adoption flow to re-apply personality stats and automatically un-sit the dog (`wolf.setOrderedToSit(false)`).

## [1.0.62+1.20.1] - 2026-08-17
### Added
- 📐 **Visual Entity Scaling Engine (`WolfRendererMixin.java`, `WolfMixin.java`)**:
  - Implemented network-synchronized physical scaling using `SynchedEntityData` (`DATA_SOCIAL_SCALE`).
  - Added client-side `WolfRendererMixin` scaling dog models with `poseStack.scale(s, s, s)`, ensuring runt puppies ($0.35\text{x}$) and giant dire wolves ($1.45\text{x}$) render with distinct visual stature.
  - Isolated client render mixin in `vanilla-outsider-better-dogs.mixins.json` `"client"` array for 100% headless server classloader safety.

## [1.0.61+1.20.1] - 2026-08-17
### Fixed
- 🐕 **Multi-Puppy Litter Spawning & Co-Parent Inheritance Fix (`WolfLitterHelper.java`, `CommandSuggestionsHelper.java`)**:
  - Fixed coordinate calculation for extra litter siblings (puppies 2–4): siblings now spawn in a safe $\pm 0.4$-block cluster adjacent to `parentA` rather than $(0, 0, 0)$ in the void.
  - Implemented 50/50 co-parent collar color inheritance: extra puppies roll a 50% chance to inherit Parent A's collar dye and 50% chance to inherit Parent B's collar dye.
  - Linked wild puppy pack hierarchy: untamed puppies seamlessly inherit their mother's pack leader UUID upon birth.
  - Cleaned up wildcard imports in `CommandSuggestionsHelper.java`.

## [1.0.60+1.20.1] - 2026-08-17
### Fixed
- 🐾 **Petting & Guard Mode Interaction Disentanglement (`WolfGuardHelper.java`, `WolfPettingHelper.java`, `WolfInteractMixin.java`)**:
  - Re-mapped Guard Mode sentinel post toggling to strictly require holding a **Bone** (`Items.BONE`) while sneaking, consuming 1 Bone per toggle (with creative bypass).
  - Activating Guard Mode now automatically un-sits the dog (`wolf.setOrderedToSit(false)`) so it immediately begins its designated territory patrol.
  - Shift + Right-Click with an **Empty Hand** is now exclusively reserved for intimate human-canine interactions (petting, clearing anger, soothing thunderstorm anxiety).
  - Added a 20-tick (1-second) anti-spam debounce on petting to prevent audio and particle spam when holding right-click.

## [1.0.59+1.20.1] - 2026-08-16
### Added
- 🌍 **Expanded Biome Spawning & Dynamic Climate Variants (`BetterDogsSpawningFabric.java`, Forge Biome Modifiers, `WolfVariantHelper.java`)**:
  - Registered wild wolf spawning across expanded biomes (Plains, Savanna, Savanna Plateau, Windswept Savanna, Badlands, Wooded Badlands, Eroded Badlands, Meadow) for both Fabric (`BiomeModifications.addSpawn`) and NeoForge/Forge (`forge:add_spawns` biome modifiers).
  - Implemented dynamic climate-personality trait biasing: wolves spawned in hot/arid biomes receive +20% Aggressive trait tendencies, while wolves spawned in cold/snowy biomes receive +20% Pacifist trait tendencies.
  - Implemented immediate spawn-time wild pack cluster synchronization, electing dominant Alpha leaders and linking pack follower UUIDs.
- Added automated test suite `WolfSpawnTest`.

## [1.0.58+1.20.1] - 2026-08-16
### Fixed
- 🚨 **Resolved Startup Crash (Superclass Mixin Target Mismatch)**:
  - Removed illegal `@Inject(method = "doHurtTarget")` from `WolfMixin.java` which failed Knot Mixin class transformation at bootstrap because `Wolf` does not declare `doHurtTarget` (it is inherited from `Mob.class`).
  - Moved the `4.0 HP` sustenance kill healing cleanly inside `HuntWhenHurtGoal.java` in pure Java, guaranteeing zero mixin bootstrap errors.

## [1.0.57+1.20.1] - 2026-08-16
### Added
- 🌲 **Wanderlust Roaming AI (`WanderlustGoal.java`)**:
  - Tamed dogs occasionally experience spontaneous exploratory wandering surges (1 in 400 calm ticks, lasting 10 seconds / 200 ticks).
  - Explores the surrounding environment safely within an expanded 28-block perimeter from their owner.
  - Strictly respects sit commands, leash state, guard mode, and cancels immediately if threats arise or owner moves beyond 32 blocks.
- Added automated test suite `WanderlustTest`.

## [1.0.56+1.20.1] - 2026-08-16
### Added
- ⚔️ **Wild Wolf Pack War & Territorial Rivalry Matrix (`WildWolfPackWarGoal.java`, `WildWolfFollowLeaderGoal.java`, `WildWolfTerritorialGoal.java`)**:
  - Implemented dynamic wild pack alpha election and follower synchronization (`WildWolfFollowLeaderGoal`).
  - Added territorial howling standoffs between rival wild packs evaluating configured GameRule matrix chances (`bd_terr_*_war`, `bd_terr_*_merge`).
  - During pack wars, followers fight enemy pack followers within 16 blocks while alphas duel 1v1 (`WildWolfPackWarGoal`).
  - Upon alpha defeat/yield (health < 20%), remaining pack members submit and merge under the victorious alpha (`WolfTerritorialRivalryHelper`).
- Added automated test suite `PackWarTest`.

## [1.0.55+1.20.1] - 2026-08-16
### Added
- 🤺 **Play Fighting & Social Sparring AI (`SmallFightGoal.java`)**:
  - Tamed dogs of the same pack engage in harmless playful sparring/tussles with mock pounces and circling.
  - Spawns happy villager particles, plays panting/playful growl sounds, and deals 0 damage.
  - Concludes after ~6-7 seconds and applies a mutual 30-second cooldown (`betterdogs$setPlayFightCooldown(600)`).
  - Respects player sit commands and immediately breaks off if combat starts.
- Added automated test suite `SmallFightTest`.

## [1.0.54+1.20.1] - 2026-08-16
### Added
- 🩸 **Entity-to-Entity Blood Feud AI (`BloodFeudGoal.java`, `bd_blood_feud_percent`)**:
  - Implemented persistent wolf-to-wolf vendettas by entity UUID.
  - Wolves form lasting blood feuds upon severe disciplinary escalation (`bd_blood_feud_percent`, default 5%) or when a packmate is harmed.
  - Feuding wolves hunt down and duel their nemesis within 20 blocks until one perishes, bypassing standard friendly fire between rivals while respecting player sit commands.
- Added automated test suite `BloodFeudTest`.

## [1.0.53+1.20.1] - 2026-08-16
### Added
- 🐺 **Desperate Low-Health Wild Wolf Hunting (`HuntWhenHurtGoal.java`, `bd_wild_hunt_health_threshold`)**:
  - Wild wolves no longer indiscriminately massacre livestock at 100% full health.
  - Injured wild wolves with health falling below `bd_wild_hunt_health_threshold` (default `50%`) enter desperate hunting mode, targeting small prey (Sheep, Rabbits, Chickens, Foxes) within 16 blocks.
  - Slaying prey in low-health hunting mode directly grants `4.0 HP` (2 hearts) sustenance healing to simulate feasting on the kill.
- Added automated test suite `WildHuntTest`.

## [1.0.52+1.20.1] - 2026-08-16
### Added
- 💥 **Aggressive Puppy Retaliation & Bite Back AI (`BabyBiteBackGoal.java`, `bd_baby_retaliate_percent`)**:
  - Aggressive puppies no longer purely whine submissively when disciplined or attacked; they now retaliate with snap bites and growls.
  - Gated by `bd_baby_retaliate_percent` (default `50%`) upon adult discipline or incoming damage.
  - Delivers a 1.0 HP (0.5 heart) feisty snap nip with attack swing animation and growl sound before resuming normal behavior.
- Added automated test suite `BabyRetaliationTest`.

## [1.0.51+1.20.1] - 2026-08-16
### Added
- 🥩 **Feeding-Gated Merits & Gift System (`WolfGiftGoal.java`, `WolfGiftHelper.java`, `WolfPersistentData.java`)**:
  - Implemented persistent feeding merits tracking (`feedCount`) incremented each time the dog is fed.
  - Dogs require $\ge 10$ feeding merits (`bd_gift_feed_threshold`) before bringing gifts, consuming 10 merits upon delivery.
  - Added accidental player attack demerit penalty (`bd_demerit_accidental_attacks`) resetting accumulated merits upon friendly fire.
- 🐾 **Follower Pack Spacing Offset (`PersonalityFollowOwnerGoal.java`)**:
  - Implemented `FollowerSpacingCache` and dynamic $\sqrt{N-1}$ pack spread offset expanding follower start/stop distances, eliminating clustering and crowding at the player's feet.
  - Added GameRules `bd_tamed_pack_spread_multiplier` (default `100`) and `bd_tamed_pack_spread_max` (default `50`).
- 🌸 **Puppy Curiosity AI (`BabyCuriosityGoal.java`)**:
  - Puppies explore natural vegetation and observe critters when idle.
- Added automated test suite `WolfGiftMeritsTest` and `BabyCuriosityTest`.

## [1.0.50+1.20.1] - 2026-08-16
### Added
- 🪑 **Dog Mounting & Vehicle/Seat Boarding Command Suite (`DogCommandManager.java`, `MoveToVehicleGoal.java`, `BetterDogsTags.java`)**:
  - Implemented stick/command item interaction allowing players crouching with a command item (Stick, Blaze Rod) to select an owned tamed dog and command it to board a vehicle (Boat, Minecart, Horse, Camel, Saddled Pig/Strider) or stair/chair block within 12 blocks.
  - Added `MoveToVehicleGoal` enabling dogs to navigate at 1.25x speed directly to the targeted seat and mount smoothly.
  - Added shift-right-click dismounting command when interacting with a seated dog using a command item.
  - Registered `#vanilla-outsider-better-dogs:command_items` item tag.
  - Added namespaced boolean GameRule `bd_allow_unrestricted_dog_riding` (default: `false`).
  - Added automated unit test suite `DogCommandTest`.

## [1.0.49+1.20.1] - 2026-08-16
### Added
- ⚡ **Full Brigadier `/betterdogs` & `/bd` In-Game Command Suite (`BetterDogsCommand.java`, `CommandSuggestionsHelper.java`)**:
  - Implemented complete in-game Brigadier command tree with root `/betterdogs` and convenient short alias `/bd`.
  - **Welcome & Help** (`/betterdogs`, `/betterdogs help`): Displays formatted syntax reference and command guides for players and administrators.
  - **Categorized Companion Status** (`/betterdogs status`): Visual, color-coded diagnostic overview displaying active states across Personalities & Stats, Environmental Safety, Combat/Tactics, and Genetics/Breeding.
  - **Rule Querying with Flexible Resolution** (`/betterdogs get <rule>`): Queries active GameRule values with full tab completion and shorthand matching (e.g., `cliff_safety` resolves to `bd_cliff_safety`).
  - **Permission-Gated Rule Modification** (`/betterdogs set <rule> <val>`): Allows operators (Permission Level 2) to dynamically adjust boolean toggles and integer modifiers on the fly.
  - **Factory Reset & State Sync** (`/betterdogs reset`, `/betterdogs reload`): Instantly restores all 80+ companion GameRules to factory defaults or confirms active state synchronization.
  - Added automated unit test suite `CommandSuiteTest`.

## [1.0.48+1.20.1] - 2026-08-16
### Added
- 🏆 **Dedicated 13 Husbandry Advancements Tree (`WolfAdvancementHelper.java`)**:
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

## [1.0.47+1.20.1] - 2026-08-16
### Added
- 💬 **Configurable Subtitle & Actionbar Feedback Options (`WolfFeedbackHelper.java`, `BetterDogsGameRules.java`)**:
  - Added namespaced boolean GameRule `bd_actionbar_feedback` (default: `false`) to give players and server hosts full control over companion HUD notifications.
  - When disabled (`false`), HUD/actionbar subtitle text is kept clean and unobtrusive while preserving all natural in-world particle bursts and authentic sound effects.
  - Gated text notifications include: Taming Personality Announcements, Adoption Listing/Cancellation/Adoption alerts, Guard Mode Coordinate Status, and Morning Gift Arrivals.
  - Added automated unit test suite `SubtitleFeedbackTest`.

## [1.0.46+1.20.1] - 2026-08-16
### Added
- 🐺 **Wild Pack Dynamics & Territorial Chorus Howling (`WolfHowlHelper.java`, `GroupHowlGoal.java`, `WildWolfTerritorialGoal.java`)**:
  - Implemented nocturnal skyward chorus howling where wolves tilt their heads skyward (pitch $-45^\circ$) for 3 seconds (60 ticks), prompting nearby pack members within 24 blocks to join in sequential chorus with natural randomized pitch variations.
  - Full moon phases significantly increase the frequency of nocturnal pack howling.
  - Implemented untamed pack territorial dynamics where wild wolves encountering rival wolves within 12 blocks perform threat posturing: Aggressive wolves aggressively challenge and stalk intruders, Pacifist wolves yield and retreat, and Normal wolves hold territorial standoff boundaries.
  - Added automated unit test suite `WildPackDynamicsTest`.

## [1.0.45+1.20.1] - 2026-08-16
### Added
- 🐾 **Puppy Mischief & Adult Disciplinary Correction AI (`WolfMischiefHelper.java`, `BabyMischiefGoal.java`, `AdultCorrectionGoal.java`)**:
  - Puppies playfully bound and stalk towards nearby adult wolves (within 8 blocks) or small critters (chickens, rabbits) at $1.2\times$ speed, nipping playful tail/paw bounces.
  - Adult dogs discipline overly hyperactive misbehaving puppies with a low warning growl (`SoundEvents.WOLF_GROWL`) and a harmless 0-damage disciplinary tap.
  - Disciplined puppies immediately whimper softly (`SoundEvents.WOLF_WHINE`) and enter an 8-second (160 ticks) calm submissive state before resuming normal play.
  - Added automated unit test suite `PuppyMischiefTest`.

## [1.0.44+1.20.1] - 2026-08-16
### Added
- 🎾 **Stick Fetching AI & Favorite Treat Zoomies (`WolfFetchHelper.java`, `WolfFetchGoal.java`, `ZoomiesGoal.java`)**:
  - Implemented stick-throwing fetch mini-game where companion dogs actively track down dropped sticks within 16 blocks at $1.25\times$ speed, pick them up, and return them directly to the owner's feet with happy barks and green sparkles (`ParticleTypes.HAPPY_VILLAGER`).
  - Implemented favorite treat "zoomies" behavior where dogs fed their individual favorite treat enter a 6-second (120 ticks) burst of playful $1.5\times$ sprint loops around the owner with heart/cloud/sparkle trails.
  - Added automated unit test suite `FetchAndZoomiesTest`.

## [1.0.43+1.20.1] - 2026-08-16
### Added
- 🎁 **Morning Gift Bringing AI (`WolfGiftHelper.java`, `WolfGiftGoal.java`)**:
  - Healthy, full-health companion dogs sleeping near their owner wake up and deliver daily morning gifts upon the owner waking from bed.
  - Implemented personality-themed foraging loot pools:
    - **Aggressive**: Bone, Leather, Rotten Flesh, Rabbit Hide, Spider Eye, Arrow.
    - **Pacifist**: Sweet Berries, Apple, Dandelion, Poppy, Honeycomb, Wheat Seeds.
    - **Normal**: Stick, Feather, Flint, String, Clay Ball.
    - **5% Rare Treasure Tier**: Gold Nugget, Emerald, Name Tag, Bone Meal.
  - Companion approaches owner, drops item drop entity at player's feet, barks happily with green sparkle particles (`ParticleTypes.HAPPY_VILLAGER`), and displays Action Bar notice.
  - Tracks `BetterDogsLastGiftDay` NBT key ensuring exactly 1 gift delivery per in-game day.
  - Added automated unit test suite `MorningGiftTest`.

## [1.0.42+1.20.1] - 2026-08-15
### Added
- 📄 **Paper Adoption Ownership Transfer System**:
  - Sneak (Shift) + Right-clicking a tamed dog with `Items.PAPER` lists the dog for adoption (`WolfAdoptionHelper`).
  - Added ambient subtle green/golden sparkles (`ParticleTypes.HAPPY_VILLAGER`) and Action Bar notification indicating the dog is up for adoption.
  - Another player can adopt the listed dog by Sneak (Shift) + Right-clicking with an empty hand, transferring full ownership with heart explosion FX (`ParticleTypes.HEART`) and chime celebration (`SoundEvents.PLAYER_LEVELUP`).
  - The original owner can cancel adoption listing at any time by Sneak + Right-clicking again.
  - Added automated unit test suite `AdoptionSystemTest`.

## [1.0.41+1.20.1] - 2026-08-15
### Added
- 🛡️ **Guard Mode & Sentinel Patrol AI**:
  - Sneak (Shift) + Right-clicking a tamed dog with an empty hand toggles anchored Guard Mode on/off at its current location (`WolfGuardHelper`).
  - Added modern Action Bar HUD feedback displaying `"Guard Mode: Active (X, Y, Z)"` or `"Guard Mode: Inactive"` with shield FX (`ParticleTypes.ENCHANT`) and armor chime.
  - Implemented personality-scaled patrol radii: Aggressive (12-block combat patrol), Pacifist (4-block perimeter + periodic Regeneration I aura), Standard (8-block territory patrol).
  - Dogs actively patrol between waypoints within their assigned territory and automatically leash/sprint back if pushed or lured outside (`WolfGuardGoal`).
  - Added automated unit test suite `GuardModePatrolTest`.

## [1.0.40+1.20.1] - 2026-08-15
### Added
- 🍏 **Golden Apple Inbred Curing Interaction**:
  - Feeding a Golden Apple or Enchanted Golden Apple to an inbred runt dog completely cleanses inbred status (`WolfCureHelper`).
  - Restores full adult size scale potential ($\ge 1.0x$ scale) and full personality combat attributes (removing runt penalties).
  - Enchanted Golden Apples grant temporary Absorption and Regeneration status buffs.
  - Added rewarding celebration FX: green sparkle burst (`ParticleTypes.HAPPY_VILLAGER`) and uplifting level-up chime (`SoundEvents.PLAYER_LEVELUP`).
  - Added automated unit test suite `InbredCureTest`.

## [1.0.39+1.20.1] - 2026-08-15
### Added
- 🧪 **Inbreeding Lineage Tracking & Runt Stat Penalties**:
  - Implemented 1-generation immediate family lineage tracking storing parent UUIDs (`parentUUID1`, `parentUUID2`) on all dogs.
  - Automatically detects parent-child and sibling (full/half) incestuous pairings upon breeding (`WolfInbreedingHelper`).
  - Marked inbred dogs receive authentic runt debuffs: adult scale capped to 0.70x–0.80x, -25% Max Health, -25% Attack Damage, and -15% Movement Speed.
  - Added visual smoke tell: dense smoke puff on birth and subtle ambient smoke particles while moving.
  - Added automated unit test suite `InbreedingLineageTest`.

## [1.0.38+1.20.1] - 2026-08-15
### Added
- 🐕 **Variable Multi-Puppy Litter Sizes**:
  - Implemented realistic canine litter sizes rolling 1 to 4 puppies (`bd_wolf_litter_max_size`, `WolfLitterHelper`).
  - Sibling puppies independently roll personality and adult scale genetics from parents, inheriting owner and mother collar color.
  - Added subtle celebration birth FX with heart particles and gentle high-pitched puppy whimpers (`SoundEvents.WOLF_AMBIENT`).
  - Added automated unit test suite `VariableLitterTest`.

## [1.0.37+1.20.1] - 2026-08-15
### Added
- 📏 **Parental Size Inheritance & Scale Variance**:
  - Implemented mathematical adult size inheritance from parents with natural ±10% genetic variance (`WolfScaleGeneticsHelper`).
  - Clamped strictly between `bd_wolf_min_scale_percent` (0.70x) and `bd_wolf_max_scale_percent` (1.45x).
  - Added natural Gaussian bell-curve generation for freshly spawned wild wolves.
  - Added automated unit test suite `ScaleGeneticsTest`.

## [1.0.36+1.20.1] - 2026-08-15
### Added
- 🧬 **Genetic Personality Inheritance**:
  - Implemented weighted parental trait inheritance when breeding tamed wolves (`WolfGeneticsHelper`).
  - **Same-Trait Parents**: 80% chance to inherit parent personality (`bd_breed_same_chance`), with 10% mutation chance (`bd_breed_same_other_chance`).
  - **Mixed-Trait Parents**: 40% Parent A (`bd_breed_mixed_dominant_chance`), 40% Parent B (`bd_breed_mixed_recessive_chance`), 20% Normal dilution (`bd_breed_diluted_normal_chance`).
  - Added automated unit test suite `GeneticsInheritanceTest`.

## [1.0.35+1.20.1] - 2026-08-15
### Added
- 💖 **Personality Dynamic Stat Scaling & Attribute Modifiers**:
  - Dynamically recalculates max health, attack damage, and base movement attributes when personalities are assigned or loaded (`WolfPersonalityStatHelper`).
  - **Aggressive Dogs**: Enhanced attack power (`bd_aggro_damage`), speed scaling (`bd_aggro_speed_percent`), and configured health (`bd_aggro_health`).
  - **Pacifist Dogs**: High-vitality guardians with increased max health (`bd_paci_health`) and gentle damage (`bd_paci_damage`).
  - Added automated unit test suite `PersonalityStatScalingTest`.

## [1.0.34+1.20.1] - 2026-08-15
### Added
- 🚀 **Fast-Travel Sprint Catchup & Dimension Teleport Sync**:
  - Implemented dynamic catch-up sprint speed scaling (up to 2.0x base speed) whenever owners travel rapidly on mounts (horses, donkeys, camels), boats, minecarts, elytra, or high-speed sprinting (`bd_fast_travel_catchup`).
  - Added interdimensional portal teleport sync helper `WolfCatchupHelper.syncOwnerDimensionTeleport` (`bd_sync_owner_teleport`).
  - Added automated unit test suite `FastTravelCatchupTest`.

## [1.0.33+1.20.1] - 2026-08-15
### Added
- 🛡️ **Friendly Fire Protection & Owner Damage Safeguards**:
  - Intercepts and completely cancels accidental player weapon sweeps, stray projectiles/arrows, and direct owner melee hits against owned dogs.
  - Intercepts and cancels friendly infighting between dogs belonging to the same owner.
  - Fully configurable via the namespaced `bd_friendly_fire` GameRule (defaults to `false` = protected; setting `true` enables vanilla damage).
  - Added automated unit test suite `FriendlyFireTest`.

## [1.0.32+1.20.1] - 2026-08-15
### Added
- 😡 **3-Day Nemesis Memory & Pack Vendetta Combat AI**:
  - Tamed wolves now remember and avenge fallen pack mates or owners killed by hostile mobs.
  - When a tamed wolf dies in combat, the killer's `EntityType` is broadcast to all pack wolves belonging to the same owner within 64 blocks, persisting for 3 in-game days (72,000 game ticks, controlled by `bd_nemesis_duration_days`).
  - Added `WolfNemesisTargetGoal` prioritizing the pack's active Nemesis mob type at highest targeting priority.
  - Added automated unit test suite `NemesisGrudgeTest`.

## [1.0.31+1.20.1] - 2026-08-15
### Fixed
- 🥩 **Full-HP Wolf Breeding & Food Refusal Fix**:
  - Corrected `DogTreatHelper.shouldRefuseFood` logic so tamed wolves at full health can still be fed meat to enter breeding love mode (`canFallInLove()`) or grow baby puppies (`isBaby()`).
  - Food refusal now strictly activates when wolves are adult, at full HP, and unable to breed (already in love or on breeding cooldown).

## [1.0.30+1.20.1] - 2026-08-15
### Added
- 📯 **Acoustic Goat Horn Commands & Pack Horn Overrides**:
  - Implemented tactical acoustic pack commanding via Goat Horn variants across a 64-block range (`bd_horn_command_range`).
  - **Ponder Horn**: Emits an Assemble/Rally signal directing following dogs to path to the sounding player's location (`WolfHornGoal`).
  - **Yearn Horn**: Issues a Stand Up/Resume Follow order commanding sitting dogs to immediately stand and follow.
  - **Sing Horn**: Issues a Hold/Sit command ordering active dogs to sit and clearing all combat targets.
  - **Feel Horn**: Emits a 30-second Pacifist/Calm override (`bd_horn_override_duration`) suppressing aggressive hostile target acquisition.
  - **Seek Horn**: Directs the pack to hunt down and attack the owner's crosshair target or nearest hostile monster.
  - Added automated unit test suite `GoatHornCommandTest`.

## [1.0.29+1.20.1] - 2026-08-15
### Added
- 🖐️ **Shift + Right-Click Petting & Soothe Calming Mechanic**:
  - Owners can now crouch and right-click their tamed dogs with an empty hand to gently pet them.
  - Petting calms active anger, emits comforting heart and note particles with whimper/pant vocalizations, and soothes thunderstorm anxiety for 10 minutes (12,000 game ticks).
  - Added automated unit test suite `PettingSootheTest`.

## [1.0.28+1.20.1] - 2026-08-15
### Added
- ⚡ **Thunderstorm Anxiety & Shelter Seeking AI**:
  - Tamed dogs exhibit realistic anxiety during thunderstorms, whimpering and actively seeking covered indoor shelter blocks.
  - Added personality-based storm anxiety scaling (Pacifists experience 3x anxiety, Aggressive dogs remain fearless on guard).

## [1.0.27+1.20.1] - 2026-08-15
### Added
- 🥩 **Food Refusal & Favorite Treats Begging AI**:
  - Tamed dogs now refuse player-fed food when at full health with a head-tilt animation and whimper response.
  - Dogs discover a permanent favorite treat affinity upon feeding, granting +100% bonus healing and enhanced begging behavior.

## [1.0.26+1.20.1] - 2026-08-15
### Added
- 🍖 **Autonomous Ground Food Foraging & Healing**:
  - Injured tamed dogs automatically detect and seek dropped meat items within 10 blocks to heal themselves.
  - Added food item classification respecting raw and cooked food GameRule toggles.

## [1.0.25+1.20.1] - 2026-08-15
### Added
- 🐺 **Tactical Pack Flanking Encirclement AI**:
  - Implemented multi-angle pack encirclement AI allowing dogs targeting the same entity to spread out into distinct flanking slots rather than clumping.
  - Added line-of-sight and clear terrain raycasting for tactical approach maneuvers.

## [1.0.24+1.20.1] - 2026-08-15
### Changed
- 🛡️ **Single-Purpose Architecture Alignment**:
  - Decoupled cliff edge safety and thermal hazard helpers into dedicated single-responsibility classes (`WolfCliffSafetyHelper` and `WolfHazardHelper`).

## [1.0.23+1.20.1] - 2026-08-15
### Added
- 🔥 **Emergency Thermal Safety & Hazard Evasion**:
  - Implemented automatic evasive backstep when standing within 1 block of Lava, Fire, Magma, or lit Campfires.
  - Implemented autonomous water-seeking extinguish response when burning.
  - Added automated test suite `HazardReactionTest`.

## [1.0.22+1.20.1] - 2026-08-15
### Added
- 🔥 **Active Hazard Detour Navigation**:
  - Implemented `AvoidHazardsGoal` inspecting forward path nodes and intercepting navigation when trajectories lead into Lava, Fire, Magma, or lit Campfires.
  - Prioritized hazard safety at priority 2 in wolf goal selection.
  - Added automated test suite `HazardDetourTest`.

## [1.0.21+1.20.1] - 2026-08-15
### Added
- 🔥 **Thermal Hazard Identification Utility**:
  - Implemented `WolfHazardHelper` providing centralized thermal scanning and classification for Lava, Fire, Soul Fire, Magma Blocks, and lit Campfires (`CampfireBlock.LIT`).
  - Added fast radius-based proximity checks for hazard avoidance navigation.
  - Added automated test suite `HazardDetectionTest`.

## [1.0.20+1.20.1] - 2026-08-14
### Added
- 🏔️ **Cliff Edge Fall Safety Navigation**:
  - Implemented dynamic drop height probing (`WolfSafetyMixin` and `WolfSafetyHelper`) that halts forward navigation, zeroes horizontal momentum, and triggers sneak stance when approaching lethal ledge drops ($>3$ blocks down).
  - Implemented push collision protection (`WolfPushMixin`) preventing entities and mobs from shoving sitting or standing dogs over cliff edges or into hazards.
  - Implemented combat ledge retreat: wolves break pursuit if their combat target plunges over a cliff.
  - Controlled by GameRule `bd_cliff_safety` (default: `true`).

## [1.0.19+1.20.1] - 2026-08-14
### Changed
- 🎨 **Bold Yellow Category Header**: Styled the `BETTER_DOGS` GameRules category name with bold yellow formatting (`ChatFormatting.BOLD, ChatFormatting.YELLOW`) to seamlessly match vanilla category headers in the Edit Game Rules UI screen.

## [1.0.18+1.20.1] - 2026-08-14
### Added
- 🏷️ **Dedicated 'Better Dogs' GameRules Category**:
  - Registered custom `BETTER_DOGS` category via `CustomGameRuleCategory` so all 80+ mod GameRules appear in their own section in the in-game world creation and edit gamerules menu.
  - Aligned all `en_us.json` GameRule titles and tooltip description keys (`gamerule.bd_*`).

## [1.0.17+1.20.1] - 2026-08-14
### Added
- 🤺 **Pacifist Defensive Retaliation AI (`PacifistRevengeGoal`)**:
  - Pacifist wolves now defensively counter-attack hostiles that deal damage directly to the wolf or its owner (`getLastHurtByMob()`).
  - Strict non-aggression: Pacifist wolves will not assist offensive owner attacks and will never target friendly puppies or creepers.

## [1.0.16+1.20.1] - 2026-08-14
### Added
- ⚙️ **80+ GameRules Registry Foundation**:
  - Implemented `BetterDogsGameRules` registering all 80+ namespaced GameRules via Fabric API `GameRuleRegistry.register("bd_*", ...)`.
  - Added NPE-safe static helper accessors `BetterDogsGameRules.getBoolean()` and `BetterDogsGameRules.getInt()`.
  - Added automated test suite `BetterDogsGameRulesTest` asserting registry keys and null-safety.

## [1.0.15+1.20.1] - 2026-08-14
### Changed
- **Exact Minecraft Target Constraint**: Updated `fabric.mod.json` `minecraft` dependency bound to target exact version `"minecraft": "1.20.1"`.

## [1.0.14+1.20.1] - 2026-08-14
### Added
- ⚔️ **Combat AI & Target Selection Mixins**:
  - `OwnerHurtTargetGoalMixin`: Enforces strict Pacifist combat ethics (Pacifist dogs never initiate or assist offensive player attacks; non-aggressive puppies skip offensive targets).
  - `OwnerHurtByTargetGoalMixin`: Implements the domestic Mercy Rule (adult dogs will not attack pet puppies even if the owner took damage from puppy discipline).
  - `HurtByTargetGoalMixin`: Silences pack-wide alarm broadcasts during domestic puppy scuffles.

## [1.0.13+1.20.1] - 2026-08-14
### Added
- 🖼️ **Mod Icon Asset**: Deployed official `icon.png` (235 KB) into `assets/vanilla-outsider-better-dogs/` and registered it in `fabric.mod.json`.
- 📜 **License Packaging**: Embedded GNU GPLv3 `LICENSE` file into release JAR distribution.
- 🎵 **Sound Resources & Audio**: Added `sounds.json` and custom wolf howling audio tracks (`howl1.ogg`, `howl2.ogg`).
- 🌐 **Base Localization**: Deployed `lang/en_us.json` resource bundle.

## [1.0.12+1.20.1] - 2026-08-14
### Added
- 💣 **`FleeCreeperGoal` (100% 26.2 Parity)**: Tamed wolves detect ignited or swelling Creepers within 10 blocks and sprint away at `1.5x` speed with smoke particle trails.
- 🩹 **`WolfFleeLowHealthGoal` (100% 26.2 Parity)**: Wolves below 30% health automatically retreat from combat to preserve life.

## [1.0.11+1.20.1] - 2026-08-14
### Changed
- **Wolf Movement & Sprint Speed Boost**: Upgraded `PersonalityFollowOwnerGoal` base follow speed modifier from `1.0` to `1.25` (fast trot), with `1.35x` sprint catch-up multiplier when > 8 blocks away.

## [1.0.10+1.20.1] - 2026-08-14
### Fixed
- **`fabric.mod.json` `${version}` Expansion Fix**: Added `processResources` property expansion block into `build.gradle`.

## [1.0.9+1.20.1] - 2026-08-14
### Fixed
- 💥 **Taming Particle Level Crash Fix (`NoSuchMethodError`)**: Replaced `wolf.level()` with `wolf.getCommandSenderWorld()`.

## [1.0.8+1.20.1] - 2026-08-14
### Fixed
- 💥 **`TamedWanderNearOwnerGoal` Crash Fix (`NoSuchMethodError`)**: Replaced `owner.position()` with primitive getters.

## [1.0.7+1.20.1] - 2026-08-14
### Fixed
- 💥 **Taming Crash Fix (`NoSuchMethodError`)**: Replaced `wolf.level()` with `wolf.getRandom()`.

## [1.0.6+1.20.1] - 2026-08-14
### Added
- **Proactive `AggressiveTargetGoal` (`NearestAttackableTargetGoal<Monster>`)**.

## [1.0.5+1.20.1] - 2026-08-13
### Fixed
- **Entity AI Goal Registration (`Wolf.registerGoals`)**.

## [1.0.4+1.20.1] - 2026-08-13
### Added
- **Personality Combat AI & Target Selection Rules (`PersonalityTargetGoal`)**.

## [1.0.3+1.20.1] - 2026-08-13
### Added
- **Personality Follow & Teleport AI System (`PersonalityFollowOwnerGoal`)**.

## [1.0.2+1.20.1] - 2026-08-11
### Fixed
- **One-Time Tame Notification**.

## [1.0.1+1.20.1] - 2026-08-11
### Added
- **Distinct Tame Particles**.

## [1.0.0+1.20.1] - 2026-08-11
### Added
- Initial project scaffolding for Minecraft 1.20.1.











