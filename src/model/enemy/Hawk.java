package model.enemy;

import java.awt.Toolkit;

import utils.Pair;

/**
 * Implements the Hawk.
 */
public final class Hawk extends AbstractEnemy {

    private static final int SPEED = 2;
    private static final double SCREEN_WIDTH = Toolkit.getDefaultToolkit().getScreenSize().getWidth();

    /**
     * Hawk builder.
     * 
     * @param dimension The dimension of Hawk.
     */
    public Hawk(final Pair<Double, Double> dimension) {
        super(dimension);
    }

    /**
     * Update the position of Hawk.
     */
    public void move() {
        if (this.getEnvironment().getShape().getVertices()[0].x >= SCREEN_WIDTH
                || this.getEnvironment().getShape().getVertices()[1].y < 0) {
            this.setInGame(false);
        } else {
            this.getEnvironment().move(SPEED, 0);
        }

    }

    @Override
    public void moveUp() {
        throw new UnsupportedOperationException("Invalid operation for movemnt of Hawk");
    }

    /**
     * Move hawk down when stuntman move up.
     */
    public void moveDown() {
        this.getEnvironment().move(this.getPosition().getX(), this.getPosition().getY() + (this.getSize().getY() / 10));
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
