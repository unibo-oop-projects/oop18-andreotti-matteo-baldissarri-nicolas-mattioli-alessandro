package model.entities;

/**
 * Model each entity that can move in the environment.
 */
public interface Movable {

    /**
     * Allows to move forward.
     */
    void moveUp();

    /**
     * Allows to move backwards.
     */
    void moveDown();

    /**
     * Allows to move left.
     */
    void moveLeft();

    /**
     * Allows to move right.
     */
    void moveRight();

}
