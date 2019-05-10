package controller;

import model.entities.Stuntman;
import utils.Direction;

/**
 * Control the entities movement.
 */
public class MovementController implements MovementObserver {

    private final Stuntman stuntman;

    /**
     * Initialize the Stuntman.
     * 
     * @param stuntman The Stuntman
     */
    public MovementController(final Stuntman stuntman) {
        this.stuntman = stuntman;
    }

    /**
     * Move the Stuntman.
     */
    @Override
    public void moveStuntman(final Direction direction) {
        try {
            this.stuntman.getClass()
                    .getMethod("move" + direction.toString().substring(0, 1)
                            + direction.toString().substring(1, direction.toString().length()).toLowerCase())
                    .invoke(this.stuntman);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void moveVase() {
        // TODO Auto-generated method stub

    }

    @Override
    public void moveHawk() {
        // TODO Auto-generated method stub

    }

}
