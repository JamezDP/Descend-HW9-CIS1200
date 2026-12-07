package org.cis1200.descend;

public enum Tile {
    FLOOR(true),
    WALL(false),
    STAIRS(true),
    SAVE(true);

    private final boolean walkable;

    Tile(boolean walkable) {
        this.walkable = walkable;
    }

    public boolean isWalkable() {
        return walkable;
    }
}
