package controller;

import java.util.List;

import org.dyn4j.geometry.Vector2;

import model.entities.Position;
import model.entities.Stuntman;
import model.palace.Palace;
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
    Stuntman createStuntman(Vector2 initPos, Pair<Double, Double> shift);

    /**
     * Create the Palace.
     * 
     * @param positions The list of window positions
     * @return The Palace
     */
    Palace createPalace(List<List<Position>> positions);

}
