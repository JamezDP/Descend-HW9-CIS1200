package org.cis1200.descend;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Collections;

public class DescendModel {

    private Player square; // the Black Square, keyboard control
    private Tile[][] grid;
    private int currentFloor;
    private GameState gameState;
    private LevelType nextLevelType;

    public static final int ROWS = 30;
    public static final int COLS = 40;
    public static final int TILE_SIZE = 20;
    public static final int TOTAL_FLOORS = 5;

    private final Random rand = new Random();

    private List<Enemy> enemies = new ArrayList<>();

    private EnemyType[] zombies = {EnemyType.ZOMBIE_NORMAL, EnemyType.ZOMBIE_FAST, EnemyType.ZOMBIE_SLOW};


    public DescendModel() {
        square = new Player(COLS * TILE_SIZE, ROWS * TILE_SIZE);
        grid = new Tile[ROWS][COLS];

        currentFloor = -1;
        gameState = GameState.PLAYING;

        nextFloor();
    }

    public void nextFloor() {
        currentFloor++;
        enemies.clear();
        if (currentFloor > TOTAL_FLOORS) {
            gameState = GameState.WIN;
            return;
        }
        checkNextLevel(currentFloor);
        buildGrid();

    }

    public void checkNextLevel(int upcomingFloor) {
        if (upcomingFloor == 0) {
            nextLevelType = LevelType.START;
        } else if (upcomingFloor == 1) {
            nextLevelType = LevelType.FIGHT;
        } else if (upcomingFloor == 2) {
            nextLevelType = LevelType.REST;
        } else if (upcomingFloor == 3) {
            nextLevelType = LevelType.FIGHT;
        } else if (upcomingFloor == 4) {
            nextLevelType = LevelType.REST;
        } else if (upcomingFloor == 5) {
            nextLevelType = LevelType.FIGHT;
        }
    }

    public void baseGrid() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (r == 0 || c == 0 || r == ROWS - 1 || c == COLS - 1) {
                    grid[r][c] = Tile.WALL;

                } else {
                    grid[r][c] = Tile.FLOOR;
                }
            }
        }
    }

    public void buildGrid() {
        if (nextLevelType == LevelType.START) {
            baseGrid();
            for (int r = 0; r < ROWS; r++) {
                for (int c = 0; c < COLS; c++) {
                    if ((r > 18 || r < 12) || (c < 14 || c > 24)) {
                        grid[r][c] = Tile.WALL;
                    }
                }
            }
            grid[ROWS / 2][COLS / 2 + 3] = Tile.STAIRS;
        }
        if (nextLevelType == LevelType.FIGHT) {
            baseGrid();
            grid[ROWS - 3][COLS - 3] = Tile.STAIRS;
            for (int i = 1; i <= currentFloor; i++) {
                int row = rand.nextInt(ROWS - 2) + 1;
                int col = rand.nextInt(COLS - 2) + 1;

                while (!unobstructed(row, col)) {
                    row = rand.nextInt(ROWS - 2) + 1;
                    col = rand.nextInt(COLS - 2) + 1;
                }
                if (i < 3) {
                    enemies.add(
                            new Zombie(
                                    COLS * TILE_SIZE, ROWS * TILE_SIZE,
                                    col * TILE_SIZE, row * TILE_SIZE, EnemyType.ZOMBIE_NORMAL
                            )
                    );
                }
                else {
                    int zombieIndex = rand.nextInt(zombies.length);
                    enemies.add(
                            new Zombie(
                                    COLS * TILE_SIZE, ROWS * TILE_SIZE,
                                    col * TILE_SIZE, row * TILE_SIZE, zombies[zombieIndex]
                            )
                    );
                }

            }
        }
        if (nextLevelType == LevelType.REST) {
            baseGrid();
            grid[rand.nextInt(20) + 9][rand.nextInt(36) + 2] = Tile.STAIRS;
            grid[rand.nextInt(6) + 2][rand.nextInt(20) + 10] = Tile.SAVE;

        }
    }

    public boolean unobstructed(int row, int col) {
        int playerX = square.getPx() / TILE_SIZE;
        int playerY = square.getPy() / TILE_SIZE;
        int spawnX = col / TILE_SIZE;
        int spawnY = row / TILE_SIZE;
        if (Math.abs(playerX - spawnX) <= 5 && Math.abs(playerY - spawnY) <= 5) {
            return false;
        }

        for (int r = row - 1; r <= row + 1; r++) {
            for (int c = col - 1; c <= col + 1; c++) {
                boolean obstructed = (grid[r][c] == Tile.WALL ||
                        grid[r][c] == Tile.STAIRS || grid[r][c] == Tile.SAVE);
                if (obstructed) {
                    return false;
                }
            }
        }
        return true;
    }

    public Tile getTile(int row, int col) {
        return grid[row][col];
    }

    public boolean isWalkable(int row, int col) {
        Tile tile;
        if (row < 0 || col < 0 || row >= numRows() || col >= numCols()) {
            return false;
        }
        tile = getTile(row, col);
        return tile.isWalkable();
    }

    public int numRows() {
        return grid.length;
    }

    public int numCols() {
        return grid[0].length;
    }

    public Player getPlayer() {
        return square;
    }

    public List<Enemy> getEnemies() {
        return Collections.unmodifiableList(enemies);
    }

    public GameState getGameState() {
        return gameState;
    }

    public LevelType getNextLevelType() {
        return nextLevelType;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public boolean isTraversable(int x, int y, int width, int height) {
        int leftCol = x / TILE_SIZE;
        int rightCol = (x + width - 1) / TILE_SIZE;
        int topRow = y / TILE_SIZE;
        int bottomRow = (y + height - 1) / TILE_SIZE;
        boolean topLeft = isWalkable(topRow, leftCol);
        boolean topRight = isWalkable(topRow, rightCol);
        boolean bottomLeft = isWalkable(bottomRow, leftCol);
        boolean bottomRight = isWalkable(bottomRow, rightCol);
        return (topLeft && topRight && bottomLeft && bottomRight);
    }

    public void movePlayer() {
        moveGameObj(square);

        // check if the center of the player is on STAIRS
        int centerCol = (square.getPx() + square.getWidth() / 2) / TILE_SIZE;
        int centerRow = (square.getPy() + square.getHeight() / 2) / TILE_SIZE;
        if (grid[centerRow][centerCol] == Tile.STAIRS) {
            nextFloor();
        }

    }

    public boolean moveGameObj(GameObj gameObj) {
        // anticipate where the gameObj will move
        int nextX = gameObj.getPx() + gameObj.getVx();
        int nextY = gameObj.getPy() + gameObj.getVy();
        // check to see if x or y can legally move
        boolean checkX = isTraversable(
                nextX, gameObj.getPy(),
                gameObj.getWidth(), gameObj.getHeight()
        );
        if (checkX) {
            gameObj.setPx(nextX);
        }
        boolean checkY = isTraversable(
                gameObj.getPx(), nextY,
                gameObj.getWidth(), gameObj.getHeight()
        );
        if (checkY) {
            gameObj.setPy(nextY);
        }
        //returns boolean so Sweeper knows if it has to turn around when it hits a wall
        return (checkX && checkY);
    }

    public void updateEnemies() {
        Iterator<Enemy> iter = enemies.iterator();
        Enemy current;
        while (iter.hasNext()) {
            current = iter.next();
            current.update(this);
            if (square.intersects(current)) {
                square.takeDamage(current.getAttack());
            }
            if (current.isDead()) {
                iter.remove();
            }
        }

        square.updateHurtCooldown();
        square.updateAttackCooldown();
        if (square.isDead()) {
            gameState = GameState.LOSE;
        }
    }

    public List<Enemy> getEnemiesInRange(int px, int py, int radius) {
        List<Enemy> inRange = new ArrayList<>();
        for (Enemy e : enemies) {
            if (Math.abs(e.getPx() - px) < radius && Math.abs(e.getPy() - py) < radius) {
                inRange.add(e);
            }
        }
        return inRange;
    }

    public void playerAttack() {
        if (square.canAttack()) {
            square.setAttackCooldown();
            int attack = square.getAttack();

            List<Enemy> inRange = getEnemiesInRange(
                    square.getPx(),
                    square.getPy(), square.getAttackRadius()
            );

            for (Enemy e : inRange) {
                e.takeDamage(attack);
            }
        }
    }

}
