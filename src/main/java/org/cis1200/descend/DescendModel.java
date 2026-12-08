package org.cis1200.descend;

import java.io.*;
import java.nio.Buffer;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Collections;

public class DescendModel {

    private Player player;
    private Tile[][] grid;
    private int currentFloor;
    private GameState gameState;
    private LevelType currentLevelType;
    private boolean saveAttempt = false;

    public static final int ROWS = 30;
    public static final int COLS = 40;
    public static final int TILE_SIZE = 20;
    public static final int TOTAL_FLOORS = 10;

    private final Random rand = new Random();

    private List<Enemy> enemies = new ArrayList<>();

    private static final EnemyType[] ZOMBIE_TYPES = {EnemyType.ZOMBIE_FAST,
            EnemyType.ZOMBIE_SLOW, EnemyType.ZOMBIE_NORMAL};
    private static final EnemyType[] SWEEPER_TYPES = {EnemyType.SWEEPER_STEADY,
            EnemyType.SWEEPER_SWIFT};

    public DescendModel() {
        player = new Player(COLS * TILE_SIZE, ROWS * TILE_SIZE);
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
        setLevelType(currentFloor);
        buildGrid();

    }

    public void setLevelType(int upcomingFloor) {
        if (upcomingFloor == 0) {
            currentLevelType = LevelType.START;
        } else if (upcomingFloor % 2 != 0 || upcomingFloor == 2
                || upcomingFloor == 6 || upcomingFloor == 10) {
            currentLevelType = LevelType.FIGHT;
        } else if (upcomingFloor % 2 == 0) {
            currentLevelType = LevelType.REST;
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
        if (currentLevelType == LevelType.START) {
            baseGrid();
            for (int r = 0; r < ROWS; r++) {
                for (int c = 0; c < COLS; c++) {
                    if ((r > 18 || r < 12) || (c < 14 || c > 24)) {
                        grid[r][c] = Tile.WALL;
                    }
                }
            }
            grid[ROWS / 2][COLS / 2 - 1] = Tile.SAVE;
            grid[ROWS / 2][COLS / 2 + 3] = Tile.STAIRS;
        }
        if (currentLevelType == LevelType.FIGHT) {
            baseGrid();
            int stairRow = rand.nextInt(ROWS - 2) + 1;
            int stairCol = rand.nextInt(COLS - 2) + 1;
            while (!unobstructed(stairRow, stairCol)) {
                stairRow = rand.nextInt(ROWS - 2) + 1;
                stairCol = rand.nextInt(COLS - 2) + 1;
            }
            grid[stairRow][stairCol] = Tile.STAIRS;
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
                } else {
                    int zombieIndex = rand.nextInt(ZOMBIE_TYPES.length);
                    enemies.add(
                            new Zombie(
                                    COLS * TILE_SIZE, ROWS * TILE_SIZE,
                                    col * TILE_SIZE, row * TILE_SIZE, ZOMBIE_TYPES[zombieIndex]
                            )
                    );
                }

            }
            for (int i = 1; i < currentFloor; i++) {
                int row = rand.nextInt(ROWS - 2) + 1;
                int col = rand.nextInt(COLS - 2) + 1;

                while (!unobstructed(row, col)) {
                    row = rand.nextInt(ROWS - 2) + 1;
                    col = rand.nextInt(COLS - 2) + 1;
                }
                int sweeperIndex = rand.nextInt(SWEEPER_TYPES.length);
                enemies.add(
                        new Sweeper(
                                COLS * TILE_SIZE, ROWS * TILE_SIZE,
                                col * TILE_SIZE, row * TILE_SIZE, SWEEPER_TYPES[sweeperIndex]
                        )
                );
            }

        }
        if (currentLevelType == LevelType.REST) {
            baseGrid();

            int row = rand.nextInt(20) + 9;
            int col = rand.nextInt(36) + 2;
            while (!unobstructed(row, col)) {
                row = rand.nextInt(20) + 9;
                col = rand.nextInt(36) + 2;
            }
            grid[row][col] = Tile.STAIRS;
            grid[3][20] = Tile.SAVE;

        }
    }

    public boolean unobstructed(int row, int col) {
        int playerCol = player.getPx() / TILE_SIZE;
        int playerRow = player.getPy() / TILE_SIZE;

        if (Math.abs(playerCol - col) <= 5 && Math.abs(playerRow - row) <= 5) {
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
        return player;
    }

    public List<Enemy> getEnemies() {
        return Collections.unmodifiableList(enemies);
    }

    public GameState getGameState() {
        return gameState;
    }

    public LevelType getCurrentLevelType() {
        return currentLevelType;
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
        moveGameObj(player);

        // check if the center of the player is on STAIRS
        int centerCol = (player.getPx() + player.getWidth() / 2) / TILE_SIZE;
        int centerRow = (player.getPy() + player.getHeight() / 2) / TILE_SIZE;
        if (grid[centerRow][centerCol] == Tile.STAIRS) {
            nextFloor();
        }
        if (grid[centerRow][centerCol] == Tile.SAVE) {
            player.heal();
            saveAttempt = true;
            grid[centerRow][centerCol] = Tile.FLOOR;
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
        // returns boolean so Sweeper knows if it has to turn around when it hits a wall
        return (checkX && checkY);
    }

    public void updateEnemies() {
        Iterator<Enemy> iter = enemies.iterator();
        Enemy current;
        while (iter.hasNext()) {
            current = iter.next();
            current.update(this);
            if (current.isDead()) {
                iter.remove();
            }
            if (player.intersects(current)) {
                player.takeDamage(current.getAttack());
            }
        }

        player.updateHurtCooldown();
        player.updateAttackCooldown();
        if (player.isDead()) {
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
        if (player.canAttack()) {
            player.setAttackCooldown();
            int attack = player.getAttack();

            List<Enemy> inRange = getEnemiesInRange(
                    player.getPx(),
                    player.getPy(), player.getAttackRadius()
            );

            for (Enemy e : inRange) {
                e.takeDamage(attack);
            }
        }
    }

    void addEnemy(Enemy e) {
        enemies.add(e);
    }

    public boolean getSaveAttempt() {
        return saveAttempt;
    }

    public void endSaveAttempt() {
        saveAttempt = false;
    }

    DescendModel(Reader r) throws IOException {
        player = new Player(COLS * TILE_SIZE, ROWS * TILE_SIZE);
        grid = new Tile[ROWS][COLS];
        gameState = GameState.PLAYING;

        BufferedReader bufferedReader = new BufferedReader(r);
        String line;
        int temp;

        line = readOneLine(bufferedReader);
        temp = Integer.parseInt(line);
        if (temp < 0 || temp > TOTAL_FLOORS) {
            throw new IllegalArgumentException("Floor out of bounds");
        }
        currentFloor = temp;
        setLevelType(currentFloor);

        line = readOneLine(bufferedReader);
        temp = Integer.parseInt(line);
        if (temp <= 0 || temp > player.getMaxHP()) {
            throw new IllegalArgumentException("HP out of bounds");
        }
        player.setHP(temp);

        line = readOneLine(bufferedReader);
        temp = Integer.parseInt(line);
        player.setPx(temp);

        line = readOneLine(bufferedReader);
        temp = Integer.parseInt(line);
        player.setPy(temp);

        for (int row = 0; row < ROWS; row++) {
            line = readOneLine(bufferedReader);
            if (line.length() != COLS) {
                throw new IllegalArgumentException("Illegal Grid");
            }
            for (int col = 0; col < COLS; col ++) {
                grid[row][col] = Tile.getTileFromChar(line.charAt(col));
            }

        }

        if (!isTraversable(player.getPx(), player.getPy(), player.getWidth(), player.getHeight())) {
            throw new IllegalArgumentException("Position out of bounds");
        }

    }

    private String readOneLine(BufferedReader bufferedReader) throws IOException {
        String line = bufferedReader.readLine();
        if (line == null) {
            throw new IllegalArgumentException("Save file ended early");
        }
        return line;
    }

    public void saveGame(Writer w) throws IOException {
        PrintWriter out = new PrintWriter(w);

        out.println(currentFloor);
        out.println(player.getHP());
        out.println(player.getPx());
        out.println(player.getPy());

        for (int r = 0; r < numRows(); r++) {
            StringBuilder line = new StringBuilder();
            for (int c = 0; c < numCols(); c++) {
                line.append(grid[r][c].getCharacter());
            }
            out.println(line.toString());
        }
        out.flush();
    }

}
