package model.bonus;

import java.awt.Toolkit;

import model.entities.Environment;
import model.entities.Stuntman;
import utils.Pair;

/**
 * 
 * Implementation of LifeBomus Class.
 * 
 */
public class LifeBonus extends AbstractBonus {

    private static final double SCREEN_WIDTH = Toolkit.getDefaultToolkit().getScreenSize().getWidth();

    /**
     * LifeBonus constructor.
     * 
     * @param size        The Size of LifeBonus.
     * @param environment The environment of LifeBonus
     */
    public LifeBonus(final Pair<Double, Double> size, final Environment environment) {
        super(size, environment);
    }

    /**
     * 
     * Increase the life of Stuntman.
     * 
     * @param s The Stuntman.
     */
    public void lifeIncrease(final Stuntman s) {
        if (!s.getLife().isMaximum()) {
            s.getLife().increment();
        }
    }

    @Override
    public final void moveUp() {
        throw new UnsupportedOperationException("Invalid operation for movement of LifeBonus.");

    }

    /**
     * Move the LifeBonus down.
     */
    public final void moveDown() {
        this.move(0, this.getHeight() / 10);
    }

    @Override
    public final void moveLeft() {
        throw new UnsupportedOperationException("Invalid operation for movement of LifeBonus.");

    }

    @Override
    public final void moveRight() {
        throw new UnsupportedOperationException("Invalid operation for movement of LifeBonus.");

    }

    @Override
    public final boolean checkInGame() {
        if (this.getEnvironment().getShape().getVertices()[0].x >= SCREEN_WIDTH) {
            this.setInGame(false);
            return false;
        }
        return true;
    }
}
