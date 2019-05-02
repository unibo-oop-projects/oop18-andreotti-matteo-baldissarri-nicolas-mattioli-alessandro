package controller;

import model.entities.EntityPosition;
import model.entities.Stuntman;
import utils.Pair;

/**
 * Models the entities creation.
 */
public interface EntityFactoryObserver {

    /**
     * Create the Climber.
     * 
     * @param initPos The initial position of the Stuntman on the game map
     * @param shift   The displacement size of the Stuntman
     * @return The Stuntman
     */
    Stuntman createStuntman(EntityPosition initPos, Pair<Double, Double> shift);

}
