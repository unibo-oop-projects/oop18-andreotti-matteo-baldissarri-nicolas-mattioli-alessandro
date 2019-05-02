package controller;

import model.entities.EntityPosition;
import model.entities.Stuntman;
import utils.Pair;

/**
 * Create the game entities.
 */
public class EntityFactoryController implements EntityFactoryObserver {

    /**
     * Create the Climber.
     * 
     * @param initPos The initial position of the Stuntman on the game map
     * @param shift   The displacement size of the Stuntman
     * @return The Stuntman
     */
    @Override
    public Stuntman createStuntman(final EntityPosition initPos, final Pair<Double, Double> shift) {
        return new Stuntman(initPos, shift);
    }

}
