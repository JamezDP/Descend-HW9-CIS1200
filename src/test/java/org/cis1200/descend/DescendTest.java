package org.cis1200.descend;

import org.cis1200.mushroom.Square;
import org.junit.jupiter.api.*;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

public class DescendTest {

    @Test
    public void WalkableInBounds() {
        Square square = new Square(200, 200, Color.white);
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

}
