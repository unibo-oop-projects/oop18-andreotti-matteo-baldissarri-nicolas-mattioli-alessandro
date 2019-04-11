package model;

/**
 * Models the environment in which a entity is situated.
 */
public class EntityEnvironment {

    private Position position;
    private final int xUpperBound;
    private final int xLowerBound;
    private final int yUpperBound;
    private final int yLowerBound;

    /**
     * @param position The initial position of the entity
     * @param borders  The entity's boundaries
     */
    public EntityEnvironment(final Position position, final Border borders) {
        this.position = position;
        this.xUpperBound = borders.getRight();
        this.xLowerBound = borders.getLeft();
        this.yUpperBound = borders.getTop();
        this.yLowerBound = borders.getBottom();
    }

    /**
     * @param pos The position to compare
     * @return If the position is within the boundaries
     */
    public boolean canMove(final Position pos) {
        return pos.getX() >= this.xLowerBound && pos.getX() <= this.xUpperBound
               && pos.getY() >= this.yLowerBound && pos.getY() <= this.yUpperBound;
    }

    /**
     * Move the entity in a new position.
     * 
     * @param pos The new possible position
     */
    public void move(final Position pos) {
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
