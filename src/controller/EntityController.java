package controller;

/**
 * 
 * Interface to control the main functions of the application.
 *
 */

public interface EntityController {
    
    /**
     * Change the status of all windows in the palace.
     */
    void switchPalaceStatus();
    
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
