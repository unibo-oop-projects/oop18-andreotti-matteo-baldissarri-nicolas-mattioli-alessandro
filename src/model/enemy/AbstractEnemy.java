package model.enemy;

import model.entities.Position;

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

    /**
     * 
     * The constant movement of the enemy.
     * 
     */
    protected static final int CHANGE_POSITION = 50;

    /**
     * 
     * @param position The position of enemy.
     * 
     */
    public AbstractEnemy(final Position position) {
        this.position = position;
    }

    /**
     * 
     * @return The Position of Enemy.
     * 
     */
    public Position getPosition() {
        return this.position;
    }

}
