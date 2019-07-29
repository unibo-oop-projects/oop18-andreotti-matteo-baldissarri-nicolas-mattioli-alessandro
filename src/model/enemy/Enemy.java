package model.enemy;

import org.dyn4j.geometry.Vector2;

import model.entities.Environment;
import model.entities.Movable;
import utils.Pair;

/**
 * 
 * Interface of Abstract Enemy class.
 *
 */
public interface Enemy extends Movable {

    /**
     * 
     * @return The Position of Enemy.
     * 
     */
    Vector2 getPosition();

    /**
     * 
     * Set the new enemy position.
     * 
     * @param position The new Enemy Position.
     * 
     */
    void setPosition(Vector2 position);

    /**
     * 
     * @return The size of Enemy.
     */
    Pair<Double, Double> getSize();

    /**
     * 
     * Update the position of Enemy.
     * 
     */
    void move();

    /**
     * @return The enemy environment
     */
    Environment getEnvironment();

}
