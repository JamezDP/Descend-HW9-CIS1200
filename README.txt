=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=
CIS 1200 Game Project README
PennKey: jdpotter
=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=

===================
=: Core Concepts :=
===================

- List the four core concepts, the features they implement, and why each feature
  is an appropriate use of the concept. Incorporate the feedback you got after
  submitting your proposal.

  1. 2D arrays: Tile[][] grid in DescendModel, controls the map.
  Rows and columns map to pixel coordinates. Used for collision (4-corner isTraversable),
  drawing, level building, and the save file's grid. It's appropriate because the
  dungeon is naturally a grid of cells.

  2. Inheritance/subtyping: abstract Enemy extends GameObj with an abstract update(model).
  Different enemies have different behavior: Zombie chases the player, while
  Sweeper patrols in a line and reverses at walls (using moveGameObj's return value).
  updateEnemies calls update on a List<Enemy> without knowing the type (dynamic dispatch).
  Stat-only variants live in the EnemyType enum, not subclasses, the subclasses differ in behavior.

  3. File I/O: stepping on a yellow SAVE tile (*) heals you and saves the floor, HP,
  position and grid to files/save.txt as text (format: 4 numbers, then 30 rows of tile
  characters). Load validates everything (truncated file, non-numbers, bad HP/floor, wrong
  row length, unknown tiles, position in a wall) and shows an error dialog without breaking
  the current game. No enemies are saved because save stations only appear on REST floors
  where there are no enemies.

  4. Collections: the enemies are stored in an ArrayList<Enemy>. Dead enemies are removed
  during iteration with Iterator.remove(), and getEnemies returns an unmodifiable view.
  getEnemiesInRange builds another list for the player to attack. This is appropriate because
  the game can add or remove enemies when they spawn or die, respectively.

===============================
=: File Structure Screenshot :=
===============================
- Include a screenshot of your project's file structure. This should include
  all of the files in your project, and the folders they are in. You can
  upload this screenshot in your homework submission to gradescope, named 
  "file_structure.png".

=========================
=: Your Implementation :=
=========================

- Provide an overview of each of the classes in your code, and what their
  function is in the overall game.

  RunDescend: window, buttons, instructions popup.
  DescendCourt: view/controller. Timer, keyboard input, drawing, status,
  opening the save file.
  DescendModel: all game logic and state (grid, player, enemies, floors,
  collision, saving/loading). No Swing, so it's testable.
  FloorGenerator: currently unused, placeholder for generating floor grids
  GameObj: provided base class (position, velocity, size).
  Player: HP, immunity frames, attack cooldown, healing.
  Enemy: abstract enemy with HP, attack, and abstract update().
  Zombie: chases the player.
  Sweeper: patrols in a line, reverses at walls.
  Enums: Tile, EnemyType, GameState, LevelType.

- Were there any significant stumbling blocks while you were implementing your
  game (related to your design, or otherwise)?
  Mixing up row/col and x/y caused out-of-bounds crashes. Stairs spawning
  under the player skipped every floor to an instant win. Removing enemies
  in a loop needed Iterator.remove(). Making a bad save file not break the
  game was difficult!

- Evaluate your design. Is there a good separation of functionality? How well is
  private state encapsulated? What would you refactor, if given the chance?

  Good Model/View/Controller separation: the model has no Swing, and enemies are polymorphic.
  State is private and the enemy list is returned unmodifiable.
  Refactor: shared HP code for Player and Enemy, static final constants in
  Player, pathfinding for zombies.
  Changes from my proposal: I cut items entirely for time, as well as the Archer and Thief enemies.
  I added the Sweeper enemy as a replacement.


========================
=: External Resources :=
========================

- Cite any external resources (images, tutorials, etc.) that you may have used 
  while implementing your game.

  I used The Mushroom of Doom starter code. I also used Google for helping me understand
  Swing concepts, syntax, and some debugging.