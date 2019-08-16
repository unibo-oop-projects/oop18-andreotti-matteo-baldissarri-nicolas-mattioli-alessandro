package test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.dyn4j.collision.Collidable;
import org.dyn4j.collision.broadphase.BroadphaseDetector;
import org.dyn4j.collision.broadphase.Sap;
import org.dyn4j.dynamics.Body;
import org.dyn4j.dynamics.BodyFixture;

import model.bonus.Bonus;
import model.bonus.LifeBonus;
import model.enemy.Enemy;
import model.enemy.Hawk;
import model.enemy.Vase;
import model.entities.Character;
import model.entities.CharacterEnvironment;
import model.entities.EnemyEnvironment;
import model.entities.Position;
import model.entities.Stuntman;
import model.palace.Palace;
import model.palace.PalaceImpl;
import model.palace.Window;
import model.palace.Window.StatusOfWindow;
import utils.Pair;

/**
 * Test the collision between the stuntman and the other entities.
 */
public class CollisionTest {

    private static final double STUNTMAN_SIZE_RATIO = 0.63;
    private static final double X_POS = 1305;
    private static final double Y_POS = 100;
    private static final double SHIFT = 10;
    private static final double DIM = 10;
    private static final int SIGHT_FLOOR = 12;
    private static final int WINDOWS_PER_FLOOR = 6;
    private static final double SCREEN_X_RATIO = 0.4;
    private static final double WINDOWS_WIDTH = Toolkit.getDefaultToolkit().getScreenSize().getWidth() / 12.5;
    private static final double WINDOWS_HEIGHT = Toolkit.getDefaultToolkit().getScreenSize().getHeight() / 11;

    private final Character stuntman = new Stuntman(new Position(X_POS, Y_POS), new Pair<>(SHIFT, SHIFT),
            new CharacterEnvironment(new Position(X_POS, Y_POS), SHIFT * 2, SHIFT * STUNTMAN_SIZE_RATIO,
                    new Pair<>(SHIFT, SHIFT)));
    private final Enemy vase = new Vase(new Pair<>(DIM, DIM),
            new EnemyEnvironment(new Position(), DIM / 2, DIM / 2, Optional.empty()));
    private final Enemy hawk = new Hawk(new Pair<>(DIM, DIM),
            new EnemyEnvironment(new Position(), DIM / 2, DIM / 2, Optional.empty()));
    private final Palace palace = new PalaceImpl(this.createWindowsPosition());
    private final Bonus life = new LifeBonus(new Pair<Double, Double>(DIM, DIM),
            new EnemyEnvironment(new Position(), DIM, DIM, Optional.empty()));
    private final Collidable<BodyFixture> stunt = new Body();
    private final Collidable<BodyFixture> env = new Body();
    private final BroadphaseDetector<Collidable<BodyFixture>, BodyFixture> bp = new Sap<>();

    /**
     * Add the positions to the windows.
     * 
     * @return The list of position lists.
     */
    private List<List<Position>> createWindowsPosition() {
        List<List<Position>> windowsPosition = new ArrayList<List<Position>>();
        List<Position> tmp = new ArrayList<Position>();
        for (int i = 0; i <= SIGHT_FLOOR; i++) {
            for (int j = 0; j < WINDOWS_PER_FLOOR; j++) {
                tmp.add(new Position(
                        Toolkit.getDefaultToolkit().getScreenSize().getWidth() * SCREEN_X_RATIO + j * WINDOWS_WIDTH
                                + WINDOWS_WIDTH / 2,
                        Toolkit.getDefaultToolkit().getScreenSize().getHeight() - i * WINDOWS_HEIGHT
                                - WINDOWS_HEIGHT / 2));
            }
            windowsPosition.add(new ArrayList<>(tmp));
            tmp.clear();
        }
        return windowsPosition;
    }

    /**
     * Test collision between stuntman and vase.
     */
    @org.junit.Test
    public void testWithVase() {
        this.vase.setPosition(new Position(this.stuntman.getPosition().getX(),
                this.stuntman.getEnvironment().getShape().getVertices()[3].y - SHIFT * 3));
        stunt.addFixture(this.stuntman.getEnvironment().getShape());
        env.addFixture(this.vase.getEnvironment().getShape());
        assertFalse(bp.detect(stunt, env));
        this.vase.moveDown();
        this.vase.moveDown();
        this.vase.moveDown();
        this.vase.moveDown();
        assertTrue(bp.detect(stunt, env));
    }

    /**
     * Test collision between stuntman and hawk.
     */
    @org.junit.Test
    public void testWithHawk() {
        this.hawk.setPosition(
                new Position(this.stuntman.getPosition().getX() - SHIFT, this.stuntman.getPosition().getY()));
        stunt.addFixture(this.stuntman.getEnvironment().getShape());
        env.addFixture(this.hawk.getEnvironment().getShape());
        assertFalse(bp.detect(stunt, env));
        this.hawk.moveRight();
        this.hawk.moveRight();
        this.hawk.moveRight();
        assertTrue(bp.detect(stunt, env));
    }

    /**
     * Test collision between stuntman and a closed window.
     */
    @org.junit.Test
    public void testWithWindow() {
        // The stuntman is initially situated between first and second floor
        List<Window> wins = this.palace.getFloors().get(0).getWindows();
        wins.stream().filter(win -> win.getStatus().equals(StatusOfWindow.CLOSE))
                .forEach(win -> assertFalse(this.stuntman.getEnvironment().getShape().contains(win.getPosition())));

        wins = wins.stream().peek(win -> win.changeStatus()).collect(Collectors.toList());
        wins.stream().filter(win -> win.getStatus().equals(StatusOfWindow.CLOSE))
                .forEach(win -> assertFalse(this.stuntman.getEnvironment().getShape().contains(win.getPosition())));

        wins = wins.stream().peek(win -> win.changeStatus()).collect(Collectors.toList());
        wins.stream().filter(win -> this.stuntman.getEnvironment().getShape().contains(win.getPosition()))
                .forEach(win -> assertTrue(win.getStatus().equals(StatusOfWindow.CLOSE)));
    }

    /**
     * Test collision between stuntman and a bonus.
     */
    @org.junit.Test
    public void testWithBonus() {
        this.life.setPosition(new Position(this.stuntman.getPosition().getX() - SHIFT,
                this.stuntman.getPosition().getY() - SHIFT * 3));
        this.stunt.addFixture(this.stuntman.getEnvironment().getShape());
        this.env.addFixture(this.life.getEnvironment().getShape());
        assertFalse(bp.detect(this.stunt, this.env));
        this.life.shiftDown();
        this.life.shiftDown();
        this.stuntman.moveLeft();
        assertTrue(bp.detect(this.stunt, this.env));
    }
}
