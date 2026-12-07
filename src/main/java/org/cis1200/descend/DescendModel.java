package org.cis1200.descend;

public class DescendModel {

    private Player square; // the Black Square, keyboard control
    private Tile[][] grid;
    private int currentFloor;
    private GameState gameState;
    private LevelType nextLevel;

    public static final int ROWS = 30;
    public static final int COLS = 40;
    public static final int TILE_SIZE = 20;
    public static final int TOTAL_FLOORS = 5;


    public DescendModel() {
        square = new Player(COLS * TILE_SIZE, ROWS * TILE_SIZE);
        grid = new Tile[ROWS][COLS];

        currentFloor = -1;
        gameState = GameState.PLAYING;

        nextFloor();
    }

    public void nextFloor() {
        currentFloor++;
        if (currentFloor > TOTAL_FLOORS) {
            gameState = GameState.WIN;
        }
        getNextLevel(currentFloor);
        buildGrid();

    }

    public LevelType getNextLevel(int upcomingFloor) {
        if (upcomingFloor == 0) {
            nextLevel = LevelType.START;
        } else if (upcomingFloor == 1) {
            nextLevel = LevelType.FIGHT;
        } else if (upcomingFloor == 2) {
            nextLevel = LevelType.REST;
        } else if (upcomingFloor == 3) {
            nextLevel = LevelType.FIGHT;
        } else if (upcomingFloor == 4) {
            nextLevel = LevelType.REST;
        } else if (upcomingFloor == 5) {
            nextLevel = LevelType.FIGHT;
        }
        return nextLevel;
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
        boolean hasStairs = false;
        if (nextLevel == LevelType.START) {
            baseGrid();
            for (int r = 0; r < ROWS; r++) {
                for (int c = 0; c < COLS; c++) {
                    if ((r > 18 || r < 12) || (c < 14 || c > 24)) {
                        grid[r][c] = Tile.WALL;
                    }
                }
            }
            grid[ROWS / 2][COLS / 2 + 3] = Tile.STAIRS;
            hasStairs = true;
        }
        if (nextLevel == LevelType.FIGHT) {
            baseGrid();
            grid[ROWS - 3][COLS - 3] = Tile.STAIRS;
            hasStairs = true;
        }
        if (nextLevel == LevelType.REST) {
            baseGrid();
            for (int r = 0; r < ROWS; r++) {
                for (int c = 0; c < COLS; c++) {
                    if (!hasStairs && grid[r][c] != Tile.WALL && grid[r][c] != Tile.STAIRS && Math.random() > 0.95) {
                        grid[r][c] = Tile.STAIRS;
                        hasStairs = true;
                    }
                }
            }

        }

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

    public GameState getGameState() {
        return gameState;
    }

    public LevelType getNextLevel() {
        return nextLevel;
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
        //anticipate where player will move
        int nextX = square.getPx() + square.getVx();
        int nextY = square.getPy() + square.getVy();
        //check to see if x or y can legally move
        boolean checkX = isTraversable(nextX, square.getPy(), square.getWidth(), square.getHeight());
        if (checkX) {
            square.setPx(nextX);
        }
        boolean checkY = isTraversable(square.getPx(), nextY, square.getWidth(), square.getHeight());
        if (checkY) {
            square.setPy(nextY);
        }

        //check if the center of the player is on STAIRS
        int centerCol = (square.getPx() + square.getWidth() / 2) / TILE_SIZE;
        int centerRow = (square.getPy() + square.getHeight() / 2) / TILE_SIZE;
        if (grid[centerRow][centerCol] == Tile.STAIRS) {
            nextFloor();
        }

    }

}
