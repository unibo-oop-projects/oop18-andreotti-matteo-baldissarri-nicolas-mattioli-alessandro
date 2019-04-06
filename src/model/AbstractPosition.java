package model;

/**
 * This class provides a skeletal implementation of the {@link Position}
 * interface to minimize the effort required to implement this interface.
 */
public abstract class AbstractPosition implements Position {

    private final int x;
    private final int y;

    /**
     * @param x The horizontal position
     * @param y The vertical position
     */
    public AbstractPosition(final int x, final int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * @return The horizontal position
     */
    @Override
    public int getX() {
        return this.x;
    }

    /**
     * @return The vertical position
     */
    @Override
    public int getY() {
        return this.y;
    }

    @Override
    public abstract Position changePosition(Position pos);

    @Override
    public abstract Position changePosition(int x, int y);

}
