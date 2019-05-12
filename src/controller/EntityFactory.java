package controller;

import model.entities.EntityPosition;
import model.entities.Stuntman;
import utils.Pair;

/**
 * Builds and maintains entities.
 */
public class EntityFactory {

    private final EntityFactoryObserver factoryObserver;
    private Stuntman stuntman;

    /**
     * Instantiate the factory controller.
     */
    public EntityFactory() {
        this.factoryObserver = new EntityFactoryController();
    }

    /**
     * Initialize the Stuntman.
     * 
     * @param initPos The stuntman's initial position
     * @param shift   The displacement size of the Stuntman
     */
    public void stuntman(final EntityPosition initPos, final Pair<Double, Double> shift) {
        this.stuntman = this.factoryObserver.createStuntman(initPos, shift);
    }

    /**
     * @return The Stuntman
     */
    public Stuntman getStuntman() {
        return this.stuntman;
    }

}
