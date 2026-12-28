# Customization design reference: modular cyberware

Reference project: [Create: Chromeware](https://www.curseforge.com/minecraft/mc-mods/cyberpunk2077-mod) by breenihilation.

This document records high-level design ideas for **Iron Man: Create Engineering**. It is an independent implementation plan; do not copy Chromeware's models, textures, code, names, or other assets.

## What makes the reference useful

The reference demonstrates several strong customization patterns:
- cyberware is divided into body locations and individual implant slots;
- installed parts can be customized individually rather than recolouring one monolithic model;
- colour customization supports per-part recolours and direct colour values;
- implants can receive augments/sidegrades that change their behaviour;
- saved build schematics can describe a complete loadout and drive an automated installation workflow;
- Create machinery is part of the fantasy and the installation process, not merely a recipe dependency.

Source feature notes are based on the project's CurseForge description and 1.5.0 update notes.

## Adaptation for Iron Man: Create Engineering

### 1. Modular suit slots

Keep the Mark III silhouette as the base suit, but expose upgrade points:

| Suit location | Example modules |
|---|---|
| Helmet | targeting optics, threat scanner, HUD processor |
| Chest | Arc Reactor core, capacitor bank, cooling assembly |
| Left forearm | repulsor emitter, shield projector |
| Right forearm | repulsor emitter, micro-missile pod |
| Back | flight stabilizers, auxiliary thrusters |
| Legs / boots | landing dampers, jump actuators, flight nozzles |

Left and right arm modules should be independently configurable.

### 2. Visual customization

Each visual part should have its own model group and material/texture region:
- primary armour enamel;
- secondary trim (gold by default);
- dark mechanical joints;
- emissive energy conduits and Arc Reactor;
- optional decals and wear.

Provide per-part colour controls (including hex/RGB input) and toggles to hide optional cosmetic modules. Keep gameplay-critical geometry separate from cosmetic overlays.

### 3. Upgrade tiers and augments

Use Create material progression as a design direction, not a direct copy:
- Prototype: andesite / basic mechanical components;
- Refined: copper and precision components;
- Advanced: brass, electron tubes, and more demanding Create machinery;
- Stark-grade: rare alloys and late-game power components.

An augment should modify one module's behaviour (for example, repulsor charge, flight efficiency, or cooling), not simply add an unrelated flat bonus.

### 4. Installation and loadout workflow

Long-term target:
1. craft or salvage a module;
2. place it in an engineering workstation or suit assembly station;
3. select the suit slot and install it;
4. configure colours and optional cosmetic parts in a separate customization screen;
5. save and load complete suit configurations as blueprints/schematics.

Create Mechanical Arms, Depots, Funnels, and sequenced assembly can make the installation station feel integrated with Create. This is a design target, not an implemented feature.

## Implementation order

1. Finish the base Mark III model silhouette and UV/material separation.
2. Split the model into independently hideable/renderable groups by suit slot.
3. Implement data-driven module definitions and slot compatibility.
4. Add a customization screen for installed modules and per-part colours.
5. Add module augments and saved loadouts.
6. Build the Create-powered installation station and its Ponder tutorial.

## Scope and compatibility

The current Blockbench file is still a geometry blockout. None of the modular equipment, customization UI, installation station, augments, or schematic features described here are implemented yet. The target remains Minecraft 1.21.1 with NeoForge and Create; compatibility with Create Aeronautics will be evaluated separately for flight/physics features.
