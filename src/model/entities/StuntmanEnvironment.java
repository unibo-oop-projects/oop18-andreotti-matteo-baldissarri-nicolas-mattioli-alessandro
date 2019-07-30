package model.entities;

import java.util.Optional;

/**
 * Models the environment in which the stuntman is situated.
 */
public final class StuntmanEnvironment extends AbstractEnvironment {

    /**
     * @param initPos The stuntman's initial position
     * @param height  The height of the stuntman
     * @param width   The width of the stuntman
     * @param borders The stuntman's boundaries
     */
    public StuntmanEnvironment(final Position initPos, final double height, final double width,
            final Optional<Border> borders) {
        super(initPos, height, width, borders);
    }

    @Override
    public boolean canMove(final Position position) {
        if (!this.getBorders().isPresent()) {
            return true;
        }
        return (!this.getBorders().get().getTop().isPresent()
                || position.getY() >= this.getBorders().get().getTop().get())
                && (!this.getBorders().get().getBottom().isPresent()
                        || position.getY() <= this.getBorders().get().getBottom().get())
                && (!this.getBorders().get().getLeft().isPresent()
                        || position.getX() >= this.getBorders().get().getLeft().get())
                && (!this.getBorders().get().getRight().isPresent()
                        || position.getX() <= this.getBorders().get().getRight().get());
    }

}
