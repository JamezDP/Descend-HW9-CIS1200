package org.cis1200.descend;

public class DescendModel {

    private Player square; // the Black Square, keyboard control

    private Tile[][] grid;
    private Player player;
    public static final int ROWS = 30;
    public static final int COLS = 40;
    public static final int TILE_SIZE = 20;


    public DescendModel() {
        square = new Player(COLS * TILE_SIZE, ROWS * TILE_SIZE, DescendCourt.PLAYER_COLOR);

        grid = new Tile[ROWS][COLS];

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (r == 0 || c == 0 || r == ROWS - 1 || c == COLS - 1) {
                    grid[r][c] = Tile.WALL;

                } else {
                    grid[r][c] = Tile.FLOOR;
                }
                if (r > 10 && r < 14 && c > 10 && c < 15) {
                    grid[r][c] = Tile.WALL;
                }
            }
        }
        grid[ROWS - 2][COLS - 2] = Tile.STAIRS;
        grid[1][COLS - 2] = Tile.SAVE;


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

    public Player getPlayer(){
        return square;
    }

    public void movePlayer(){
        square.move();
    }

}
