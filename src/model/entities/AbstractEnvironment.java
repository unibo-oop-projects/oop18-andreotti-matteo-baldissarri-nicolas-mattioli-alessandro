package model.entities;

import java.util.Optional;

import org.dyn4j.geometry.Rectangle;
import org.dyn4j.geometry.Vector2;

/**
 * This class provides a skeletal implementation of the {@link Environment}
 * interface to minimize the effort required to implement this interface.
 */
public abstract class AbstractEnvironment implements Environment {

    private final Rectangle entityShape;
    private final Optional<Border> borders;

    /**
     * @param initPos The initial position of the entity
     * @param height  The height of the entity
     * @param width   The width of the entity
     * @param borders The entity's boundaries
     */
    public AbstractEnvironment(final Vector2 initPos, final double height, final double width,
            final Optional<Border> borders) {
        this.entityShape = new Rectangle(width, height);
        this.entityShape.translate(initPos.x, initPos.y);
        this.borders = borders;
    }

    @Override
    public abstract boolean canMove(Vector2 position);

    /**
     * Move the entity in a new position.
     */
    @Override
    public void move(final double x, final double y) {
        final Vector2 pos = this.entityShape.getCenter().sum(x, y);
        if (this.canMove(pos)) {
            this.entityShape.translate(pos);
        }
    }

    /**
     * @return The entity position
     */
    @Override
    public Vector2 getPosition() {
        return this.entityShape.getCenter();
    }

    /**
     * @return The boundaries of the entity's environment
     */
    @Override
    public Optional<Border> getBorders() {
        return this.borders;
    }

}
