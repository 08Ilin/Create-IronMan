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
- Detailed silver-default Mark III Blockbench source with 125 named cube elements, grouped body sections, dark articulated joints, cyan eyes, palm repulsors and a circular Arc Reactor.
- Editable Blockbench suit assembly/customization station with 44 elements: steel base, rear Create shaft coupler, rotary cradle, gantry, clamp arms and operator console.
- A placeable Suit Assembly Station kinetic block that accepts rotational power from Create through a shaft on its rear face.

The Blockbench Mark III model is an editable generic geometry source; it is not yet connected to the wearable armor renderer. The station's block model is available in-game and its kinetic block entity receives Create rotation, but the rotary cradle has no animated Flywheel visual or crafting/customization menu yet.

The wearable armor pieces remain prototype iron armor with vanilla stats and rendering. The station consumes 4 SU/RPM and requires the Create medium-speed threshold to be considered ready. Recipe-driven suit assembly, saved customization presets, per-part color controls and animated station visuals remain future development.

## Planned development

1. Connect the silver Mark III Blockbench geometry and custom armor-layer textures to in-game armor rendering.
2. Implement the Arc Reactor energy and suit module systems.
3. Add repulsors, flight controls, and helmet HUD.
4. Add station UI, assembly recipes, and animated rotary-platform visuals; then connect suit modules and customization presets.
5. Investigate and implement Create Aeronautics integration after confirming compatible versions and APIs.

Create 6.0.10 is now a required runtime dependency. Create Aeronautics remains a planned integration. The project does not copy code, assets, or progression from other mods.

## Build

Requirements:
- JDK 21 (64-bit)
- Gradle 9.2.1

From the repository root:

```bash
gradle --no-daemon clean build
```

The JAR is written to `build/libs/`. GitHub Actions runs the same build on pushes and pull requests to `main` and uploads the JAR as an artifact.

## Blockbench models

The detailed Mark III and assembly-station Blockbench projects are supplied in the `Create-IronMan-Blockbench-Models.zip` model bundle. Open `models/mark3_silver_detailed.bbmodel` and `models/suit_assembly_station.bbmodel` using **File → Open Model**. Both have embedded atlas textures and named Outliner groups. The separate `models/blockbench/mark3.bbmodel` and `mark3_silver.bbmodel` files are older starter blockouts and are preserved.

## Target environment

- Minecraft 1.21.1
- NeoForge 21.1.235
- Java 21
- Create and Create Aeronautics (planned integrations)

## License and trademarks

See the repository license before redistributing. Iron Man and related names/designs are the property of their respective rights holders. This is an unofficial fan project.
