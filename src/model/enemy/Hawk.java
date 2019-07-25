package model.enemy;

import model.entities.EntityPosition;
import utils.Pair;

/**
 * 
 * Implements the Hawk.
 *
 */
public final class Hawk extends AbstractEnemy {

    private static final int SPEED = 2;

    /**
     * 
     * Hawk builder.
     * @param dimension The dimension of Hawk.
     * 
     */
    public Hawk(final Pair<Double, Double> dimension) {
        super(dimension);
    }

    /**
     * 
     * Update the position of Hawk.
     * 
     */
    public void move() {
        this.setPosition(new EntityPosition(this.getPosition().getX() + SPEED, this.getPosition().getY()));
    }

    @Override
    public void moveUp() {
        throw new UnsupportedOperationException("Invalid operation for movemnt of Hawk");
    }

    /**
     * 
     * Move hawk down when stuntman move up.
     * 
     */
    public void moveDown() {
        this.setPosition(new EntityPosition(this.getPosition().getX(), this.getPosition().getY() + this.getSize().getY() / 10));
    }
    @Override
    public void moveLeft() {
        throw new UnsupportedOperationException("Invalid operation for movemnt of Hawk");
    }

    @Override
    public void moveRight() {
        throw new UnsupportedOperationException("Invalid operation for movemnt of Hawk");
    }
}
