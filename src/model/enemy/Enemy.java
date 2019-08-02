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

    /**
     * @return True if the Enemy is in game, otherwise False.
     */
    boolean isInGame();

    /**
     * 
     * Set True if the Enemy is in game, otherwise false.
     * 
     * @param state The new State of Enemy.
     * 
     */
    void setInGame(boolean state);
}
