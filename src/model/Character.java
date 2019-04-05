package model;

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
    int getHeight();

    /**
     * @return The width of the Stuntman
     */
    int getWidth();

}
