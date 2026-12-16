# Border Presets

A small NeoForge mod for Minecraft 1.21.1 that adds world-border size presets to the Create World screen.

## Presets

| Preset | Description |
|---|---|
| Small (10%) | 10% of the default world border |
| Medium (30%) | 30% of the default world border |
| Large (default) | Vanilla/default world border size |

## Why

Built for modpacks where world size is part of the intended progression/challenge, so players can pick a border size at world creation without manual setup.

## How it works

- Adds a border preset button and modal to the Create World screen.
- Stores the selected preset for the new world.
- Applies the preset to the Overworld border on server start (and also adjusts Nether/End borders accordingly).

## Mod Info

- **Mod ID:** `border_presets`
- **Version:** `1.0.0`
- **Minecraft:** `1.21.1`
- **Loader:** NeoForge `21.1+`
- **License:** MIT

## Building

This project was reconstructed as a clean NeoForge 1.21.1 mod source project.

```bash
./gradlew build
```

The built jar will be in `build/libs/`.
