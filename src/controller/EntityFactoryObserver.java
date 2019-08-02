package controller;

import java.util.List;

import model.bonus.LifeBonus;
import model.bonus.ScoreBonus;
import model.enemy.Hawk;
import model.enemy.Vase;
import model.entities.Position;
import model.entities.Stuntman;
import model.palace.Palace;
import utils.Pair;

/**
 * Models the entities creation.
 */
public interface EntityFactoryObserver {

    /**
     * Create the Climber.
     * 
     * @param initPos The initial position of the Stuntman on the game map
     * @param shift   The displacement size of the Stuntman
     * @return The Stuntman
     */
    Stuntman createStuntman(Position initPos, Pair<Double, Double> shift);

    /**
     * Create the Palace.
     * 
     * @param positions The list of window positions
     * @return The Palace
     */
    Palace createPalace(List<List<Position>> positions);

    /**
     * Create the Hawk.
     * 
     * @param dimension The dimension of Hawk.
     * @return The Hawk
     */
    Hawk createHawk(Pair<Double, Double> dimension);

    /**
     * Create the Vase.
     * 
     * @param dimension The dimension of Vase.
     * @return The Vase
     */
    Vase createVase(Pair<Double, Double> dimension);

    /**
     * Create the LifeBonus.
     * 
     * @param size The size of the LifeBonus.
     * @return The LifeBonus
     */
    LifeBonus createLifeBonus(Pair<Double, Double> size);

    /**
     * Create the ScoreBonus.
     * 
     * @param size The size of the ScoreBonus.
     * @return The ScoreBonus
     */
    ScoreBonus createScoreBonus(Pair<Double, Double> size);

}
