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
