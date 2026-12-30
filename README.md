# Mod UI Fixes (NeoForge 26.1.2)

Client-side fixes for text that mods hardcode in English. The text is looked up as a lang key,
`moduifixes.text.<English>`, so it can be translated and overridden by a resource pack.
`{}` in a key stands for a variable part; the translation refers to them as `{}` in order, or `{0}`, `{1}`.

Covered mods: Anima, Nodeworks, Architectural Building Wand, Neo Vitae, Stellaris, Chisel (builder's handbook
titles and descriptions). Korean is included.

The Stellaris wiki pages come from the server in English. A resource pack can replace a page per language with
`assets/<namespace>/wiki/<language>/<path>.md`.
Every fix is optional: if a target mod is missing or has changed, that fix is skipped.

## Updating

Run from the repository root with the pack's `mods` folder:

- `python -I tools/targets.py <mods>` regenerates the mixin target class list.
- `python -I tools/strings.py <mods> <out>` lists the English strings of those classes.
- Add translations to `src/main/resources/assets/moduifixes/lang/ko_kr.json`.

## License

LGPL-3.0-only.
