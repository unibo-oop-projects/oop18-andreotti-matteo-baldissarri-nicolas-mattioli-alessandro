package model.bonus;

import model.entities.Stuntman;
import utils.Pair;

/**
 * 
 * Implementation of LifeBomus Class.
 * 
 */
public class LifeBonus extends AbstractBonus {

    /**
     * LifeBonus constructor.
     * 
     * @param size The Size of LifeBonus.
     */
    public LifeBonus(final Pair<Double, Double> size) {
        super(size);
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
}
