# Create - IronMan

Minecraft 1.21.1 • NeoForge 21.1.235 • Java 21

An early-stage fan mod project focused on a modular Mark III Iron Man suit and engineering-inspired progression.

## Current prototype

- NeoForge mod entry point and item registration.
- Five crafting components: Arc Reactor, helmet frame, chest frame, arm frame, and one combined lower-body frame for legs and boots.
- Four wearable Mark III armor items: helmet, chestplate, leggings, and boots. Each armor piece has a stack limit of 1.
- Crafting frames stack to 64; the Arc Reactor is a single-item component.
- Three progression advancements: Heart of the Armor, First Steps, and Genius, Billionaire, Philanthropist.
- Arc Reactor stores energy per item using a persistent, synchronized data component (10,000 units maximum); new reactors start fully charged, and the charge is shown by a cyan item bar.
- Shaped crafting recipes for the components and wearable armor pieces.
- English and Russian item localization.
- Original 32×32 pixel-art item icons for the Arc Reactor, all four frame components, and all four wearable armor items. The Arc Reactor icon is a circular silver housing with a cyan-white core; armor icons use a brushed-silver/gunmetal palette.
- Editable Blockbench Mark III geometry blockout with 52 cubes per variant; cube faces are now defined so the models render in Blockbench, including a separate silver-default variant.

The wearable armor still uses vanilla iron armor material and vanilla armor rendering when equipped; the custom silver visuals currently apply to inventory item icons only. The Blockbench model remains an editable geometry source and is not yet connected to the in-game armor renderer. Custom UV-mapped armor-layer textures and renderer integration remain future work.

The current armor pieces are still prototype iron armor: they have vanilla iron armor stats and rendering. The Arc Reactor has a bounded energy data layer with energy intake and extraction methods. Create-powered compressor charging, suit pressure consumption, abilities, and the 3D Blockbench model are not connected to gameplay yet.

## Planned development

1. Connect the silver Mark III Blockbench geometry and custom armor-layer textures to in-game armor rendering.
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

Open `models/blockbench/mark3.bbmodel` or the silver-default variant `models/blockbench/mark3_silver.bbmodel` in Blockbench. Both are editable 52-cube geometry blockouts with six faces defined per cube. They are not finished textured game models; the silver/gunmetal/cyan finish still needs a UV-mapped texture atlas.

## Target environment

- Minecraft 1.21.1
- NeoForge 21.1.235
- Java 21
- Create and Create Aeronautics (planned integrations)

## License and trademarks

See the repository license before redistributing. Iron Man and related names/designs are the property of their respective rights holders. This is an unofficial fan project.
