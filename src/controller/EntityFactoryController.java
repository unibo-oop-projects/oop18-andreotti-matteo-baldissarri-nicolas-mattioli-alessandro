package controller;

import java.util.List;

import model.bonus.LifeBonus;
import model.bonus.ScoreBonus;
import model.enemy.Hawk;
import model.enemy.Vase;
import model.entities.Position;
import model.entities.Stuntman;
import model.palace.Palace;
import model.palace.PalaceImpl;
import utils.Pair;

/**
 * Create the game entities.
 */
public final class EntityFactoryController implements EntityFactoryObserver {

    @Override
    public Stuntman createStuntman(final Position initPos, final Pair<Double, Double> shift) {
        return new Stuntman(initPos, shift);
    }

    @Override
    public Palace createPalace(final List<List<Position>> positions) {
        return new PalaceImpl(positions);
    }

    @Override
    public Hawk createHawk(final Pair<Double, Double> dimension) {
        return new Hawk(dimension);
    }

    @Override
    public Vase createVase(final Pair<Double, Double> dimension) {
        return new Vase(dimension);
    }

    @Override
    public LifeBonus createLifeBonus(final Pair<Double, Double> size) {
        return new LifeBonus(size);
    }

    @Override
    public ScoreBonus createScoreBonus(final Pair<Double, Double> size) {
        return new ScoreBonus(size);
    }
}
