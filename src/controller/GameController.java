package controller;

/**
 * 
 * Interface to control InGame threads.
 *
 */
public interface GameController {

    /**
     * Method to start/resume game.
     */
    void start();

    /**
     * method to stop/pause game.
     */
    void stop();
}
