package org.cis1200.descend;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class DescendTest {

    @Test
    public void walkableInBounds() {
        DescendModel model = new DescendModel();

        for (int r = 0; r < model.numRows(); r++) {
            for (int c = 0; c < model.numCols(); c++) {
                if (model.getTile(r, c) == Tile.FLOOR || model.getTile(r, c) == Tile.STAIRS) {
                    assertTrue(model.isWalkable(r, c));
                }
            }
        }

        assertFalse(model.isWalkable(0, 0));
        assertFalse(model.isWalkable(-1, -1));
        assertFalse(model.isWalkable(DescendModel.ROWS, DescendModel.COLS));

    }

    @Test
    public void sweeperBouncesOffWall() {
        DescendModel model = new DescendModel();
        model.addEnemy(new Sweeper(model.numRows(), model.numCols(), 0, 0, EnemyType.SWEEPER_SWIFT));


    }

    public void stairsAdvanceFloors() {
        DescendModel model = new DescendModel();

    }


}
