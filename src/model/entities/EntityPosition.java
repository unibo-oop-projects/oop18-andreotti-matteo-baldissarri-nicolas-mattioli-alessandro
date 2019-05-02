package model.entities;

/**
 * Models the Position for the mobile entities.
 */
public class EntityPosition extends AbstractPosition {

    /**
     * @param x The horizontal position
     * @param y The vertical position
     */
    public EntityPosition(final double x, final double y) {
        super(x, y);
    }

    /**
     * Change entity's position.
     * 
     * @param pos The entity displacement
     * @return The entity's new position
     */
    @Override
    public Position changePosition(final Position pos) {
        return new EntityPosition(this.getX() + pos.getX(), this.getY() + pos.getY());
    }

    /**
     * Change entity's position.
     * 
     * @param x The horizontal displacement
     * @param y The vertical displacement
     * @return The entity's new position 
     */
    @Override
    public Position changePosition(final double x, final double y) {
        return new EntityPosition(this.getX() + x, this.getY() + y);
    }

}
