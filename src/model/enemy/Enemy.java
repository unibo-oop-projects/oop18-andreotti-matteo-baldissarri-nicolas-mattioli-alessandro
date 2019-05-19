package model.enemy;

import model.entities.Position;

/**
 * 
 * Abstract Enemy class.
 *
 */
public abstract class Enemy {

    /**
     * 
     * The position of Enemy.
     * 
     */
    protected Position position;

    /**
     * 
     * @param position The position of enemy.
     * 
     */
    public Enemy(final Position position) {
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

    /**
     * 
     * @param position The new position.
     * 
     */
    public void updatePosition(final Position position) {
        this.position = position;
    }

    /**
     * 
     * @param y The new y value.
     * 
     */
    public void updatePosition(final double y) {
        this.position.changePosition(this.position.getX(), y);
    }

}
