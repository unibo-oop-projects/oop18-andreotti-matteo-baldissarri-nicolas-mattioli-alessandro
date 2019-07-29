package controller;

import java.util.List;

import org.dyn4j.geometry.Vector2;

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
    public Stuntman createStuntman(final Vector2 initPos, final Pair<Double, Double> shift) {
        return new Stuntman(initPos, shift);
    }

    @Override
    public Palace createPalace(final List<List<Position>> positions) {
        return new PalaceImpl(positions);
    }

}
