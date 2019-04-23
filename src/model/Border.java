package model;

/**
 * Models the movement boundary of an entity.
 */
public class Border {

    private final int top;
    private final int bottom;
    private final int left;
    private final int right;

    /**
     * @param top    The upper border
     * @param bottom The lower border
     * @param left   The left border
     * @param right  The right border
     */
    public Border(final int top, final int bottom, final int left, final int right) {
        this.top = top;
        this.bottom = bottom;
        this.left = left;
        this.right = right;

    }

    /**
     * @return The upper border
     */
    public int getTop() {
        return this.top;
    }

    /**
     * @return The lower border
     */
    public int getBottom() {
        return this.bottom;
    }

    /**
     * @return The left border
     */
    public int getLeft() {
        return this.left;
    }

    /**
     * @return The right border
     */
    public int getRight() {
        return this.right;
    }

}
