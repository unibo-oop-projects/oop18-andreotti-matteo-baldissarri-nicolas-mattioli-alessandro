package controller;

import java.util.List;

import model.enemy.Enemy;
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
     * @param hawks The list of Hawk.
     */
    void spawnHawk(List<Enemy> hawks);

    /**
     * Spawn a Jar that crosses the map.
     * @param palace The palace on witch spawn the vase.
     * @param vases The list of Vase.
     */
    void spawnVase(Palace palace, List<Enemy> vases);

    /**
     * Spawn a Bonus at a random point on the map.
     */
    void spawnBonus();

    /**
     * Hide a Bonus previously spawned.
     */
    void hideBonus();

}
