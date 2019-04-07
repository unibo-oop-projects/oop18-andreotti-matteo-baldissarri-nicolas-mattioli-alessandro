package model;

/**
 * The Climber.
 */
public class Stuntman implements Character {

    private static final double RATIO = 0.1;
    private final double height;
    private final double width;
    private final EntityEnvironment environment;

    /**
     * Defines the stuntman based on the game map.
     * 
     * @param vertical   The vertical resolution of the game map
     * @param horizontal The horizontal resolution f the gama map
     */
    public Stuntman(final int vertical, final int horizontal) {
        this.height = vertical * RATIO;
        this.width = horizontal * RATIO;
        this.environment = new EntityEnvironment(new EntityPosition(0, 0));
    }

    @Override
    public void moveUp() {
        // TODO Auto-generated method stub

    }

    @Override
    public void moveLeft() {
        // TODO Auto-generated method stub

    }

    @Override
    public void moveRight() {
        // TODO Auto-generated method stub

    }

    @Override
    public void move(final int x, final int y) {
        // TODO Auto-generated method stub

    }

    @Override
    public void moveDown() {
        // TODO Auto-generated method stub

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
