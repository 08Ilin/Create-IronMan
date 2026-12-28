# Implementation roadmap

This roadmap describes the original direction of Iron Man: Create Engineering. Create: Chromeware is only a high-level reference for the idea of configurable components; no code, assets, interface, names, or progression are being copied.

## 1. Project foundation — started

- NeoForge 1.21.1 and Java 21 Gradle setup.
- Mod entry point and item registry.
- First Arc Reactor and Mark III frame components.
- English and Russian localization.
- Basic placeholder icons and starter recipes.
- GitHub Actions build workflow.

## 2. Suit module architecture — in progress

The suit is divided into seven independent attachment slots:

| Slot | Intended responsibility |
|---|---|
| Helmet | Visor, HUD and sensor upgrades |
| Chest | Arc Reactor and energy routing |
| Left forearm | Left-side repulsor and utility modules |
| Right forearm | Right-side repulsor and utility modules |
| Back | Flight stabilizers and thrusters |
| Legs | Mobility and landing support |
| Boots | Directional thrust and landing control |

Each installed module should have its own identity, tier, energy draw, and compatibility rules. The left and right forearms are deliberately separate slots.

## 3. Create workshop — planned

A dedicated engineering station should guide the player through staged assembly: frame preparation, plate installation, wiring, reactor fitting, calibration, and final diagnostics. Create components should be used as meaningful production inputs rather than decorative dependencies.

## 4. Wearable suit and abilities — planned

- Render armor as a coherent 3D suit while preserving independently replaceable modules.
- Add Arc Reactor charge and suit energy consumption.
- Implement repulsor actions and controlled flight with server-side validation.
- Add a HUD for energy, module state, and warnings.

## 5. Compatibility and release — planned

- Pin exact compatible Create and Create Aeronautics versions for Minecraft 1.21.1.
- Add optional integration adapters only after verifying the target APIs.
- Run a clean Gradle build and a dedicated game launch test.
- Package a reproducible release artifact.

## Current limitations

The current registered frame items are crafting components, not wearable armor. The Blockbench file is a geometry blockout, not a completed textured game model. Create/Create Aeronautics integration, energy, flight, HUD, and the suit renderer are not implemented yet.
