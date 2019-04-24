package model;

/**
 * The Climber.
 */
public class Stuntman implements Character {

    private static final double RATIO = 0.1;
    private final double height;
    private final double width;
    private final EntityEnvironment environment = null;

    /**
     * Defines the stuntman based on the game map.
     * 
     * @param vertical   The vertical resolution of the game map
     * @param horizontal The horizontal resolution f the gama map
     */
    public Stuntman(final int vertical, final int horizontal) {
        this.height = vertical * RATIO;
        this.width = horizontal * RATIO;
    }

    /**
     * Allows to move forward.
     */
    @Override
    public void moveUp() {
        this.move(0, this.height / 2);
    }

    /**
     * Allows to move left.
     */
    @Override
    public void moveLeft() {
        this.move(-this.width, 0);
    }

    /**
     * Allows to move right.
     */
    @Override
    public void moveRight() {
        this.move(this.width, 0);
    }

    /**
     * Allows the stuntman to move.
     * 
     * @param x Where to move horizontally
     * @param y Where to move vertically
     */
    @Override
    public void move(final double x, final double y) {
        this.environment.move(x, y);
    }

    /**
     * @throws UnsupportedOperationException {@link Stuntman} cannot move down
     */
    @Override
    public void moveDown() {
        throw new UnsupportedOperationException();
    }

    /**
     * @return The height of the Stuntman
     */
    @Override
    public double getHeight() {
        return this.height;
    }

    /**
     * @return The width of the Stuntman
     */
    @Override
    public double getWidth() {
        return this.width;
    }

    /**
     * @return The Stuntman environment
     */
    @Override
    public Position getPosition() {
        return this.environment.getPosition();
    }

}
