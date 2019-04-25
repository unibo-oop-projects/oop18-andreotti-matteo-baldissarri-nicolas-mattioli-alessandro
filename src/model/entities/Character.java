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
    void move(int x, int y);

    /**
     * @throws Stuntman cannot move down
     */
    void moveDown();

    /**
     * @return The height of the Stuntman
     */
    double getHeight();

    /**
     * @return The width of the Stuntman
     */
    double getWidth();

}
