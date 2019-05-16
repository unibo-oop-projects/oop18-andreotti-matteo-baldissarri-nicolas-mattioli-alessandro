package model.palace;

import model.entities.Position;

/**
 * 
 * Implements the Window.
 *
 */
public class WindowImpl implements Window {

    private StatusOfWindow status = StatusOfWindow.OPEN;

    private Position windowPosition;

    /**
     * 
     * Windows builder.
     * @param p The position of a Window.
     * 
     */
    public WindowImpl(final Position p) {
        this.windowPosition = p;
    }

    /**
     * 
     * Window builder.
     * 
     */
    public WindowImpl() {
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
     * @param p The new position.
     * 
     */
    public void changePosition(final Position p) {
        this.windowPosition = p;
    }

    /**
     * 
     * @return The position of Window.
     * 
     */
    public Position getPosition() {
        return this.windowPosition;
    }
}
