package controller;

import java.util.List;

import model.bonus.LifeBonus;
import model.bonus.ScoreBonus;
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
     * 
     * @param palace The palace on which to change the state of the windows
     * 
     */
    void switchPalaceStatus(Palace palace);

    /**
     * Spawn a Hawk that crosses the map.
     * 
     * @param hawks The list of Hawk.
     */
    void spawnHawk(List<Enemy> hawks);

    /**
     * Spawn a Jar that crosses the map.
     * 
     * @param palace The palace on witch spawn the vase.
     * @param vases  The list of Vase.
     */
    void spawnVase(Palace palace, List<Enemy> vases);

    /**
     * Spawn a LifeBonus at a random point on the map.
     * 
     * @param lifeBonus The list of LifeBonus.
     */
    void spawnLifeBonus(List<LifeBonus> lifeBonus);

    /**
     * Update a LifeBonus previously spawned.
     * 
     * @param lifeBonus The list of LifeBonus.
     */
    void updateLifeBonus(List<LifeBonus> lifeBonus);

    /**
     * Spawn a ScoreBonus at a random point on the map.
     * 
     * @param scoreBonus The list of ScoreBonus.
     */
    void spawnScoreBonus(List<ScoreBonus> scoreBonus);

    /**
     * Update a ScoreBonus previously spawned.
     * 
     * @param scoreBonus The list of ScoreBonus.
     */
    void updateScoreBonus(List<ScoreBonus> scoreBonus);
}
