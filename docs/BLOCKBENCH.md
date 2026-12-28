# Blockbench workflow

1. Install Blockbench from https://www.blockbench.net/.
2. Choose **File → Open Model** and select `models/blockbench/mark3.bbmodel`.
3. Expand the outliner groups to edit the helmet, torso, arms, legs, and joints independently.
4. Refine the blockout into detailed segmented armor. Keep articulation gaps around shoulders, elbows, hips, knees, and ankles.
5. Create a 128×128 or larger texture atlas, assign UVs, and export according to the target Minecraft model pipeline.

## Model notes

- Coordinate space is a simple humanoid starter layout.
- Armor and joints are separated into named groups.
- The arc reactor is represented by a placeholder housing; add emissive/glowing materials in the game implementation.
- This is editable starter geometry, not a finished animated or textured model.


## Geometry update — Mark III blockout v0.2

The current editable source contains 52 cube elements (23 added armor details over the initial 29-element blockout). Added parts include:
- split clavicle and sternum armor, chest trim, and a two-layer Arc Reactor bezel/lens;
- separate left/right shoulder shells, bicep plates, forearm dorsal plates, and wrist cuffs;
- front thigh plates, knee caps, shin armor, and boot toe shells.

The new parts are grouped under the existing torso, left/right arm, and leg hierarchy. Names are descriptive so they can be selected and refined independently in the Outliner.

### Current limitations

This remains a **geometry blockout**, not a finished Mark III asset. All 52 cubes now have six face definitions and non-degenerate dimensions so the geometry can render in Blockbench. Faces currently use placeholder UV rectangles and have no assigned texture; create a UV atlas and assign it before export. The model has not been exported to a Minecraft runtime format. The project currently uses Blockbench's generic `free` model format as an editable source. Before in-game use, the geometry must be adapted to the chosen renderer/model pipeline and connected to armor item rendering.

Recommended next modeling pass:
1. refine silhouette and proportions, especially helmet faceplate and shoulder-to-torso transitions;
2. create UV mapping and a 128×128 or 256×256 atlas;
3. paint red enamel, gold alloy, dark mechanical joints, and emissive reactor/glow layers as separate material regions;
4. export and test the armor parts in the NeoForge 1.21.1 rendering pipeline.


## Silver default finish — Mark III variant

An additional editable variant is available at `models/blockbench/mark3_silver.bbmodel`. It preserves the 52-part Mark III geometry and names the intended default finish: brushed silver armor plates, dark gunmetal joints, and cyan Arc Reactor/eye details. The original `mark3.bbmodel` remains unchanged.

**Important:** both files are still geometry blockouts. The silver finish is the design target, not yet a baked texture or in-game material. A silver/gunmetal/cyan texture atlas, UV painting, and Minecraft armor rendering still need to be implemented.
