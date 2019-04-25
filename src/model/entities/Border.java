package model.entities;

/**
 * Models the movement boundary of an entity.
 */
public class Border {

    private final double top;
    private final double bottom;
    private final double left;
    private final double right;

    /**
     * @param top    The upper border
     * @param bottom The lower border
     * @param left   The left border
     * @param right  The right border
     */
    public Border(final double top, final double bottom, final double left, final double right) {
        this.top = top;
        this.bottom = bottom;
        this.left = left;
        this.right = right;

    }

    /**
     * @return The upper border
     */
    public double getTop() {
        return this.top;
    }

    /**
     * @return The lower border
     */
    public double getBottom() {
        return this.bottom;
    }

    /**
     * @return The left border
     */
    public double getLeft() {
        return this.left;
    }

    /**
     * @return The right border
     */
    public double getRight() {
        return this.right;
    }

}
