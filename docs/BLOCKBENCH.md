# Blockbench models — Mark III and assembly station

The detailed editable projects are supplied together in the Create-IronMan Blockbench model bundle.

## Mark III armor

Open `models/mark3_silver_detailed.bbmodel` with **File → Open Model**. The source has 125 named cube elements grouped into helmet, torso/Arc Reactor, back pack, left and right arms, and left and right legs. The included atlas uses brushed silver panels, gunmetal joints, and cyan emitters.

## Suit assembly and customization station

Open `models/suit_assembly_station.bbmodel`. The 44-cube source is split into four Outliner groups: heavy steel base and Create input, rotary armor cradle, gantry and clamp arms, and operator console. Its rear coupler is the intended kinetic input.

## In-game station

A Create shaft connects to the rear face, opposite the console/front. The block entity is a Create kinetic consumer, requires the configured medium-speed threshold, and applies 4 SU/RPM stress impact.

The model currently renders statically. The block entity receives RPM, but a Flywheel animation for the turntable, a crafting/customization menu, recipes, and per-part colour controls have not yet been implemented.

The original starter models `mark3.bbmodel` and `mark3_silver.bbmodel` remain unchanged.
