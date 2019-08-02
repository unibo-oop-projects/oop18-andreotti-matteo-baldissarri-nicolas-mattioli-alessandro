package model.bonus;

import controller.Score;
import utils.Pair;

/**
 * 
 * Implementation of ScoreBonus Class.
 *
 */
public class ScoreBonus extends AbstractBonus {

    /**
     * ScoreBonus constructor.
     * 
     * @param size The Size of ScoreBonus.
     */
    public ScoreBonus(final Pair<Double, Double> size) {
        super(size);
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
}
