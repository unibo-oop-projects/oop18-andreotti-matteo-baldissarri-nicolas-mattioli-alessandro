package controller;

import utils.Direction;

/**
 * Control the entities movement.
 */
public interface MovementObserver {

    /**
     * Move the Stuntman.
     * 
     * @param direction The direction in which he moves
     */
    void moveStuntman(Direction direction);

    /**
     * Move the vase.
     * 
     * @param index Which vase must move
     */
    void moveVase(int index);

    /**
     * Move the hawk.
     * 
     * @param index Which hawk must move
     */
    void moveHawk(int index);

}
