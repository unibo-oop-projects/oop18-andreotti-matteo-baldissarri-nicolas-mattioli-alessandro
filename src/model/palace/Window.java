package model.palace;

import model.entities.Position;

/**
 * 
 * Model a Window of a Floor.
 *
 */
public interface Window {

    /**
     * 
     * Explain the status of a Window.
     *
     */
    enum StatusOfWindow {
        CLOSE, PARTIAL_CLOSE, OPEN
    }

    /**
     * 
     * @return The current status of one window.
     * 
     */
    StatusOfWindow getStatus();

    /**
     * 
     * Change the status of a window with its next status.
     * 
     */
    void changeStatus();

    /**
     * 
     * @param p The new position.
     * 
     */
    void changePosition(Position p);

    /**
     * 
     * @return The position of Window.
     * 
     */
    Position getPosition();
}
