package model.enemy;

import model.entities.Position;

/**
 * 
 * Implements the Vase.
 *
 */
public final class Vase extends AbstractEnemy {

    private static final int SPEED = 8;

    /**
     * 
     * Vase builder.
     * @param position The position of vase.
     * 
     */
    public Vase(final Position position) {
        super(position);
    }

    /**
     * 
     * Update the position of Hawk.
     * 
     */
    public void move() {
        getPosition().changePosition(0, SPEED);
    }

    @Override
    public void moveUp() {
        throw new UnsupportedOperationException("Invalid operation for movemnt of Vase");
    }

    @Override
    public void moveDown() {
        move();
    }

    @Override
    public void moveLeft() {
        throw new UnsupportedOperationException("Invalid operation for movemnt of Vase");
    }

    @Override
    public void moveRight() {
        throw new UnsupportedOperationException("Invalid operation for movemnt of Vase");
    }
}
