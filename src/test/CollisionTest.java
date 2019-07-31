package test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.dyn4j.collision.Collidable;
import org.dyn4j.collision.broadphase.BroadphaseDetector;
import org.dyn4j.collision.broadphase.Sap;
import org.dyn4j.dynamics.Body;
import org.dyn4j.dynamics.BodyFixture;

import model.enemy.Enemy;
import model.enemy.Hawk;
import model.enemy.Vase;
import model.entities.Position;
import model.entities.Stuntman;
import utils.Pair;

/**
 * Test the collision between the stuntman and the other entities.
 */
public class CollisionTest {

    private static final double X_POS = 1305;
    private static final double Y_POS = 100;
    private static final double SHIFT = 10;
    private static final double DIM = 10;

    private final Stuntman stuntman = new Stuntman(new Position(X_POS, Y_POS), new Pair<>(SHIFT, SHIFT));
    private final Enemy vase = new Vase(new Pair<>(DIM, DIM));
    private final Enemy hawk = new Hawk(new Pair<>(DIM, DIM));
    private final Collidable<BodyFixture> stunt = new Body();
    private final Collidable<BodyFixture> env = new Body();
    private final BroadphaseDetector<Collidable<BodyFixture>, BodyFixture> bp = new Sap<>();

    /**
     * Test collision between stuntman and vase.
     */
    @org.junit.Test
    public void testWithVase() {
        this.vase.setPosition(
                new Position(this.stuntman.getPosition().getX(), this.stuntman.getPosition().getY() + SHIFT * 3));
        stunt.addFixture(this.stuntman.getEnvironment().getShape());
        env.addFixture(this.vase.getEnvironment().getShape());
        assertFalse(bp.detect(stunt, env));
        this.vase.move();
        this.vase.move();
        this.vase.move();
        assertTrue(bp.detect(stunt, env));
        assertEquals(this.stuntman.getEnvironment().getShape().getVertices()[3].y,
                this.vase.getEnvironment().getShape().getVertices()[0].y);
    }

    /**
     * Test collision with hawk.
     */
    @org.junit.Test
    public void testWithHawk() {
        this.hawk.setPosition(
                new Position(this.stuntman.getPosition().getX() - SHIFT, this.stuntman.getPosition().getY()));
        stunt.addFixture(this.stuntman.getEnvironment().getShape());
        env.addFixture(this.hawk.getEnvironment().getShape());
        assertFalse(bp.detect(stunt, env));
        this.hawk.move();
        this.hawk.move();
        this.hawk.move();
        assertTrue(bp.detect(stunt, env));
    }
}
