package utils;

/**
 * Utility class for pairs of elements.
 * 
 * @param <X> The first element
 * @param <Y> The second element
 */
public class Pair<X, Y> {

    private final X x;
    private final Y y;

    /**
     * @param x The first element
     * @param y The second element
     */
    public Pair(final X x, final Y y) {
        this.x = x;
        this.y = y;
    }

    /**
     * @return The first element
     */
    public X getX() {
        return x;
    }

    /**
     * @return The second element
     */
    public Y getY() {
        return y;
    }

}
