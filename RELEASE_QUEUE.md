# 📋 Vanilla Outsider: Better Dogs Release Queue & Backlog

This file tracks which built versions (from the central archive folder "E:\Minecraft Project\Vanilla Outsider Collections\Better Dogs all version\Archive Jar of all versions") have been manually uploaded to Modrinth/CurseForge.
Open this file in your editor and change `[ ]` to `[x]` when you publish a version.

> **Multi-Loader Note (MC 26.1.2):** Starting from 5.1.1+26.1.2 up to HEAD 5.7.28+26.1.2, all builds are compiled as native Multi-Loader artifacts with dual production JARs: Fabric (`*-fabric.jar`) and NeoForge (`*-neoforge.jar`).

## 🚀 Published & Backlog Queue

- [ ] **Better Dogs 5.7.37+26.1.2** [Fabric + NeoForge] - Migrate `/betterdogs` & `/bd` Command Suite to DasikLibrary v2 (`ModCommandDispatcher` / `GameRuleCommandBridge`) *(Requires DasikLibrary >= 1.14.0)* (BL-BD-023)
- [ ] **Better Dogs 5.7.36+26.1.2** [Fabric + NeoForge] - Interactive Click-to-Suggest `/betterdogs` & `/bd` Help Commands & Root Hint (BL-BD-066)
- [ ] **Better Dogs 5.7.35+26.1.2** [Fabric + NeoForge] - Clarify Low-Health (< 30% HP) Trigger in YACL Flee Chance Descriptions (en_us & id_id) (BL-BD-065)
- [ ] **Better Dogs 5.7.34+26.1.2** [Fabric + NeoForge] - Make Hoover Quirk Rare (~12.3%), Tamed-Only & Toggleable via `bd_hoover_quirk_enabled` / `enableHooverQuirk` (BL-BD-072)
- [ ] **Better Dogs 5.7.33+26.1.2** [Fabric + NeoForge] - Null-Safe Blood Feud Target UUID Matching Across Combat & Target Mixins (BL-BD-056)
- [ ] **Better Dogs 5.7.32+26.1.2** [Fabric + NeoForge] - Halt Leashed Guard Dog Patrol & Aggro Lunges While Preserving Guard Post & Stationary Watchdog Alarm (BL-BD-048)
- [ ] **Better Dogs 5.7.31+26.1.2** [Fabric + NeoForge] - Fix Orphaned Invisible Interaction Seat Entities & Sitting Dogs Chair Boarding (BL-BD-045)
- [ ] **Better Dogs 5.7.30+26.1.2** [Fabric + NeoForge] - Replace Strong Entity Reference Leak in `DogCommandManager.VEHICLE_TARGETS` with Bounded `WeakReference` Pruning (BL-BD-060)
- [ ] **Better Dogs 5.7.29+26.1.2** - Fix Secondary Static Heap Memory Leak in PackAudienceHelper (BL-BD-044)
- [ ] **Better Dogs 5.7.28+26.1.2** [Fabric + NeoForge] - Relocate Client Config/Jade Helpers, Reflective ModMenu Dispatch, Mixin minVersion & Sidedness Audit Enforcement (BL-BD-057)
- [ ] **Better Dogs 5.7.27+26.1.2** [Fabric + NeoForge] - Fix Remaining 8 Inverted SocialEvent Expirations, Dead/Null Target Early-Exit Loops, Howl Timer Reset & Tighten dasik-library >= 1.12.0 (BL-BD-074)
- [ ] **Better Dogs 5.7.26+26.1.2** [Fabric + NeoForge] - Fix Ambient Social Scheduler Catch-22, Null/Inbox Safety & Morning Zoomies Duration (BL-BD-051)
- [ ] **Better Dogs 5.7.25+26.1.2** [Fabric + NeoForge] - Fix Baby Retaliation Reversed Entity Parameter & Aggressive Puppy Provocation Overdamage (BL-BD-050)
- [ ] **Better Dogs 5.7.24+26.1.2** [Fabric + NeoForge] - Fix Sitting Pose State Desync During Movement & AI Transitions (BL-BD-069)
- [ ] **Better Dogs 5.7.23+26.1.2** [Fabric + NeoForge] - Persist Genetic Scale & Modulated Voice Pitch Across Spawn, Ticks, Breeding, Runt & Cure (BL-BD-071)
- [ ] **Better Dogs 5.7.22+26.1.2** [Fabric + NeoForge] - Fix Reinforcement Wolf Suffocation on Sloped Terrain & Unloaded Chunk Guard (BL-BD-047)
- [ ] **Better Dogs 5.7.21+26.1.2** [Fabric + NeoForge] - Fix Inverted Aggressive Follow Teleport Thresholds & Catchup Parity (BL-BD-046)
- [ ] **Better Dogs 5.7.20+26.1.2** [Fabric + NeoForge] - Fix Permanent Play Disqualification & Static UUID Heap Leaks in SmallFightHelper (BL-BD-043)
- [ ] **Better Dogs 5.7.19+26.1.2** [Fabric + NeoForge] - Fix Morning Gifts Broken by Sleep & Monotonic GameTime Desynchronization (BL-BD-042)
- [ ] **Better Dogs 5.7.18+26.1.2** [Fabric + NeoForge] - Blood Feud Friendly Fire Health Clamping Deadlock (BL-BD-041)
- [ ] **Better Dogs 5.7.17+26.1.2** [Fabric + NeoForge] - Restore Vanilla Client Compatibility Across Dedicated Servers (BL-BD-064)
- [ ] **Better Dogs 5.7.16+26.1.2** [Fabric + NeoForge] - Align `BD_FRIENDLY_FIRE` Lethal Clamp, Co-Owned Packmate Protection & Offline Owner Parity (BL-BD-063)
- [ ] **Better Dogs 5.7.15+26.1.2** [Fabric + NeoForge] - Restore Pacifist Defensive Retaliation AI & Fix HurtByTargetGoal Start/Tether Bugs (BL-BD-062)
- [ ] **Better Dogs 5.7.14+26.1.2** [Fabric + NeoForge] - Null-Safe Blood Feud Persistence & Adoption Codec Safety (BL-BD-059)
- [ ] **Better Dogs 5.7.13+26.1.2** [Fabric + NeoForge] - Offline Owner null==null & Live getOwner() Bypass Fixes (BL-BD-055)
- [ ] **Better Dogs 5.7.12+26.1.2** [Fabric + NeoForge] - Rewire WolfCombatMixin wantsToAttack to WolfTargetingHandler (BL-BD-054)
- [ ] **Better Dogs 5.7.11+26.1.2** [Fabric + NeoForge] - Untamed Wild Wolves Wandering AI Fix (BL-BD-040)
- [ ] **Better Dogs 5.7.10+26.1.2** [Fabric + NeoForge] - Multi-Puppy Sibling Taming & Ownership Fix (BL-BD-039)

- [ ] **Better Dogs 5.7.9+26.1.2** [Fabric + NeoForge] - Chorus Howl Follower Response & Pack Harmony (BL-BD-038)
- [x] **Better Dogs 5.7.8+26.1.2** [Fabric + NeoForge] - Tamed Pack Clumping Freeze Resolved & Play Choreography Cooldown (BL-BD-036, BL-BD-037, BL-BD-049)
- [x] **Better Dogs 5.7.7+26.1.2** [Fabric + NeoForge] - Pack Infighting Civil War Immunity & Configurable Sparring Frequency (BL-BD-035)
- [x] **Better Dogs 5.7.6+26.1.2** [Fabric + NeoForge] - 5-Pillar Testing Harness: Concurrency, Brigadier AST & Headless Simulation (BL-BD-018)
- [x] **Better Dogs 5.7.5+26.1.2** [Fabric + NeoForge] - Ballistic Interceptor: Multi-Era Parity Verification & Full Production Release (BL-BD-021)
- [x] **Better Dogs 5.7.4+26.1.2** [Fabric + NeoForge] - Ballistic Interceptor: Heroic Sacrifice Damage Routing, Anti-One-Shot Protection & Sensory Polish (BL-BD-021)
- [x] **Better Dogs 5.7.3+26.1.2** [Fabric + NeoForge] - Ballistic Interceptor: AI Goal Registration in WolfAIMixin (BL-BD-021)
- [x] **Better Dogs 5.7.2+26.1.2** [Fabric + NeoForge] - Ballistic Interceptor: Canine Intercept AI Goal Implementation (BL-BD-021)
- [x] **Better Dogs 5.7.1+26.1.2** [Fabric + NeoForge] - Ballistic Interceptor: Dynamic GameRules, Config Synchronization & Localization (BL-BD-021)

- [x] **Better Dogs 5.7.0+26.1.2** [Fabric + NeoForge] - Ballistic Interceptor: Trajectory Intercept Solver & Disposition Affinity (BL-BD-021)
- [x] **Better Dogs 5.6.0+26.1.2** [Fabric + NeoForge] - Ballistic Evasion Reflex: Dodging Ghast Fireball Trajectories (BL-BD-020)
- [x] **Better Dogs 5.5.0+26.1.2** [Fabric + NeoForge] - Canine Explosive Reflex: Primed TNT, End Crystals & Swelling Creepers Flee Reflex (BL-BD-019)
- [x] **Better Dogs 5.4.0+26.1.2** [Fabric + NeoForge] - Extensible Canine Personality Archetypes: Guardian, Playful, Adventurer, Glutton, Lazy, Fearless (BL-BD-013)
- [x] **Better Dogs 5.3.0+26.1.2** [Fabric + NeoForge] - Canine Physical Genetics: Horse-Like Speed, Health, Scale & Pitch Timbre (BL-BD-012)
- [x] **Better Dogs 5.2.0+26.1.2** [Fabric + NeoForge] (2026-10-19) - Dog Play Choreography AI Suite & Orbit Sparring (MC 26.1.2)

