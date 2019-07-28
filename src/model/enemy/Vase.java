package model.enemy;

import model.entities.EntityPosition;
import utils.Pair;

/**
 * 
 * Implements the Vase.
 *
 */
public final class Vase extends AbstractEnemy {


    private static final int SPEED = 5;

    /**
     * 
     * Vase builder.
     * @param dimension The dimension of vase.
     * 
     */
    public Vase(final Pair<Double, Double> dimension) {
        super(dimension);
    }

    /**
     * 
     * Update the position of Hawk.
     * 
     */
    public void move() {
        this.setPosition(new EntityPosition(this.getPosition().getX(), this.getPosition().getY() + SPEED));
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
        throw new UnsupportedOperationException("Invalid operation for movemnt of Vase");
    }
}
