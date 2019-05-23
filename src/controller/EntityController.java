package controller;

import model.palace.Palace;

/**
 * 
 * Interface to control the main functions of entities.
 *
 */

public interface EntityController {

    /**
     * 
     * Change the status of all windows in the palace.
     * @param palace The palace on which to change the state of the windows 
     * 
     */
    void switchPalaceStatus(Palace palace);

    /**
     * Spawn a Hawk that crosses the map.
     */
    void spawnHawk();

    /**
     * Spawn a Jar that crosses the map.
     */
    void spawnJar();

    /**
     * Spawn a Bonus at a random point on the map.
     */
    void spawnBonus();

    /**
     * Hide a Bonus previously spawned.
     */
    void hideBonus();

}
