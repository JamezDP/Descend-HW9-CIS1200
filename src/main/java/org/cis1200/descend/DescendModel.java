package org.cis1200.descend;

public class DescendModel {

    private Tile[][] grid;
    private Player player;

    public DescendModel() {
        grid = new Tile[0][0];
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

}
