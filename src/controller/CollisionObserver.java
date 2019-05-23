package controller;

import java.util.List;

import model.entities.Position;
import model.entities.Stuntman;
import model.palace.Floor;
import utils.Pair;

/**
 * Manages the collisions.
 */
public interface CollisionObserver {

    /**
     * Check if the stuntman is over a closed window.
     * 
     * @param stuntman     The Stuntman
     * @param floors       The floors list of the Palace
     * @param windowHeight The windows height
     */
    void collideWithClosedWindow(Stuntman stuntman, List<Floor> floors, double windowHeight);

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
