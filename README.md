# Iron Man: Create Engineering

Minecraft 1.21.1 • NeoForge • Create / Create Aeronautics

An early-stage fan mod project focused on a mechanical Mark III Iron Man suit.

## Project status

The repository now contains a NeoForge 1.21.1 / Java 21 Gradle project foundation, a main mod entry point, six registered Mark III crafting components, English and Russian item names, placeholder vanilla item icons, and starter crafting recipes.

The Blockbench Mark III model contains 52 editable cube elements. It is still a geometry blockout: UVs, final materials/textures, and the in-game armor renderer are not complete.

**Build status:** GitHub Actions build workflow has been added, but no successful workflow run has been observed yet. Do not treat this prototype as a verified release JAR.

## Current prototype content

- Arc Reactor component
- Mark III helmet, chest, arm, leg, and boot frames
- Basic crafting recipes using vanilla materials
- English and Russian localization
- NeoForge Gradle build configuration targeting Java 21

The registered frames are currently crafting components, not wearable armor. Create and Create Aeronautics are target integrations and are not yet declared as runtime dependencies; their exact compatible artifact versions still need to be pinned and tested.

## Build locally

Requirements:
- JDK 21 (64-bit)
- Gradle 8.12

From the repository root:

```bash
gradle --no-daemon clean build
```

The mod JAR, if the build succeeds, will be written to `build/libs/`.

GitHub Actions is configured to run the same build on pushes and pull requests to `main`, and to upload the JAR as a workflow artifact.

## Blockbench model

Open `models/blockbench/mark3.bbmodel` in Blockbench. The model uses separate outliner groups for major armor sections so they can be edited independently.

## Planned features

- Wearable Mark III armor with custom renderer and animated parts
- Modular suit slots and per-part appearance customization
- Arc Reactor energy system
- Repulsors and flight
- HUD and suit diagnostics
- Create engineering workstation and Create Aeronautics integration

## Target environment

- Minecraft 1.21.1
- NeoForge
- Create
- Create Aeronautics

## License

See repository license before redistributing. Iron Man and related names/designs are the property of their respective rights holders. This is an unofficial fan project.
