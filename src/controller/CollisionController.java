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
        if ((vasePos.getY() + vaseDim.getY() / 2 >= stuntmanPos.getY() - stuntmanDim.getY() / 2
                && vasePos.getY() + vaseDim.getY() / 2 <= stuntmanPos.getY() + stuntmanDim.getY() / 2
                || vasePos.getY() - vaseDim.getY() / 2 <= stuntmanPos.getY() + stuntmanDim.getY() / 2
                && vasePos.getY() - vaseDim.getY() / 2 >= stuntmanPos.getY() - stuntmanDim.getY() / 2)
                && vasePos.getX() + vaseDim.getX() / 2 >= stuntmanPos.getX() - stuntmanDim.getX() / 2
                && vasePos.getX() + vaseDim.getX() / 2 <= stuntmanPos.getX() + stuntmanDim.getX() / 2
                || vasePos.getX() - vaseDim.getX() / 2 >= stuntmanPos.getX() - stuntmanDim.getX() / 2
                && vasePos.getX() - vaseDim.getX() / 2 <= stuntmanPos.getX() + stuntmanDim.getX() / 2) {
            this.stuntman.getLife().decrement();
            if (this.stuntman.getLife().isConsummate()) {
                // GameController.lost()
            }
        }
    }

    @Override
    public void collideWithHawk(final Position stuntmanPos, final Position hawkPos,
            final Pair<Double, Double> stuntmanDim, final Pair<Double, Double> hawkDim) {
        // TODO Auto-generated method stub

    }

}
