package test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import model.entities.Position;
import model.entities.Stuntman;
import utils.Pair;

/**
 * Test the Stuntman.
 */
public class StuntmanTest {

    private static final double X_POS = 1305;
    private static final double Y_POS = 100;
    private static final double SHIFT = 10;

    private final Stuntman stuntman = new Stuntman(new Position(X_POS, Y_POS), new Pair<>(SHIFT, SHIFT));

    /**
     * Test move stuntman.
     */
    @org.junit.Test
    public void testMove() {
        this.stuntman.moveUp();
        assertEquals(this.stuntman.getPosition(), new Position(X_POS, Y_POS + SHIFT));
        this.stuntman.moveLeft();
        assertEquals(this.stuntman.getPosition(), new Position(X_POS - SHIFT, Y_POS + SHIFT));
    }

    /**
     * Test move down stuntman.
     */
    @org.junit.Test(expected = UnsupportedOperationException.class)
    public void testMoveDown() {
        this.stuntman.moveDown();
    }

}
