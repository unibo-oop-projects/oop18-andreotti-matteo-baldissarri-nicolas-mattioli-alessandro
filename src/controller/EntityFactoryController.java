package controller;

import java.util.List;

import model.enemy.Hawk;
import model.enemy.Vase;
import model.entities.EntityPosition;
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
    public Stuntman createStuntman(final EntityPosition initPos, final Pair<Double, Double> shift) {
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

}
