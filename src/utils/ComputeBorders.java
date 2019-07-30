package utils;

import java.util.Optional;

import org.dyn4j.geometry.Vector2;

import model.entities.Border;

/**
 * Calculate entity boundaries.
 */
public final class ComputeBorders {

    private static final int SIGHT_FLOOR = 11;
    private static final int WINDOW_LEFT_OF_STUNTMAN = 3;
    private static final int WINDOW_RIGHT_OF_STUNTMAN = 2;

    private ComputeBorders() {

    }

    /**
     * Calculate Stuntman boundaries.
     * 
     * @param position The stuntman position
     * @param dim The windows dimension
     * @return The border of the stuntman
     */
    public static Border computeStuntmanBorder(final Vector2 position, final Pair<Double, Double> dim) {
        return new Border(Optional.of(position.x - dim.getY() * SIGHT_FLOOR + dim.getY()),
                          Optional.of(position.y + dim.getY() / 2),
                          Optional.of(position.x - dim.getX() * WINDOW_LEFT_OF_STUNTMAN - dim.getX() / 2),
                          Optional.of(position.x + dim.getX() * WINDOW_RIGHT_OF_STUNTMAN + dim.getX() / 2));
    }

}
