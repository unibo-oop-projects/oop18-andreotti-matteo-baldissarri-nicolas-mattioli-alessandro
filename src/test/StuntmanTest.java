package test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import model.entities.Character;
import model.entities.CharacterEnvironment;
import model.entities.Position;
import model.entities.Stuntman;
import utils.Pair;

/**
 * Test the Stuntman.
 */
public class StuntmanTest {

    private static final double STUNTMAN_SIZE_RATIO = 0.63;
    private static final double X_POS = 1305;
    private static final double Y_POS = 100;
    private static final double SHIFT = 10;

    private final Character stuntman = new Stuntman(new Position(X_POS, Y_POS), new Pair<>(SHIFT, SHIFT),
            new CharacterEnvironment(new Position(X_POS, Y_POS), SHIFT * 2, SHIFT * STUNTMAN_SIZE_RATIO,
                    new Pair<>(SHIFT, SHIFT)));

    /**
     * Test move stuntman.
     */
    @org.junit.Test
    public void testMove() {
        this.stuntman.moveUp();
        assertEquals(this.stuntman.getPosition(), new Position(X_POS, Y_POS));
        this.stuntman.moveLeft();
        assertEquals(this.stuntman.getPosition(), new Position(X_POS - SHIFT, Y_POS));
    }

    /**
     * Test move down stuntman.
     */
    @org.junit.Test(expected = UnsupportedOperationException.class)
    public void testMoveDown() {
        this.stuntman.moveDown();
    }

    /**
     * Test stuntman life.
     */
    @org.junit.Test
    public void testStuntmanLife() {
        assertEquals(this.stuntman.getLife().getValue(), 3);
        assertTrue(this.stuntman.getLife().isMaximum());
        assertFalse(this.stuntman.getLife().isConsummate());
        this.stuntman.getLife().decrement();
        this.stuntman.getLife().decrement();
        this.stuntman.getLife().decrement();
        assertEquals(this.stuntman.getLife().getValue(), 0);
        assertTrue(this.stuntman.getLife().isConsummate());
        for (int i = 0; i < 10; i++) {
            this.stuntman.getLife().increment();
        }
        assertTrue(this.stuntman.getLife().isMaximum());
        assertEquals(this.stuntman.getLife().getValue(), 3);
    }

    /**
     * Test the stuntman's borders.
     */
    @org.junit.Test
    public void testBorder() {
        this.stuntman.moveUp();
        this.stuntman.moveUp();
        for (int i = 0; i < 100; i++) {
            this.stuntman.moveLeft();
        }
        final Position pos = new Position(this.stuntman.getPosition().getX(), this.stuntman.getPosition().getY());
        this.stuntman.moveLeft();
        assertEquals(pos, this.stuntman.getPosition());
    }
}
