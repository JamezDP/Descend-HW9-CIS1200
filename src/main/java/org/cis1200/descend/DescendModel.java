package org.cis1200.descend;

public class DescendModel {

    private Tile[][] floor;
    private Player player;

    public DescendModel(){

    }

    public Tile getTile(int row, int col){
        return floor[row][col];
    }

    public boolean isWalkable(int row, int col){
        Tile tile;
        try {
            tile = getTile(row, col);
        } catch (ArrayIndexOutOfBoundsException e){
            return false;
        }
        return tile.isWalkable();
    }

}
