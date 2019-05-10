package controller;

import model.entities.Position;
import model.entities.Stuntman;
import utils.Pair;

/**
 * Manage the collisions between entities.
 */
public class CollisionController implements CollisionObserver {

    private final Stuntman stuntman;

    /**
     * Initialize the stuntman.
     * 
     * @param stuntman The stuntman
     */
    public CollisionController(final Stuntman stuntman) {
        this.stuntman = stuntman;
    }

    @Override
    public void collideWithClosedWindow() {
        // TODO Auto-generated method stub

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
            this.stuntman.getLife().decrement();
            if (this.stuntman.getLife().isConsummate()) {
                // GameController.lost()
            }
        }
    }

}
