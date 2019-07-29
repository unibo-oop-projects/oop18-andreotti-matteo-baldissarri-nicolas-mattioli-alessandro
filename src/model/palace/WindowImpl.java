package model.palace;

import org.dyn4j.geometry.Vector2;

import model.entities.Position;

/**
 * 
 * Implements the Window.
 *
 */
public class WindowImpl implements Window {

    private StatusOfWindow status = StatusOfWindow.OPEN;

    private Vector2 windowPosition;

    /**
     * 
     * Windows builder.
     * @param p The position of a Window.
     * 
     */
    public WindowImpl(final Vector2 p) {
        this.windowPosition = p;
    }

    private StatusOfWindow nextStatus() {
        return status.equals(StatusOfWindow.OPEN) ? StatusOfWindow.PARTIAL_CLOSE
                : status.equals(StatusOfWindow.PARTIAL_CLOSE) ? StatusOfWindow.CLOSE : StatusOfWindow.OPEN;
    }

    /**
     * 
     * Change the status of a window with its next status.
     * 
     */
    public void changeStatus() {
        this.status = this.nextStatus();
    }

    /**
     * 
     * @return The current status of one window.
     * 
     */
    public StatusOfWindow getStatus() {
        return this.status;
    }


    /**
     * 
     * @return The position of Window.
     * 
     */
    public Vector2 getPosition() {
        return this.windowPosition;
    }
}
