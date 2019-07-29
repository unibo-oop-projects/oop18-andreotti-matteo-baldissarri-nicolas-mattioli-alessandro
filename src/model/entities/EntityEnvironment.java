package model.entities;

import java.util.Optional;

import org.dyn4j.geometry.Vector2;

/**
 * Models the environment in which a entity is situated.
 */
public final class EntityEnvironment extends AbstractEnvironment {

    /**
     * @param height  The height of the entity
     * @param width   The width of the entity
     * @param borders The entity's boundaries
     */
    public EntityEnvironment(final Vector2 initPos, final double height, final double width, final Optional<Border> borders) {
        super(initPos, height, width, borders);
    }

    @Override
    public boolean canMove(final Vector2 position) {
        if (!this.getBorders().isPresent()) {
            return true;
        }
        return this.getBorders().get().getBottom().isPresent()
                && position.y <= this.getBorders().get().getBottom().get()
                && this.getBorders().get().getTop().isPresent() && position.y >= this.getBorders().get().getTop().get()
                && this.getBorders().get().getLeft().isPresent()
                && position.x >= this.getBorders().get().getLeft().get()
                && this.getBorders().get().getRight().isPresent()
                && position.x <= this.getBorders().get().getRight().get();
    }

}
