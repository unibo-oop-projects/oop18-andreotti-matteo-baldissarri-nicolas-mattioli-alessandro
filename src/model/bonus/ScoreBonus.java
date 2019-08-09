package model.bonus;

import java.awt.Toolkit;

import controller.Score;
import model.entities.Environment;
import utils.Pair;

/**
 * 
 * Implementation of ScoreBonus Class.
 *
 */
public class ScoreBonus extends AbstractBonus {

    private static final double SCREEN_WIDTH = Toolkit.getDefaultToolkit().getScreenSize().getWidth();

    /**
     * ScoreBonus constructor.
     * 
     * @param size        The Size of ScoreBonus.
     * @param environment The environment of ScoreBonus
     */
    public ScoreBonus(final Pair<Double, Double> size, final Environment environment) {
        super(size, environment);
    }

    /**
     * Increase of the score.
     * 
     * @param s The score Object
     */
    public void increaseScore(final Score s) {
        int score = s.getScore();
        score = (score / 100) * 10;
        s.increaseScore(score);
    }

    @Override
    public final void moveUp() {
        throw new UnsupportedOperationException("Invalid operation for movement of ScoreBonus.");

    }

    /**
     * Move the ScoreBonus down.
     */
    public final void moveDown() {
        this.move(0, this.getHeight() / 10);
    }

    @Override
    public final void moveLeft() {
        throw new UnsupportedOperationException("Invalid operation for movement of ScoreBonus.");

    }

    @Override
    public final void moveRight() {
        throw new UnsupportedOperationException("Invalid operation for movement of ScoreBonus.");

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
