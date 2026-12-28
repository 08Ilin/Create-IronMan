# Create - IronMan

Minecraft 1.21.1 • NeoForge 21.1.235 • Java 21

An early-stage fan mod project focused on a modular Mark III Iron Man suit and engineering-inspired progression.

## Current prototype

- NeoForge mod entry point and item registration.
- Six crafting components: Arc Reactor, helmet frame, chest frame, arm frame, leg frame, and boot frame.
- Four wearable Mark III armor items: helmet, chestplate, leggings, and boots. Each armor piece has a stack limit of 1.
- Crafting frames stack to 64; the Arc Reactor is a single-item component.
- Three progression advancements: Heart of the Armor, First Steps, and Genius, Billionaire, Philanthropist.
- Arc Reactor stores pressure per item using a persistent, synchronized data component. Its vessel capacity is 1,000 kPa (10 bar); new reactors start pressurized, and the item tooltip displays kPa and bar.
- Shaped crafting recipes for the components and wearable armor pieces.
- English and Russian item localization.
- Placeholder item icons currently reuse vanilla Minecraft item textures.
- Editable Blockbench Mark III geometry blockout with 52 cube elements, including a separate silver-default variant.

The wearable armor currently uses vanilla iron armor material and vanilla armor rendering. Custom red-and-gold item textures, the in-game 3D suit model, animated parts, and custom armor rendering are not implemented yet.

The current armor pieces are still prototype iron armor: they have vanilla iron armor stats and rendering. The Arc Reactor now has a pressure-vessel data layer with bounded pressure intake and release methods. Create-powered compressor charging, suit pressure consumption, abilities, and the 3D Blockbench model are not connected to gameplay yet.

## Planned development

1. Replace placeholder icons and armor rendering with original Mark III visuals.
2. Implement the Arc Reactor energy and suit module systems.
3. Add repulsors, flight controls, and helmet HUD.
4. Build an engineering workstation and integrate Create.
5. Investigate and implement Create Aeronautics integration after confirming compatible versions and APIs.

Create and Create Aeronautics are not runtime dependencies yet. The project does not copy code, assets, or progression from other mods.

## Build

Requirements:
- JDK 21 (64-bit)
- Gradle 9.2.1

From the repository root:

```bash
gradle --no-daemon clean build
```

The JAR is written to `build/libs/`. GitHub Actions runs the same build on pushes and pull requests to `main` and uploads the JAR as an artifact.

## Blockbench model

Open `models/blockbench/mark3.bbmodel` or the silver-default variant `models/blockbench/mark3_silver.bbmodel` in Blockbench. Both are editable 52-cube geometry blockouts, not finished textured game models; the silver/gunmetal/cyan finish still needs a UV-mapped texture atlas.

## Target environment

- Minecraft 1.21.1
- NeoForge 21.1.235
- Java 21
- Create and Create Aeronautics (planned integrations)

## License and trademarks

See the repository license before redistributing. Iron Man and related names/designs are the property of their respective rights holders. This is an unofficial fan project.
