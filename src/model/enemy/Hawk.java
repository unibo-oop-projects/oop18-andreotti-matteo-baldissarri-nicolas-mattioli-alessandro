package model.enemy;

import model.entities.Position;

/**
 * 
 * Implements the Hawk.
 *
 */
public final class Hawk extends AbstractEnemy {

    private static final int SPEED = 5;

    /**
     * 
     * Hawk builder.
     * @param position The position of vase.
     * 
     */
    public Hawk(final Position position) {
        super(position);
    }

    /**
     * 
     * Update the position of Hawk.
     * 
     */
    public void move() {
        getPosition().changePosition(SPEED, 0);
    }

    @Override
    public void moveUp() {
        throw new UnsupportedOperationException("Invalid operation for movemnt of Vase");
    }

    @Override
    public void moveDown() {
        throw new UnsupportedOperationException("Invalid operation for movemnt of Vase");
    }

    @Override
    public void moveLeft() {
        throw new UnsupportedOperationException("Invalid operation for movemnt of Vase");
    }

    @Override
    public void moveRight() {
        move();
    }

}
