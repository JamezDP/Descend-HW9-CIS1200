package org.cis1200.descend;

public class DescendModel {

    private Tile[][] grid;
    private Player player;
    public static final int rows = 30;
    public static final int cols = 40;
    public static final int tileSize = 20;


    public DescendModel() {
        grid = new Tile[rows][cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (r == 0 || c == 0 || r == rows - 1 || c == cols -1){
                    grid[r][c] = Tile.WALL;

                }
                else {
                    grid[r][c] = Tile.FLOOR;
                }
                if (r>10&&r<14&&c>10&&c>15){
                    grid[r][c] = Tile.WALL;
                }
            }
        }
        grid[rows-2][cols-2]=Tile.STAIRS;
        grid[1][cols-2]=Tile.SAVE;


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

    public int getTileSize() {
        return tileSize;
    }

}
