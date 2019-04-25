package model.entities;

/**
 * This class provides a skeletal implementation of the {@link Position}
 * interface to minimize the effort required to implement this interface.
 */
public abstract class AbstractPosition implements Position {

    private final double x;
    private final double y;

    /**
     * @param x The horizontal position
     * @param y The vertical position
     */
    public AbstractPosition(final double x, final double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * @return The horizontal position
     */
    @Override
    public double getX() {
        return this.x;
    }

    /**
     * @return The vertical position
     */
    @Override
    public double getY() {
        return this.y;
    }

    @Override
    public abstract Position changePosition(Position pos);

    @Override
    public abstract Position changePosition(double x, double y);

    /**
     * Determines if two positions are equal.
     * 
     * @param o A possible position to compare
     */
    @Override
    public boolean equals(final Object o) {
        if (o instanceof Position) {
            final Position p = (Position) o;
            return this.x == p.getX() && this.y == p.getY();
        }
        return false;
    }

    /**
     * Define the hashcode of this Position.
     * 
     * @return The hashcode
     */
    @Override
    public int hashCode() {
        return (int) Math.pow(this.x, this.y);
    }

    /**
     * Returns a string representation of the Position.
     * 
     * @return A string representation of the Position
     */
    @Override
    public String toString() {
        return "[" + this.x + ", " + this.y + "]";
    }

}
