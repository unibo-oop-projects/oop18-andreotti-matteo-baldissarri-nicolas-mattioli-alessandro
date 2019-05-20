package model.enemy;

import model.entities.Movable;
import model.entities.Position;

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
     * Update the position of Enemy.
     * 
     */
    void move();

}
