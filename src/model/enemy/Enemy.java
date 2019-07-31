package model.enemy;

import model.entities.Environment;
import model.entities.Movable;
import model.entities.Position;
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
    Position getPosition();

    /**
     * 
     * Set the new enemy position.
     * 
     * @param position The new Enemy Position.
     * 
     */
    void setPosition(Position position);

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
