package model.enemy;

import model.entities.EntityPosition;
import model.entities.Position;
import utils.Pair;

/**
 * 
 * Abstract Enemy class.
 *
 */
public abstract class AbstractEnemy implements Enemy {

    /**
     * 
     * The position of Enemy.
     * 
     */
    private Position position;

    private boolean spawned = false;

    private final Pair<Double, Double> size;


    /**
     * 
     * @param size The size of Enemy.
     * 
     */
    public AbstractEnemy(final Pair<Double, Double> size) {
        this.size = size;
        this.position = null;
    }

    /**
     * 
     * @return The Position of Enemy.
     * 
     */
    public Position getPosition() {
        return this.position;
    }

    /**
     * 
     * Set the new enemy position.
     * @param position The new Enemy Position.
     * 
     */
    public void setPosition(final EntityPosition position) {
        this.position = position;
    }

    /**
     * 
     * @return The size of Enemy.
     */
    public Pair<Double, Double> getSize() {
        return this.size;
    }

    /**
     * 
     * @return True if the Enemy is in game, otherwise False.
     */
    public boolean isInGame() {
           return this.spawned;
    }

    /**
     * 
     * Set True if the Enemy is in game, otherwise false.
     * @param state The new State of Enemy.
     * 
     */
    public void setInGame(final boolean state) {
        this.spawned = state;
    }

}
