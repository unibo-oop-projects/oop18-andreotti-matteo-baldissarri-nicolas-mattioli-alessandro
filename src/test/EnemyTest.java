package test;

import static org.junit.Assert.assertNotEquals;

import model.enemy.Enemy;
import model.enemy.Vase;
import model.entities.Position;
import utils.Pair;

/**
 * Test the enemies.
 */
public class EnemyTest {

    private static final double DIM = 10;
    private final Enemy vase = new Vase(new Pair<>(DIM, DIM));

    /**
     * Test move vase.
     */
    @org.junit.Test
    public void testMoveVase() {
        final Position pos = vase.getPosition();
        this.vase.move();
        this.vase.move();
        this.vase.move();
        assertNotEquals(this.vase.getPosition(), pos);
    }

    /**
     * Move vase in other directions.
     */
    @org.junit.Test(expected = UnsupportedOperationException.class)
    public void testNotMoveVase() {
        this.vase.moveRight();
        this.vase.moveLeft();
    }

}
