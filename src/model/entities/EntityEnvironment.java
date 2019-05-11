package model.entities;

/**
 * Models the environment in which a entity is situated.
 */
public class EntityEnvironment {

    private Position position;
    private final Border borders;

    /**
     * @param position The initial position of the entity
     * @param borders  The entity's boundaries
     */
    public EntityEnvironment(final EntityPosition position, final Border borders) {
        this.position = position;
        this.borders = borders;
    }

    /**
     * @param pos The position to compare
     * @return If the position is within the boundaries
     */
    public boolean canMove(final Position pos) {
        return pos.getX() >= this.borders.getLeft() && pos.getX() <= this.borders.getRight()
                && pos.getY() <= this.borders.getBottom() && pos.getY() >= this.borders.getTop();
    }

    /**
     * Move the entity in a new position.
     * 
     * @param x The horizontal displacement
     * @param y The vertical displacement
     */
    public void move(final double x, final double y) {
        final Position pos = this.position.changePosition(x, y);
        if (this.canMove(pos)) {
            this.position = pos;
        }
    }

    /**
     * @return The entity position
     */
    public Position getPosition() {
        return this.position;
    }
}
