package model.entities;

/**
 * Model the Stuntman.
 */
public interface Character extends Movable {

    /**
     * Allows the stuntman to move.
     * 
     * @param x Where to move horizontally
     * @param y Where to move vertically
     */
    void move(double x, double y);

    /**
     * @throws UnsupportedOperationException {@link Stuntman} cannot move down
     */
    void moveDown();

    /**
     * @return The height of the {@link Stuntman}
     */
    double getHeight();

    /**
     * @return The width of the {@link Stuntman}
     */
    double getWidth();

    /**
     * @return The {@link Stuntman} environment
     */
    Position getPosition();

    /**
     * @return The enemy environment
     */
    Environment getEnvironment();

}
