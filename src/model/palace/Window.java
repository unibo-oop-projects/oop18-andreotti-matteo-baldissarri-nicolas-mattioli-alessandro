package model.palace;

import org.dyn4j.geometry.Vector2;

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
     * @return The position of Window.
     * 
     */
    Vector2 getPosition();
}
