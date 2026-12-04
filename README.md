# Greenite (Fabric mod for Minecraft 1.21.1)

| Thing | Id | What it does |
|---|---|---|
| Greenite Sword | `greenite:greenite_sword` | Diamond-sword stats (7 damage, 1561 durability, same speed/enchantability), green texture. Every hit that damages a mob or player applies **Poison II for 3 seconds**. Repairable with greenite. |
| Greenite Ore | `greenite:greenite_ore` | Coal-ore style texture in shades of green. Generates underground in every Overworld biome between **y = -63 and y = 20**, including on cave walls. Only drops anything when mined with a **diamond-tier or better pickaxe**; drops 1 greenite. |
| Greenite | `greenite:greenite` | Diamond-shaped, green. Craft the sword with 2 greenite stacked above 1 stick. |
| Blueper | `greenite:blueper` | A creeper (same AI, health, fuse, explosion) with a blue skin. Spawns like creepers do and drops 1-3 copper ingots. |

All four are also in a "Greenite" creative tab.

## Build the .jar

Requires JDK 21 and an internet connection (Gradle downloads Minecraft, Fabric and the mappings the first time).

    ./gradlew build          (Windows: gradlew.bat build)

The mod is `build/libs/greenite-1.0.0.jar` (ignore the `-sources` jar).

### No JDK? Let GitHub build it for you (free)

1. Create a new repository on github.com and upload everything in this folder (including the hidden `.github` folder).
2. Open the repository's **Actions** tab, pick the **build** workflow and run it (it also runs automatically on every upload).
3. When it finishes, open the run and download the **greenite-mod** artifact. Unzip it and use `greenite-1.0.0.jar` (ignore the `-sources` jar).

## Install

Minecraft **1.21.1** + Fabric Loader (0.15.11 or newer) + Fabric API for 1.21.1. Put `greenite-1.0.0.jar` and the Fabric API jar into your `mods` folder.

## Try it in game

    /give @s greenite:greenite_sword
    /give @s greenite:greenite_ore
    /summon greenite:blueper

Notes: undead mobs (zombies, skeletons, ...) are immune to poison in vanilla, so test the sword on a pig, spider or another player. Poison never kills by itself in vanilla; it stops at half a heart.

## Tweaking

* Ore rarity / vein size: `src/main/resources/data/greenite/worldgen/placed_feature/greenite_ore.json` (`count` = veins per chunk) and `.../configured_feature/greenite_ore.json` (`size`).
* Poison strength/duration: constants at the top of `GreeniteSwordItem.java`.
* Blueper spawn weight / group size: `ModWorldGen.java`. Drops: `data/greenite/loot_table/entities/blueper.json`.
* Textures: `src/main/resources/assets/greenite/textures/`.
