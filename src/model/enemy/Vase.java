package model.enemy;

import java.awt.Toolkit;

import utils.Pair;

/**
 * Implements the Vase.
 */
public final class Vase extends AbstractEnemy {

    private static final int SPEED = 5;
    private static final double SCREEN_HEIGHT = Toolkit.getDefaultToolkit().getScreenSize().getHeight();

    /**
     * Vase builder.
     * 
     * @param dimension The dimension of vase.
     */
    public Vase(final Pair<Double, Double> dimension) {
        super(dimension);
    }

    /**
     * Update the position of Hawk.
     */
    public void move() {
        if (this.getEnvironment().getShape().getVertices()[3].y >= SCREEN_HEIGHT) {
            this.setInGame(false);
        } else {
            this.getEnvironment().move(0, SPEED);
        }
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
