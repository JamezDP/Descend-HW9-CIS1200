package org.cis1200.descend;

public enum Tile {
    FLOOR(true, '_'),
    WALL(false, '|'),
    STAIRS(true, '/'),
    SAVE(true, '*');

    private final boolean walkable;
    private final char character;

    Tile(boolean walkable, char character) {
        this.walkable = walkable;
        this.character = character;
    }

    public boolean isWalkable() {
        return walkable;
    }

    public char getCharacter() {
        return character;
    }

    public static Tile getTileFromChar(char find) {
        for (Tile t : Tile.values()) {
            if (find == t.getCharacter()) {
                return t;
            }
        }
        throw new IllegalArgumentException("Unknown character");
    }
}
