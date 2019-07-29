package model.entities;

import org.dyn4j.geometry.Rectangle;
import org.dyn4j.geometry.Vector2;

/**
 * This class provides a skeletal implementation of the {@link Environment}
 * interface to minimize the effort required to implement this interface.
 */
public abstract class AbstractEnvironment implements Environment {

    private final Rectangle entityShape;

    /**
     * @param height The height of the entity
     * @param width  The width of the entity
     */
    public AbstractEnvironment(final double height, final double width) {
        this.entityShape = new Rectangle(width, height);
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

}
