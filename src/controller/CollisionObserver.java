package controller;

import model.entities.Position;
import utils.Pair;

/**
 * Manages the collisions.
 */
public interface CollisionObserver {

    /**
     * Check if the stuntman is over a closed window.
     */
    void collideWithClosedWindow();

    /**
     * Check if the stuntman collides with a vase.
     * 
     * @param stuntmanPos The stuntman's position
     * @param vasePos     The vase's position
     * @param stuntmanDim The stuntman's dimension
     * @param vaseDim     The vase's dimension
     */
    void colliedWithVase(Position stuntmanPos, Position vasePos, Pair<Double, Double> stuntmanDim,
            Pair<Double, Double> vaseDim);

    /**
     * Check if the stuntman collied with a hawk.
     * 
     * @param stuntmanPos The stuntman's position
     * @param hawkPos     The hawk's position
     * @param stuntmanDim The stuntman's dimension
     * @param hawkDim     The hawk's dimension
     */
    void collideWithHawk(Position stuntmanPos, Position hawkPos, Pair<Double, Double> stuntmanDim,
            Pair<Double, Double> hawkDim);

}
