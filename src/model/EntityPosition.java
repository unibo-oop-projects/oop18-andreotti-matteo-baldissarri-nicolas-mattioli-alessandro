package model;

/**
 * Models the Position for the mobile entities.
 */
public class EntityPosition extends AbstractPosition {

    /**
     * @param x The horizontal position
     * @param y The vertical position
     */
    public EntityPosition(final int x, final int y) {
        super(x, y);
    }

    /**
     * Change entity's position.
     * 
     * @param pos The new position
     * @return The entity's new position
     */
    @Override
    public Position changePosition(final Position pos) {
        return new EntityPosition(pos.getX(), pos.getY());
    }

    /**
     * Change entity's position.
     * 
     * @param x The new horizontal position
     * @param y The new vertical position
     * @return The entity's new position
     */
    @Override
    public Position changePosition(final int x, final int y) {
        return new EntityPosition(x, y);
    }

}
