# ModUiFixes (NeoForge 26.1.2)

## Overview

Mod UI Fixes is a small client-side mod for NeoForge 26.1.2 modpacks. Several mods draw parts of their UI from fixed English text, so a resource pack cannot translate them. This mod patches those spots to read translation keys instead. It adds no blocks, items or recipes, and it does not need to be installed on the server.

A Korean translation is included. Languages without the keys keep the original English text.

## What gets translated

### Anima
* **Deity screens:** Pantheon, Journeys (shrine travel and worship), Deity Fabricator (god creation) and the Priest Rod with its power, curse and blessing abilities.
* **Deity messages:** shrine and offering setup, priesthood, god codes, and the Cosmic God fight announcements.
* **Souls:** soul bottling, Soul Focus hint, spell selection screen, spell books, and the astral projection / possession messages and HUD.
* **Items:** tooltips of the Priest Rod, crystal armor, projection item, Ring of Power and village detector.
* **Workshop:** golem cargo screen, machine soul filter screen.
* **JEI:** Soul Infusion, Soul Sources, Blow Molding, Golem Part Assembler, Soul Forge and Circuit Stamper categories.

### Nodeworks
* **Device screens:** Network Controller, Terminal, Inventory Terminal, Diagnostic, Instruction Set, Processing Set and Processing Handler screens, Crafting Core and Craft Requester.
* **Cards and hardware:** Storage, Transfer card settings; Breaker, Placer, User, Variable, Export/Import Chest, antenna and Storage Meter screens.
* **Shared widgets:** channel, face and redstone pickers, job status, color picker.
* **Items:** tooltips of cards, Link Crystal, Network Wrench, Portable Inventory Terminal and terminal blocks.
* **Scripting:** crafting and CPU error messages from Lua scripts, and Lua code errors in the guidebook.

### Architectural Building Wand
* **Screens:** build mode screen, radial menu, options, Architect Planner, Planner Totem, Arcane Totem and Arcane Infuser.
* **Messages:** build, erase and Planner mode messages, selection limits, material and wand errors.
* **Tooltips:** wand mana and Planner Totem.

### Neo Vitae
* **Blocks and items:** Dungeon Seal key and portal information, Ritual Designer messages.
* **JEI:** athanor bonus outputs and meteor ritual costs.
* **Guidebook recipe pages:** tier, EV, time, drain and catalyst labels.
* **Screens:** ritual ledger and sanguine crafter status text.

### Stellaris
* **Tablet:** planet information (gravity, oxygen and so on) and the wiki application.
* **Cinematics:** Heart of Luna and Star Crawler titles and skip hints.
* **Other:** pumpjack oil level.
* **Wiki pages:** the server sends them in English. A resource pack can replace any page per language (see below).

### Chisel
* **Builder's handbook:** guide titles and descriptions.

## Adding a language

Put a `<language>.json` file (for example `ja_jp.json`) in `assets/moduifixes/lang/`, either in a resource pack or in the mod itself. The easiest way is to copy `ko_kr.json` and change only the values.

* Keys are `moduifixes.text.<original English text>`. The key must match the original text exactly, including spaces, letter case and `§` color codes.
* `{}` in a key stands for a variable part. The translation refers to them as `{}` in order, or as `{0}`, `{1}` to reorder them.

Any key you leave out shows the original English text.

Stellaris wiki pages are replaced with Markdown files at `assets/<namespace>/wiki/<language>/<path>.md`.

## Compatibility

* Minecraft 26.1.2, NeoForge 26.1.2
* Client only
* Built against Anima 1.0.3, Nodeworks 0.11.3, Architectural Building Wand 1.3.2, Neo Vitae 1.1.60, Stellaris 2.0.11 and Chisel 26.1.2.22
* Every fix is optional. If a target mod is missing, or a new version no longer matches, that fix is skipped and the game loads normally.
* Messages that a dedicated server builds and sends to players stay in English.

## Building

Run `./gradlew build` (on Windows, `gradlew.bat build`) with JDK 25. The jar is written to `build/libs/moduifixes-<version>-neoforge-26.1.2.jar`.

## Updating for new mod versions

Run from the repository root with the pack's `mods` folder:

* `python -I tools/targets.py <mods>` regenerates the mixin target class list.
* `python -I tools/strings.py <mods> <out>` lists the English strings of those classes.
* Add translations to `src/main/resources/assets/moduifixes/lang/ko_kr.json`.

## License

Copyright (c) 2026 StrawberrySushi_

[LGPL-3.0-only](https://www.gnu.org/licenses/lgpl-3.0.html). You may include this mod in any modpack. If you distribute a modified version, you must publish its source under the same license.
