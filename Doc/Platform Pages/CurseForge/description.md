<p align="center">
    <a href="https://discord.gg/EV99bgAFqb"><img src="https://img.shields.io/badge/Discord-Join_Community-5865F2?style=for-the-badge&amp;logo=discord&amp;logoColor=white" alt="Join Discord"></a>
    <a href="https://www.curseforge.com/minecraft/mc-mods/fabric-api"><img src="https://img.shields.io/badge/Requires-Fabric_API-blue?style=for-the-badge&amp;logo=fabric" alt="Requires Fabric API"></a>
    <a href="https://neoforged.net"><img src="https://img.shields.io/badge/Supports-NeoForge-orange?style=for-the-badge" alt="Supports NeoForge"></a>
    <a href="https://neoforged.net"><img src="https://img.shields.io/badge/Supports-NeoForge-orange?style=for-the-badge" alt="Supports NeoForge"></a>
    <a href="https://neoforged.net"><img src="https://img.shields.io/badge/Supports-NeoForge-orange?style=for-the-badge" alt="Supports NeoForge"></a>
    <a href="https://www.curseforge.com/minecraft/mc-mods/dasik-libary"><img src="https://img.shields.io/badge/Requires-Dasik_Library-purple?style=for-the-badge" alt="Requires Dasik Library"></a>
    <img src="https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&amp;logo=java" alt="Java">
    <img src="https://img.shields.io/badge/License-GPLv3-green?style=for-the-badge" alt="License">
    <img src="https://img.shields.io/badge/Minecraft-1.20.1_--_26.3+-brightgreen?style=for-the-badge" alt="Minecraft 1.20.1 – 26.3+">
</p>
<h2>🐕 Better Dogs</h2>
<blockquote><p><strong>"Make Wolves Worthy Companions. Smarter, Safer, Livelier."</strong></p></blockquote>
<p>Every Minecraft player knows the pain: you spend hours finding and taming a wolf, and five minutes later it jumps into a 2-block lava pit or walks off a fatal cliff. <strong>Better Dogs</strong> overhauls vanilla wolf AI from the ground up to turn them into intelligent, durable, and highly capable companions. Powered by a high-performance <strong>Event-Driven AI Scheduler</strong>, every mechanic operates with near-zero tick overhead.</p>
<p>Part of the <strong>Vanilla Outsider Collection</strong> — modern mods designed to refine and elevate the vanilla Minecraft experience.</p>
<blockquote><p><strong>1 Jar 1 Version Policy:</strong> I build <strong>1 dedicated JAR for each Minecraft version</strong> (e.g. MC 1.20.1, MC 1.21.1, MC 1.21.11, MC 26.1.2, MC 26.2, MC 26.3). Please download the exact build that matches your Minecraft installation. <strong>Dependency Notice:</strong> - <strong>Modern Era (MC 26.x+):</strong> Requires <strong>Fabric API</strong> AND <a href="https://www.curseforge.com/minecraft/mc-mods/dasik-libary"><strong>Dasik Library</strong></a> <code>>=1.9.0</code>. - <strong>Legacy &amp; Transitional Eras (MC 1.20.1, MC 1.21.x):</strong> Self-contained builds requiring only <strong>Fabric API</strong>.</p></blockquote>
<hr>
<h2>✨ Features</h2>
<h3>🧠 Personality Intelligence</h3>
<p>Upon taming, every wolf permanently develops one of three distinct personalities with custom stats, traits, and ambient patrol particles:</p>
<p align="center">
  <img src="https://cdn.modrinth.com/data/cached_images/bcda6a78fa3159bc710566a2cbedfa1e94a03930.png" alt="Aggressive Personality" width="30%">
  <img src="https://cdn.modrinth.com/data/cached_images/6d8c999c94d61346d925ecadd1f2655ef412bb0d.png" alt="Pacifist Personality" width="30%">
  <img src="https://cdn.modrinth.com/data/cached_images/8722821ac9f7e1b6ca653e77cf90cf83dff2c432.png" alt="Normal Personality" width="30%">
</p>
<ul>
  <li>💢 <strong>Aggressive (The Vanguard)</strong>: Proactively scouts up to 10 blocks ahead of the owner, targets hostiles up to 20 blocks away (+15% speed, -15% damage, -10 HP offset, 10% low-health flee chance). Emits red patrol dust (<code>0xFF3333</code>).</li>
  <li>❤️ <strong>Pacifist (The Sentinel)</strong>: Follows closely within 6 blocks (+20 HP bonus, -10% speed, +15% damage, +50% knockback, 100% low-health flee chance). Emits green/teal patrol dust (<code>0x00FF88</code>). Warns you of nearby monsters with vocal growls and alert stances.</li>
  <li>✨ <strong>Normal (The Balanced Companion)</strong>: Follows reliably within 10 blocks (balanced stats, 50% low-health flee chance). Emits golden patrol dust (<code>0xFFD700</code>).</li>
</ul>
<hr>
<h3>🛡️ Tamed Wolf Guard Mode</h3>
<p align="center">
  <img src="https://raw.githubusercontent.com/Rifaditya/Vanilla-Outsider-Better-Dogs/26.2-core-alignment/Doc/Media/Gallery/guard_mode_activation.png" alt="Guard Mode Activation" width="48%">
  <img src="https://raw.githubusercontent.com/Rifaditya/Vanilla-Outsider-Better-Dogs/26.2-core-alignment/Doc/Media/Gallery/guard_mode_deactivation.png" alt="Guard Mode Deactivation" width="48%">
</p>
<p>Shift-Right-Click (<strong>Sneak + Right-Click</strong>) your tamed wolf with a <strong>Bone</strong> in your main hand to anchor them to their current spot in <strong>Guard Mode</strong> (consuming 1 bone).</p>
<ul>
  <li><strong>Posture Preservation</strong>: Seated wolves remain sitting in a stationary sentry posture at their guard post without breaking posture.</li>
  <li><strong>Personality Patrol Styles</strong>:</li>
  <li><strong>Aggressive</strong>: Active polygon perimeter sweep patrolling up to 12 blocks around the post.</li>
  <li><strong>Normal</strong>: Radial sweeps (patrol disabled by default — range <code>0</code>).</li>
  <li><strong>Pacifist</strong>: Tight orbital circular sweeps within 3 blocks.</li>
  <li><strong>Watchdog Alarms &amp; Threat Pointing</strong>: When hostile mobs approach a Pacifist guard, the dog stands, freezes, looks directly at the closest monster, emits directional red dust particles, and growls according to its unique sound variant.</li>
</ul>
<p align="center">
  <img src="https://raw.githubusercontent.com/Rifaditya/Vanilla-Outsider-Better-Dogs/26.2-core-alignment/Doc/Media/Gallery/particle_aggressive.png" alt="Aggressive Guard Particle" width="30%">&nbsp;<img src="https://raw.githubusercontent.com/Rifaditya/Vanilla-Outsider-Better-Dogs/26.2-core-alignment/Doc/Media/Gallery/particle_pacifist.png" alt="Pacifist Guard Particle" width="30%">&nbsp;<img src="https://raw.githubusercontent.com/Rifaditya/Vanilla-Outsider-Better-Dogs/26.2-core-alignment/Doc/Media/Gallery/particle_classic.png" alt="Classic/Normal Guard Particle" width="30%">
</p>
<hr>
<h3>📄 Wolf Ownership Transfer (Adoption)</h3>
<p>Transfer ownership of your tamed companion to another player safely and seamlessly:</p>
<p align="center">
  <img src="https://raw.githubusercontent.com/Rifaditya/Vanilla-Outsider-Better-Dogs/26.2-core-alignment/Doc/Media/Gallery/wolve_is_ready_for_adoption_image.png" alt="Wolf Ready for Adoption" width="85%">
  <br><br>
  <img src="https://raw.githubusercontent.com/Rifaditya/Vanilla-Outsider-Better-Dogs/26.2-core-alignment/Doc/Media/Gallery/adoption_called_off_image.png" alt="Adoption Called Off" width="85%">
</p>
<ol>
  <li><strong>Initiate Adoption</strong>: Shift-Right-Click your tamed wolf with <strong>Paper</strong>. The wolf sits down, clears aggression, and emits a sparkling <strong>Rose Pink</strong> particle trail.</li>
  <li><strong>Claiming</strong>: Any non-owner player can right-click the adoptable wolf with an empty main hand to claim them as their new companion.</li>
  <li><strong>Safety Protection</strong>: Taking any damage or a normal right-click by the original owner immediately cancels the adoption state.</li>
</ol>
<hr>
<h3>🦯 Select-and-Ride Command System</h3>
<p>Command your tamed wolves to ride vehicles, mounts, boats, minecarts, or modded chairs with accurate sitting poses:</p>
<p align="center">
  <strong>🎬 Video Tutorial: Select-and-Ride Command System</strong><br>
  <em>Click the thumbnail or button below to watch the feature showcase on YouTube</em><br><br>
  <iframe width="560" height="315" src="https://www.youtube-nocookie.com/embed/pv7-6xaip-Y" title="YouTube video player" frameborder="0" allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share" allowfullscreen></iframe><br><br>
  <a href="https://youtu.be/pv7-6xaip-Y" target="_blank" rel="noopener">
    <img src="https://img.shields.io/badge/▶️_Watch_Video-Play_on_YouTube-FF0000?style=for-the-badge&amp;logo=youtube&amp;logoColor=white" alt="▶️ Play Video on YouTube">
  </a>
</p>
<ul>
  <li><strong>Selection</strong>: Shift-Right-Click your tamed wolf with a standard <strong>Stick</strong>, <strong>Blaze Rod</strong>, or <strong>Breeze Rod</strong> to select them (plays a chime and emits a golden particle ring).</li>
  <li><strong>Mount Target</strong>: Right-click any vehicle (Boat, Minecart, Horse, Camel, Donkey, Mule, Skeleton Horse, or modded Chair/Stair) to direct the wolf into the seat.</li>
  <li><strong>Natural Sitting Pose</strong>: Wolves maintain a natural, upright sitting pose while riding vehicles instead of floating or standing awkwardly.</li>
</ul>
<hr>
<h3>📏 Dynamic Size &amp; Attribute Scaling</h3>
<p>Every wolf features continuous, genetics-driven body scaling (70% to 145%) utilizing Minecraft's native <code>Attributes.SCALE</code>:</p>
<p align="center">
  <img src="https://raw.githubusercontent.com/Rifaditya/Vanilla-Outsider-Better-Dogs/26.2-core-alignment/Doc/Media/Gallery/the%20scale%20image.webp" alt="Dynamic Size &amp; Attribute Scaling" width="85%">
</p>
<ul>
  <li><strong>Physical &amp; Stat Correlation</strong>: Physical size scales health pools and attack damage proportionally.</li>
  <li><strong>Unique Sound Variant Lottery</strong>: Scale, genetics, and personality deterministically seed a unique audio sound variant (Classic, Big, Cute, Puglin, Angry, Grumpy, Sad) with individual pitch offsets.</li>
</ul>
<hr>
<h3>🤝 Advanced Social AI &amp; Pack Genetics</h3>
<ul>
  <li><strong>Multi-Puppy Litters</strong>: Breeding can produce litters of 1 to 4 puppies, each rolling independent personality traits, mutations, and scale factors.</li>
  <li><strong>Adult Disciplinary Correction</strong>: Aggressive adult pack members gently discipline mischievous puppies to prevent chaotic death loops.</li>
  <li><strong>Food Quirks</strong>: Dogs possess individual dietary traits — enthusiastic "Hoovers" eagerly scavenge dropped food from the ground, while selective lineages refuse ground scraps.</li>
  <li><strong>Social Bonding &amp; Affinity</strong>: Packmates build mutual affinity over time, preventing accidental infighting and suppressing blood feud retaliation.</li>
</ul>
<hr>
<h3>🐕 Harmless Pack Play Sparring AI Suite</h3>
<p>Tamed dogs within the same pack can now engage in natural, non-lethal play fighting and social hierarchy dynamics:</p>
<ul>
  <li>🤼 <strong>Playful Sparring Rounds</strong>: Co-owned dogs of the same pack initiate gentle sparring sessions featuring playful circles, dynamic pouncing, and tail wagging. Play fighting is completely non-lethal and never causes death.</li>
  <li>🐺 <strong>Adult Hierarchy Correction Snap</strong>: Calm adult pack members deliver a gentle discipline snap (0 damage to puppies with a gentle growl, 0.5 hearts to adults) when overly energetic packmates pounce repeatedly (3–5 times). This immediately calms the room, silences alerts, and suppresses retaliation feuds.</li>
  <li>⏱️ <strong>Play Timeout Penalties</strong>: Disciplined dogs receive a 10-minute timeout penalty (<code>betterdogs:bd_play_penalty_minutes</code>), adopting a subdued tail posture and emitting gentle submissive whines when petted.</li>
  <li>🍖 <strong>Comforting Treat Soothing</strong>: Feeding a disciplined dog comforting treats (bones, cooked or raw meats) soothes their mood, reducing their timeout penalty by 10% per treat.</li>
  <li>👥 <strong>Pack Audience Spectating</strong>: Nearby packmate dogs within 6 blocks pause to spectate sparring matches with excited tail wags.</li>
</ul>
<hr>
<h3>🛡️ Smart Survival AI</h3>
<ul>
  <li><strong>Cliff Safety</strong>: Wolves detect fatal falls (>3 blocks) and ledge edges, halting dangerous chases.</li>
  <li><strong>Hazard Avoidance</strong>: Intelligently paths around lava, fire, drowning hazards, and <strong>Magma Blocks</strong>.</li>
  <li><strong>Wolf-on-Wolf Collision Push Safety</strong>: When colliding with a packmate perched near a cliff or hazard, wolves immediately halt navigation to avoid pushing them into danger.</li>
  <li><strong>Fire Survival AI</strong>: Burning wolves break their sitting posture in an emergency and sprint toward the nearest water body within 16 blocks to extinguish themselves.</li>
  <li><strong>Creeper Blast Evasion</strong>: Tamed dogs detect swelling creepers and sprint radially away at speed.</li>
  <li><strong>Scaled Whimpering</strong>: Low-health whimpering dynamically scales to <code>< 50% max HP</code> (preventing healthy runts from constant crying).</li>
</ul>
<hr>
<h3>💥 Canine Explosive Reflex &amp; Ballistic Evasion</h3>
<ul>
  <li><strong>Canine Explosive Reflex</strong> (<code>betterdogs:bd_canine_explosive_reflex_enabled</code>): Dogs detect imminent explosions and hazards within a configurable radius (default 14 blocks) and flee at 170% speed.</li>
  <li><strong>Ballistic Evasion Reflex</strong> (<code>betterdogs:bd_ballistic_evasion_enabled</code>): Tamed wolves react to incoming projectiles within a configurable reaction window (default 20 ticks) and dodge with a lateral impulse.</li>
  <li><strong>Ballistic Interceptor</strong> (<code>betterdogs:bd_projectile_intercept</code>): Loyal dogs intercept projectiles aimed at their owner when the owner's health drops below a threshold (default 10 hearts).</li>
</ul>
<hr>
<h3>📯 Goat Horn Command System</h3>
<ul>
  <li><strong>Horn Commands</strong> (<code>betterdogs:bd_horn_commands_enabled</code>): Blow a Goat Horn to broadcast commands to all tamed wolves within range (default 64 blocks). Dogs navigate to the horn-call target position for a configurable duration (default 600 ticks).</li>
</ul>
<hr>
<h3>🏰 Dynamic Territoriality &amp; Wild Pack Wars</h3>
<p>Wild wolf packs roam as organized units led by an Alpha leader:</p>
<ul>
  <li><strong>Territorial Encounters</strong>: When rival packs meet, leaders negotiate outcomes based on personality:</li>
  <li><strong>Aggressive vs. Aggressive</strong>: Triggers an intense 1v1 Leader Duel.</li>
  <li><strong>Aggressive vs. Pacifist / Normal</strong>: Forces submissive pack mergers or peaceful retreats.</li>
  <li><strong>Pacifist vs. Pacifist</strong>: Both packs peacefully retreat in opposite directions.</li>
</ul>
<hr>
<h3>🌕 Restored Howling Soundscapes &amp; Zoomies</h3>
<ul>
  <li><strong>Pack-Wide Howling</strong>: Under a full moon, pack leaders initiate howling choruses using restored classic wolf howl sound files.</li>
  <li><strong>Morning &amp; Rain Zoomies</strong>: Happy, healthy dogs occasionally burst into playful high-speed sprints in the morning or during fresh rainfall.</li>
</ul>
<hr>
<h3>🔍 Jade Mod HUD Integration</h3>
<ul>
  <li><strong>Dynamic Numeric Health</strong>: Displays exact numeric health values (<code>HP: X / Y</code>) and hearts.</li>
  <li><strong>Inbred Status Tag</strong>: Displays genetic lineage and inbred warnings in tooltips.</li>
  <li><strong>Favorite Treat Discovery</strong>: Identifies your dog's secret favorite treat once fed.</li>
</ul>
<hr>
<h3>💻 Server-Side Optional &amp; Client Gating</h3>
<ul>
  <li><strong>Server-Side Optional</strong>: Fully functional on dedicated servers even if connecting clients do not have the mod installed!</li>
  <li><strong>In-Game GUI Config</strong>: Seamlessly integrates with <strong>ModMenu</strong> + <strong>Cloth Config</strong> / <strong>YACL v3</strong>.</li>
</ul>
<p align="center">
  <img src="https://raw.githubusercontent.com/Rifaditya/Vanilla-Outsider-Better-Dogs/26.2-core-alignment/Doc/Media/Gallery/Cloth%20config%20sreen.webp" alt="Cloth Config Screen" width="85%">
</p>
<hr>
<h2>📊 Quick Reference &amp; Mechanics Matrix</h2>
<h3>🐺 Personality Comparison Table</h3>
<table>
  <thead>
    <tr>
      <th>Personality</th>
      <th>Base HP Offset</th>
      <th>Speed Modifier</th>
      <th>Damage Modifier</th>
      <th>Follow Distance</th>
      <th>Low-HP Flee Chance</th>
      <th>Patrol Pattern</th>
      <th>Patrol Particles</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><strong>Aggressive</strong> 💢</td>
      <td><code>-10 HP</code></td>
      <td><code>+15%</code></td>
      <td><code>-15%</code></td>
      <td><code>10 blocks</code></td>
      <td><code>10%</code></td>
      <td>Perimeter Sweep (12m)</td>
      <td>Pure Red (<code>0xFF3333</code>)</td>
    </tr>
    <tr>
      <td><strong>Pacifist</strong> ❤️</td>
      <td><code>+20 HP</code></td>
      <td><code>-10%</code></td>
      <td><code>+15%</code></td>
      <td><code>6 blocks</code></td>
      <td><code>100%</code></td>
      <td>Orbital Sweep (3m)</td>
      <td>Teal / Green (<code>0x00FF88</code>)</td>
    </tr>
    <tr>
      <td><strong>Normal</strong> ✨</td>
      <td><code>+0 HP</code></td>
      <td><code>+0%</code></td>
      <td><code>+0%</code></td>
      <td><code>10 blocks</code></td>
      <td><code>50%</code></td>
      <td>Radial Sentry (disabled)</td>
      <td>Golden Yellow (<code>0xFFD700</code>)</td>
    </tr>
  </tbody>
</table>
<h3>🧬 Breeding Genetics Inheritance Matrix</h3>
<table>
  <thead>
    <tr>
      <th>Parent Personalities</th>
      <th>Primary Offspring Outcome</th>
      <th>Secondary Mutation Outcome</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><strong>Same Traits</strong> (e.g. Aggro + Aggro)</td>
      <td><code>80%</code> Inherits Parent Personality</td>
      <td><code>10%</code> Mutates to alternative personality</td>
    </tr>
    <tr>
      <td><strong>Normal + Non-Normal</strong></td>
      <td><code>40%</code> Dominant Normal</td>
      <td><code>40%</code> Recessive Non-Normal</td>
    </tr>
    <tr>
      <td><strong>Aggressive + Pacifist</strong></td>
      <td><code>50%</code> Dilutes into Normal</td>
      <td><code>25%</code> Mutates to Aggressive / Pacifist</td>
    </tr>
  </tbody>
</table>
<hr>
<h2>⌨️ In-Game Commands</h2>
<p>All commands are registered under <code>/betterdogs</code> (alias <code>/bd</code>) and support rich tab-completion:</p>
<table>
  <thead>
    <tr>
      <th>Command</th>
      <th>Permission</th>
      <th>Description</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><code>/betterdogs help</code></td>
      <td>All</td>
      <td>Displays the in-game command reference handbook.</td>
    </tr>
    <tr>
      <td><code>/betterdogs status</code></td>
      <td>All</td>
      <td>Displays current mod configuration and core active parameters.</td>
    </tr>
    <tr>
      <td><code>/betterdogs get <rule></code></td>
      <td>All</td>
      <td>Reads the live value of any namespaced GameRule.</td>
    </tr>
    <tr>
      <td><code>/betterdogs set <rule> <value></code></td>
      <td>OP (Level 2)</td>
      <td>Updates the live value of a GameRule in real-time.</td>
    </tr>
    <tr>
      <td><code>/betterdogs reset</code></td>
      <td>OP (Level 2)</td>
      <td>Restores all Better Dogs GameRules to factory defaults.</td>
    </tr>
    <tr>
      <td><code>/betterdogs reload</code></td>
      <td>OP (Level 2)</td>
      <td>Reloads configuration files from disk.</td>
    </tr>
    <tr>
      <td><code>/betterdogs debug action <entity> <action></code></td>
      <td>OP (Level 2)</td>
      <td>Triggers actions (<code>howl</code>, <code>zoomies</code>, <code>mischief</code>, <code>play_fight</code>, <code>retaliation</code>).</td>
    </tr>
    <tr>
      <td><code>/betterdogs debug personality <entity> <type></code></td>
      <td>OP (Level 2)</td>
      <td>Forces a wolf's personality (<code>aggressive</code>, <code>pacifist</code>, <code>normal</code>).</td>
    </tr>
    <tr>
      <td><code>/betterdogs debug territory <entity></code></td>
      <td>OP (Level 2)</td>
      <td>Tests wild territorial pack negotiations.</td>
    </tr>
  </tbody>
</table>
<hr>
<h2>⚙️ Native GameRules &amp; Configuration</h2>
<blockquote><p><strong>💡 Config vs. In-Game GameRules:</strong> The global configuration file only defines default values for newly created worlds. In existing worlds, change settings in-game via the <strong>Edit Game Rules</strong> UI screen or the <code>/gamerule</code> command.</p></blockquote>
<p align="center">
  <img src="https://raw.githubusercontent.com/Rifaditya/Vanilla-Outsider-Better-Dogs/26.2-core-alignment/Doc/Media/Gallery/Gamerule%20Screen%20options.webp" alt="Native GameRules UI" width="85%">
</p>
<h3>Key GameRules Overview</h3>
<table>
  <thead>
    <tr>
      <th>Category</th>
      <th>GameRule Identifier</th>
      <th>Default</th>
      <th>Type</th>
      <th>Description</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><strong>Survival</strong></td>
      <td><code>betterdogs:bd_cliff_safety</code></td>
      <td><code>true</code></td>
      <td>Boolean</td>
      <td>Prevents wolves from walking off fatal cliffs (>3 blocks).</td>
    </tr>
    <tr>
      <td><strong>Survival</strong></td>
      <td><code>betterdogs:bd_wolves_seek_water_on_fire</code></td>
      <td><code>true</code></td>
      <td>Boolean</td>
      <td>Burning wolves sprint to water within 16 blocks.</td>
    </tr>
    <tr>
      <td><strong>Survival</strong></td>
      <td><code>betterdogs:bd_creeper_awareness</code></td>
      <td><code>true</code></td>
      <td>Boolean</td>
      <td>Tamed dogs evade hissing creepers.</td>
    </tr>
    <tr>
      <td><strong>Survival</strong></td>
      <td><code>betterdogs:bd_friendly_fire_protection</code></td>
      <td><code>true</code></td>
      <td>Boolean</td>
      <td>Protects tamed wolves from accidental owner hits.</td>
    </tr>
    <tr>
      <td><strong>Behavior</strong></td>
      <td><code>betterdogs:bd_storm_anxiety</code></td>
      <td><code>true</code></td>
      <td>Boolean</td>
      <td>Enables thunderstorm trembling and whimpering.</td>
    </tr>
    <tr>
      <td><strong>Behavior</strong></td>
      <td><code>betterdogs:bd_zoomies_enabled</code></td>
      <td><code>true</code></td>
      <td>Boolean</td>
      <td>Enables morning and rainfall sprint zoomies.</td>
    </tr>
    <tr>
      <td><strong>Behavior</strong></td>
      <td><code>betterdogs:bd_fetch_enabled</code></td>
      <td><code>true</code></td>
      <td>Boolean</td>
      <td>Enables stick fetch games.</td>
    </tr>
    <tr>
      <td><strong>Guard</strong></td>
      <td><code>betterdogs:bd_guard_patrol_range_aggressive</code></td>
      <td><code>12</code></td>
      <td>Integer</td>
      <td>Patrol radius for Aggressive guard dogs (blocks).</td>
    </tr>
    <tr>
      <td><strong>Guard</strong></td>
      <td><code>betterdogs:bd_guard_patrol_range_normal</code></td>
      <td><code>0</code></td>
      <td>Integer</td>
      <td>Patrol radius for Normal guard dogs (blocks, 0 = disabled).</td>
    </tr>
    <tr>
      <td><strong>Guard</strong></td>
      <td><code>betterdogs:bd_guard_patrol_range_pacifist</code></td>
      <td><code>3</code></td>
      <td>Integer</td>
      <td>Patrol radius for Pacifist guard dogs (blocks).</td>
    </tr>
    <tr>
      <td><strong>Genetics</strong></td>
      <td><code>betterdogs:bd_wolf_litter_max_size</code></td>
      <td><code>4</code></td>
      <td>Integer</td>
      <td>Maximum puppy count in a single litter (1–4).</td>
    </tr>
    <tr>
      <td><strong>Scale</strong></td>
      <td><code>betterdogs:bd_wolf_min_scale_percent</code></td>
      <td><code>70</code></td>
      <td>Integer</td>
      <td>Minimum scale percentage (70%).</td>
    </tr>
    <tr>
      <td><strong>Scale</strong></td>
      <td><code>betterdogs:bd_wolf_max_scale_percent</code></td>
      <td><code>145</code></td>
      <td>Integer</td>
      <td>Maximum scale percentage (145%).</td>
    </tr>
    <tr>
      <td><strong>Social</strong></td>
      <td><code>betterdogs:bd_dog_play_fighting</code></td>
      <td><code>true</code></td>
      <td>Boolean</td>
      <td>Enables playful non-lethal pack sparring between tamed dogs.</td>
    </tr>
    <tr>
      <td><strong>Social</strong></td>
      <td><code>betterdogs:bd_play_penalty_minutes</code></td>
      <td><code>10</code></td>
      <td>Integer</td>
      <td>Duration of submissive timeout penalty after discipline snap (minutes).</td>
    </tr>
    <tr>
      <td><strong>Reflex</strong></td>
      <td><code>betterdogs:bd_canine_explosive_reflex_enabled</code></td>
      <td><code>true</code></td>
      <td>Boolean</td>
      <td>Enables hazard/explosion flee reflex.</td>
    </tr>
    <tr>
      <td><strong>Reflex</strong></td>
      <td><code>betterdogs:bd_ballistic_evasion_enabled</code></td>
      <td><code>true</code></td>
      <td>Boolean</td>
      <td>Enables projectile evasion dodge reflex.</td>
    </tr>
    <tr>
      <td><strong>Reflex</strong></td>
      <td><code>betterdogs:bd_projectile_intercept</code></td>
      <td><code>true</code></td>
      <td>Boolean</td>
      <td>Dogs intercept projectiles aimed at their owner.</td>
    </tr>
    <tr>
      <td><strong>Horn</strong></td>
      <td><code>betterdogs:bd_horn_commands_enabled</code></td>
      <td><code>true</code></td>
      <td>Boolean</td>
      <td>Enables Goat Horn broadcast commands.</td>
    </tr>
    <tr>
      <td><strong>Horn</strong></td>
      <td><code>betterdogs:bd_horn_command_range</code></td>
      <td><code>64</code></td>
      <td>Integer</td>
      <td>Range in blocks for Horn command broadcast.</td>
    </tr>
  </tbody>
</table>
<hr>
<h2>📖 In-Depth How-To &amp; Gameplay Playbook</h2>
<p>Master every interaction in Better Dogs with this comprehensive operational playbook:</p>
<h3>1. Taming &amp; Discovering Personality</h3>
<ul>
  <li>Feed bones to any wild wolf. Upon taming, inspect the floating particle color (Red = Aggressive, Green/Teal = Pacifist, Gold = Normal) or check their Jade HUD tooltip.</li>
</ul>
<h3>2. Shift+Right-Click Gesture Playbook</h3>
<ul>
  <li><strong>Bone + Shift-Right-Click</strong>: Toggles <strong>Guard Mode</strong> (consumes 1 bone). The dog anchors to the spot. Seated dogs remain sitting as sentries.</li>
  <li><strong>Paper + Shift-Right-Click</strong>: Puts your dog up for <strong>Adoption</strong> (sparkling Rose Pink trail). Any non-owner player can right-click with an empty hand to claim them.</li>
  <li><strong>Stick / Blaze Rod / Breeze Rod + Shift-Right-Click</strong>: <strong>Selects</strong> the dog (golden particle ring). Then right-click any vehicle (Boat, Minecart, Horse, Camel, Chair) to command the dog to mount with a seated pose.</li>
</ul>
<h3>3. Selective Breeding &amp; Litter Genetics</h3>
<ul>
  <li>Feed meat to two tamed wolves. Litters produce 1–4 puppies. Puppies inherit parental scale and personality with a small chance of mutation. Outcrossing prevents inbreeding debuffs.</li>
</ul>
<h3>4. Pack Play Sparring &amp; Discipline Dynamics</h3>
<ul>
  <li>Allow tamed packmates to roam freely together to watch them engage in harmless sparring rounds and playful pouncing.</li>
  <li>Overly energetic dogs will receive a calming discipline snap from adult packmates. If disciplined, comfort them with bones or meats to accelerate their timeout recovery by 10% per treat!</li>
</ul>
<h3>5. Reading Audio Cues &amp; Whining</h3>
<ul>
  <li>Whimpering only triggers when health falls below <strong>50% of the dog's maximum HP</strong>. Feed meat to restore health.</li>
  <li>Under a full moon, enjoy the ambient chorus of nocturnal pack howling.</li>
</ul>
<h3>6. In-Game Configuration</h3>
<ul>
  <li>Open <strong>World Settings &rarr; Edit Game Rules</strong> to browse all Better Dogs settings in a dedicated folder, or use <code>/betterdogs set <rule> <value></code> in-game.</li>
</ul>
<hr>
<h2>🧩 Recommended Sister Mods</h2>
<p>If you enjoy <strong>Better Dogs</strong>, these companion mods from the <strong>Vanilla Outsider &amp; Delayed Gratification Collections</strong> plug in seamlessly:</p>
<ul>
  <li>🐾 <a href="https://modrinth.com/mod/dg-natural-reproduction"><strong>Natural Reproduction</strong></a>: Introduces realistic gestation, seasonal breeding cycles, and genetic trait variation across wolves, livestock, and ambient fauna.</li>
  <li>🦇 <a href="https://modrinth.com/mod/vo-better-bats"><strong>Better Bats</strong></a>: Enhances vanilla bats with dynamic 3D Boids murmuration flocking, twilight flight behaviors, and natural cave guano crop fertilization.</li>
  <li>💤 <a href="https://modrinth.com/mod/vanilla-outsider-true-sleep"><strong>True Sleep</strong></a>: Transforms the vanilla sleep skip into a real-time world acceleration experience where furnace smelting and mob growth proceed naturally.</li>
</ul>
<blockquote><p>🌟 <em>Explore the full <a href="https://modrinth.com/collection/vanilla-outsider"><strong>Vanilla Outsider Collection</strong></a> for more mindful vanilla enhancements.</em></p></blockquote>
<hr>
<h3>💬 Join the Community &amp; Get Support</h3>
<p>Looking for help, want to test early beta builds, or vote on upcoming features? Join my official Discord community!</p>
<p align="center">
  <a href="https://discord.gg/EV99bgAFqb">
    <img src="https://img.shields.io/badge/💬_Discord-Join_Community-5865F2?style=for-the-badge&amp;logo=discord&amp;logoColor=white" alt="Join Official Discord">
  </a>
</p>
<hr>
<h2>☕ Support</h2>
<p>If you enjoy <strong>Better Dogs</strong> and the <strong>Vanilla Outsider Collection</strong>, consider fueling future updates!</p>
<p align="center">
  <a href="https://ko-fi.com/dasikigaijin/tip"><img src="https://img.shields.io/badge/Ko--fi-Support%20Me-FF5E5B?style=for-the-badge&amp;logo=ko-fi&amp;logoColor=white" alt="Ko-fi"></a>
  <a href="https://sociabuzz.com/dasikigaijin/tribe"><img src="https://img.shields.io/badge/SocioBuzz-Local_Support-7BB32E?style=for-the-badge" alt="SocioBuzz"></a>
  <a href="https://saweria.co/DasikIgaijinn"><img src="https://img.shields.io/badge/Saweria-Local_Support-FFA500?style=for-the-badge" alt="Saweria"></a>
</p>
<blockquote><p><strong>🇮🇩 Indonesian Users:</strong> SocioBuzz and Saweria support local payment methods (Gopay, OVO, Dana, etc.) if you want to support me without using PayPal/Ko-fi!</p></blockquote>
<hr>
<h2>📜 Credits &amp; Modpack Permissions</h2>
<table>
  <thead>
    <tr>
      <th>Role / Property</th>
      <th>Author / Link</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><strong>Creator / Author</strong></td>
      <td><strong>Dasik</strong> (Rifaditya)</td>
    </tr>
    <tr>
      <td><strong>Community</strong></td>
      <td><a href="https://discord.gg/EV99bgAFqb">Official Discord</a></td>
    </tr>
    <tr>
      <td><strong>Collection</strong></td>
      <td>Vanilla Outsider</td>
    </tr>
    <tr>
      <td><strong>Documentation / Wiki</strong></td>
      <td><a href="https://dasik-mc-studio.pages.dev/vanilla-outsider-better-dogs/"><strong>Official Docs &amp; Wiki</strong></a> <em>(Main)</em> \</td>
      <td><a href="https://github.com/Rifaditya/Vanilla-Outsider-Better-Dogs/wiki">GitHub Wiki</a> <em>(Alternative / 11 Languages)</em></td>
    </tr>
  </tbody>
</table>
<blockquote><p><strong>📦 Modpack Permissions &amp; Distribution:</strong><br> You are fully welcome to include this mod in any modpack on any platform! However, the mod file must be downloaded directly through official distribution channels (<strong>Modrinth</strong> or <strong>CurseForge</strong>). Re-uploading, mirroring, or redistributing the original mod JAR to third-party mirror sites, scraper portals, or unauthorized launchers is strictly prohibited. <br><br> <strong>⚖️ License &amp; Fork Guidelines (No Zero-Change Re-uploads):</strong><br> This project is open-source under the <strong>GNU GPLv3</strong>. You are fully encouraged to inspect the code, learn from it, and fork the repository to create genuine modifications, substantial feature expansions, or community ports—provided your project remains open-source under GPLv3 with proper attribution.<br> <strong>However, straight 1:1 re-uploads, clone forks with no meaningful functional changes, or re-publishing identical builds under different project names (e.g. to farm downloads or rewards) are strictly forbidden.</strong></p></blockquote>
<hr>
<div align="center">

<strong>Made with ❤️ for the Minecraft community</strong>

*Part of the Vanilla Outsider Collection*

</div>