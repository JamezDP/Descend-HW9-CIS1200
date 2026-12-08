package org.cis1200.descend;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class DescendTest {

    @Test
    public void walkableInBounds() {
        DescendModel model = new DescendModel();

        // assert that floor and stair tiles are walkable
        for (int r = 0; r < model.numRows(); r++) {
            for (int c = 0; c < model.numCols(); c++) {
                if (model.getTile(r, c) == Tile.FLOOR || model.getTile(r, c) == Tile.STAIRS) {
                    assertTrue(model.isWalkable(r, c));
                }
            }
        }

        // check walls at boundaries and check out of bounds to make sure they're NOT
        // walkable
        assertFalse(model.isWalkable(0, 0));
        assertFalse(model.isWalkable(-1, -1));
        assertFalse(model.isWalkable(DescendModel.ROWS, DescendModel.COLS));

    }

    @Test
    public void sweeperBouncesOffWall() {
        DescendModel model = new DescendModel();
        // make sweepy :D
        Sweeper sweepy = (new Sweeper(
                model.numCols() * DescendModel.TILE_SIZE,
                model.numRows() * DescendModel.TILE_SIZE, 14 * DescendModel.TILE_SIZE,
                15 * DescendModel.TILE_SIZE, EnemyType.SWEEPER_SWIFT
        ));

        // make sweepy run towards the left wall
        sweepy.setVx(-4);
        sweepy.setVy(0);
        assertTrue(sweepy.getVx() < 0);
        int posBefore = sweepy.getPx();

        // update sweepy (go sweepy go)
        sweepy.update(model);

        // make sure sweepy turned around but didn't move positions
        int posAfter = sweepy.getPx();
        assertTrue(sweepy.getVx() > 0);
        assertEquals(posAfter, posBefore);
    }

    @Test
    public void stairsAdvanceFloors() {
        DescendModel model = new DescendModel();
        Player player = model.getPlayer();

        assertEquals(0, model.getCurrentFloor());
        assertEquals(LevelType.START, model.getCurrentLevelType());
        assertEquals(GameState.PLAYING, model.getGameState());

        // place the player on the staircase
        player.setPx(23 * DescendModel.TILE_SIZE);
        player.setPy(15 * DescendModel.TILE_SIZE);
        model.movePlayer();

        assertEquals(1, model.getCurrentFloor());
        assertEquals(LevelType.FIGHT, model.getCurrentLevelType());
        assertEquals(GameState.PLAYING, model.getGameState());
    }

    @Test
    public void enemyListUpdates() {
        DescendModel model = new DescendModel();

        // make zomb :D
        Zombie zomb = (new Zombie(
                model.numCols() * DescendModel.TILE_SIZE,
                model.numRows() * DescendModel.TILE_SIZE, 14 * DescendModel.TILE_SIZE,
                15 * DescendModel.TILE_SIZE, EnemyType.ZOMBIE_NORMAL
        ));

        // add zomb to enemy list
        model.addEnemy(zomb);
        assertEquals(1, model.getEnemies().size());

        // kill zomb :(
        zomb.takeDamage(1000);
        model.updateEnemies();

        assertTrue(zomb.isDead());
        assertEquals(0, model.getEnemies().size());
    }

}
