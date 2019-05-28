package model.enemy;

import model.entities.EntityPosition;
import utils.Pair;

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
}
