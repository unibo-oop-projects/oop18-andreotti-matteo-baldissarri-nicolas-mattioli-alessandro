package controller;

import java.util.List;
import java.util.stream.Collectors;

import org.dyn4j.collision.Collidable;
import org.dyn4j.collision.broadphase.BroadphaseDetector;
import org.dyn4j.collision.broadphase.Sap;
import org.dyn4j.dynamics.Body;
import org.dyn4j.dynamics.BodyFixture;
import org.dyn4j.geometry.Vector2;

import model.enemy.Enemy;
import model.entities.Stuntman;
import model.palace.Floor;
import model.palace.Window;

/**
 * Manage the collisions between entities.
 */
public final class CollisionController implements CollisionObserver {

    private final MainController main;

    /**
     * @param main The MainController
     */
    public CollisionController(final MainController main) {
        this.main = main;
    }

    @Override
    public void collideWithClosedWindow(final Stuntman stuntman, final List<Floor> floors) {
        final List<Vector2> windows = floors.stream()
                                            .map(fl -> fl.getWindows())
                                            .flatMap(List::stream)
                                            .filter(win -> win.getStatus().equals(Window.StatusOfWindow.CLOSE))
                                            .map(win -> win.getPosition())
                                            .collect(Collectors.toList());
        if (windows.stream().anyMatch(pos -> stuntman.getEnvironment().getShape().contains(pos))) {
            while (!stuntman.getLife().isConsummate()) {
                stuntman.getLife().decrement();
            }
            this.main.gameOver();
        }
    }

    @Override
    public void collideWithVase(final Stuntman stuntman, final Enemy vase) {
        this.collideWithEnemies(stuntman, vase);
    }

    @Override
    public void collideWithHawk(final Stuntman stuntman, final Enemy hawk) {
        this.collideWithEnemies(stuntman, hawk);
    }

    /**
     * Check if the stuntman collied with a enemy.
     * 
     * @param stuntman The stuntman
     * @param enemy    The enemy with which detect the collision
     */
    private void collideWithEnemies(final Stuntman stuntman, final Enemy enemy) {
        final Collidable<BodyFixture> collStuntman = new Body();
        collStuntman.addFixture(stuntman.getEnvironment().getShape());
        final Collidable<BodyFixture> collEnemy = new Body();
        collEnemy.addFixture(enemy.getEnvironment().getShape());
        final BroadphaseDetector<Collidable<BodyFixture>, BodyFixture> bp = new Sap<>();
        if (bp.detect(collStuntman, collEnemy)) {
            stuntman.getLife().decrement();
            enemy.setInGame(false);
            if (stuntman.getLife().isConsummate()) {
                this.main.gameOver();
            }
        }
    }

}
