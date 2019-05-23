package controller;

import java.util.List;
import java.util.stream.Collectors;

import model.entities.EntityPosition;
import model.entities.Position;
import model.entities.Stuntman;
import model.palace.Floor;
import model.palace.Window;
import utils.Pair;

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
    public void collideWithClosedWindow(final Stuntman stuntman, final List<Floor> floors, final double windowHeight) {
        final List<Window> windows = floors.stream()
                                           .map(fl -> fl.getWindows())
                                           .flatMap(List::stream)
                                           .filter(win -> win.getStatus().equals(Window.StatusOfWindow.CLOSE))
                                           .collect(Collectors.toList());
        if (windows.stream()
                .anyMatch(win -> new EntityPosition(win.getPosition().getX(),
                        win.getPosition().getY() - windowHeight / 2).equals(stuntman.getPosition())
                        || new EntityPosition(win.getPosition().getX(), win.getPosition().getY() + windowHeight / 2)
                                .equals(stuntman.getPosition()))) {
            while (!stuntman.getLife().isConsummate()) {
                stuntman.getLife().decrement();
            }
            this.main.gameOver();
        }
    }

    /**
     * Check if the stuntman collides with a vase.
     */
    @Override
    public void colliedWithVase(final Position stuntmanPos, final Position vasePos,
            final Pair<Double, Double> stuntmanDim, final Pair<Double, Double> vaseDim) {
        this.collideWithEnemies(stuntmanPos, vasePos, stuntmanDim, vaseDim);
    }

    /**
     * Check if the stuntman collides with a hawk.
     */
    @Override
    public void collideWithHawk(final Position stuntmanPos, final Position hawkPos,
            final Pair<Double, Double> stuntmanDim, final Pair<Double, Double> hawkDim) {
        this.collideWithEnemies(stuntmanPos, hawkPos, stuntmanDim, hawkDim);
    }

    /**
     * Check if the stuntman collied with a enemy.
     * 
     * @param stuntmanPos The stuntman's position
     * @param enemyPos    The position of the enemy
     * @param stuntmanDim The stuntman's dimension
     * @param enemyDim    The dimension of the enemy
     */
    private void collideWithEnemies(final Position stuntmanPos, final Position enemyPos,
            final Pair<Double, Double> stuntmanDim, final Pair<Double, Double> enemyDim) {
        if ((enemyPos.getY() + enemyDim.getY() / 2 >= stuntmanPos.getY() - stuntmanDim.getY() / 2
                && enemyPos.getY() + enemyDim.getY() / 2 <= stuntmanPos.getY() + stuntmanDim.getY() / 2
                || enemyPos.getY() - enemyDim.getY() / 2 <= stuntmanPos.getY() + stuntmanDim.getY() / 2
                        && enemyPos.getY() - enemyDim.getY() / 2 >= stuntmanPos.getY() - stuntmanDim.getY() / 2)
                && enemyPos.getX() + enemyDim.getX() / 2 >= stuntmanPos.getX() - stuntmanDim.getX() / 2
                && enemyPos.getX() + enemyDim.getX() / 2 <= stuntmanPos.getX() + stuntmanDim.getX() / 2
                || enemyPos.getX() - enemyDim.getX() / 2 >= stuntmanPos.getX() - stuntmanDim.getX() / 2
                        && enemyPos.getX() - enemyDim.getX() / 2 <= stuntmanPos.getX() + stuntmanDim.getX() / 2) {
//            this.stuntman.getLife().decrement();
//            if (this.stuntman.getLife().isConsummate()) {
//                 GameController.lost()
//            }
        }
    }

}
