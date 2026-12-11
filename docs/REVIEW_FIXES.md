# Review fixes (v3)

## Build
- Reverted to ForgeGradle 2.3-SNAPSHOT, Gradle 4.9, JDK 8, mappings `stable_39`. ForgeGradle 5 and Gradle 7 cannot build Minecraft 1.12.2.
- CI runs `gradle setupCIWorkspace build` on Gradle 4.9. `gradlew` is still not bundled: run `gradle wrapper --gradle-version 4.9` once.
- `setTranslationKey` -> `setUnlocalizedName` in ModItems/ModBlocks, `createIcon` -> `getTabIconItem` (the stable_39 names). If you switch to newer snapshot mappings, switch these back.

## Bugs
- `ThrallHelper.clear` left the owner tag behind, so expired thralls became permanent. Fixed.
- Thralls could still target and hit their owner. Added `ThrallProtection` (target + attack events).
- Sluglings are `EntityCreature` now, so they survive Peaceful difficulty. They keep targets assigned by the hive.
- Symbiote entity: variant synced to the client, persistent, drops a typed vial, neutral until hurt.
- Symbiote Core releases its symbiote when broken (or blown up); variant rolled from config (Carnage 5%, Anti-Venom 2%).
- Spike/Tendril damage uses the config values and ignores hive members.

## Spec gaps filled
- Suit needs Phase 2, active abilities need Phase 3, suit absorbs fall damage (Phase 2+).
- Loud-sound weakness: note blocks, explosions, thunder, and the new Sonic Bell retract the suit. Radius: `weakness.soundRadius`.
- Hive mind: shared threat targeting, Glowing on members, bonded-player alerts.
- Grapple (C): pulls you to the block you look at (Phase 2 suit).
- Whisper sounds, bond/retract sounds, black/white particles, smoking Meteor Rock, spawn eggs and Carnage/Anti-Venom vials in the creative tab.

Not compiled in the review environment: please build with JDK 8 and send the first error if any.
