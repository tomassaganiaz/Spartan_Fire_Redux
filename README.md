# SpartanFire: Redux

Compatibility mod between Spartan Weaponry and Ice and Fire Redux for Minecraft 1.12.2.

Forked from the original SpartanFire RLCraft, adapted for **Ice and Fire Redux** ([tomassaganiaz/Ice_And_Fire_Redux](https://github.com/tomassaganiaz/Ice_And_Fire_Redux)).

## Requirements

- Minecraft 1.12.2
- Forge 14.23.5.2860
- MixinBootstrap / FermiumBooter 1.1.1+
- [Ice and Fire Redux](https://github.com/tomassaganiaz/Ice_And_Fire_Redux) 2.2.8+
- Spartan Weaponry 1.6.0
- LLibrary 1.7.19
- ReachFix 1.1.3
- Baubles 1.5.2
- (Optional) JEI 4.16.1.301
- (Optional) [RLCombat / BetterCombat](https://github.com/tomassaganiaz/Redux_Combat-Master) 2.2.4

## Features (vs original SpartanFire)

### 11 Materials (vs 8 in original)
| Material | Type | Element |
|---|---|---|
| Dragonbone | Base | None |
| Flamed Dragonbone | Blooded | Fire |
| Iced Dragonbone | Blooded | Ice |
| Shocked Dragonbone | Blooded | Lightning |
| Fire Dragonsteel | Endgame | Fire |
| Ice Dragonsteel | Endgame | Ice |
| Lightning Dragonsteel | Endgame | Lightning |
| Desert Myrmex | Chitin | None |
| Jungle Myrmex | Chitin | None |
| Desert Myrmex Stinger | Chitin + Venom | Poison |
| Jungle Myrmex Stinger | Chitin + Venom | Poison |

### New Weapons
- **Parrying Dagger** (11 materials) — not present in original SpartanFire
- **Battleaxe, Boomerang, Mace** — properly registered with models and recipes

### 24 Weapon Types
Katana, Longsword, Rapier, Saber, Greatsword, Battle Hammer, Quarterstaff, Glaive, Warhammer, Scythe, Halberd, Pike, Spear, Lance, Javelin, Throwing Axe, Throwing Knife, Battleaxe, Flanged Mace, Dagger, Boomerang, Longbow, Heavy Crossbow, Parrying Dagger

### Dragonsteel Weapons (NEW — not in original SpartanFire)
- 24 weapons x 3 dragonsteel materials = 72 endgame weapons
- Crafted via **crafting table** with dragonsteel ingots + witherbone handles/poles
- **Custom stats** — significantly higher damage and attack speed than dragonbone
- **Elemental effects** on hit (fire, freeze, chain lightning) for melee weapons
- **Elemental arrows/bolts** — dragonsteel bows/crossbows apply fire/ice/lightning to ANY arrow, not just dragonbone ammo
- **Thrown weapons multiplier** — dragonsteel throwing weapons deal 3.1x damage on hit at full charge
- Parrying dagger blocking animation for all materials

### Dragon Forge Recipes
- Dragonbone weapon + Dragon Blood → Flamed/Iced/Shocked Dragonbone weapon
- Works with all 24 weapon types (original only had sword + bow)

### JEI Integration
- Dragon forge recipes visible in JEI
- Custom recipe categories for venom/flamed/iced/shocked throwing weapons
- Fixed compatibility: MCP-named access transformer bypasses Mixin 0.8.x SRG AT limitations

### RLCombat / BetterCombat Compatibility
- Fully compatible at runtime (was compileOnly in original due to AT conflicts)
- Shared access transformer (`spartanfire_at.cfg`) resolves `ticksInAir`/`ticksInGround` and JEI TextureMap conflicts in both Mixin and coremod environments

### Thrown Weapon Fix
- `ticksInAir` / `ticksInGround` access fixed via MCP-named AT entries
- Thrown daggers, axes, javelins no longer crash on hit

### Elemental Bows & Crossbows (6 total)
- Fire/Ice/Lightning Dragonbone bows
- Fire/Ice/Lightning Dragonsteel bows
- All apply elemental effects to vanilla arrows (no dragonbone arrows required)
- Proper crossbow reload animations (standby, pulling, loaded, firing)

### Model & Texture Overhaul
- 93 dragonsteel textures + animated mcmeta files
- 30 crossbow/longbow variant models for dragonsteel
- Proper texture references matching actual PNG naming conventions
- 11 parrying dagger blocking models

### Quality of Life
- **Lang files**: English (en_us) and Spanish (es_mx) with all materials, weapons, and tooltips
- **Boomerang**: fully functional with models and recipes
- **Dragonbone bolts**: fire, ice, lightning variants
- **Witherbone handle & pole**: crafting components for all recipes

## Building

```bash
./gradlew build
```

The jar will be in `build/libs/`. Required libraries must be placed in `libs/` (see `build.gradle` for versions):

- `iceandfire-redux-2.2.8.jar`
- `llibrary-1.7.19.jar`
- `reachfix-1.1.3.jar`
- `jei-4.16.1.301.jar` (optional, compileOnly)
- `rlcombat-redux-2.2.4.jar` (optional, compileOnly)

## Credits

- Original SpartanFire by Kovak
- SpartanFire RLCraft fork by Fonnymunkey
- SpartanFire: Redux by tomassaganiaz
- Ice and Fire Redux by tomassaganiaz
- Spartan Weaponry by ObliviousSpartan
- Ice and Fire by Alexthe666
