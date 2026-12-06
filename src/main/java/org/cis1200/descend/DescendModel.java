package org.cis1200.descend;

public class DescendModel {

    private Tile[][] grid;
    private Player player;

    public DescendModel() {
        grid = new Tile[0][0];
    }

    public Tile getTile(int row, int col) {
        Tile tile;
        try {
            tile = grid[row][col];
        } catch (ArrayIndexOutOfBoundsException e) {
            return null;
        }
        return tile;
    }

    public boolean isWalkable(int row, int col) {
        Tile tile = getTile(row, col);
        if (row < 0 || col < 0 || row > numRows() || col > numCols()) {
            return false;
        }
        return tile.isWalkable();
    }

    public int numRows() {
        return grid[0].length;
    }

    public int numCols() {
        return grid.length;
    }

}
