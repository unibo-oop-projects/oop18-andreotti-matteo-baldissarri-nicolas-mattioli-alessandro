package controller;

import java.util.List;

import model.enemy.Enemy;
import model.entities.Stuntman;
import model.palace.Floor;

/**
 * Manages the collisions.
 */
public interface CollisionObserver {

    /**
     * Check if the stuntman is over a closed window.
     * 
     * @param stuntman The Stuntman
     * @param floors   The floors list of the Palace
     */
    void collideWithClosedWindow(Stuntman stuntman, List<Floor> floors);

    /**
     * Check if the stuntman collides with a vase.
     * 
     * @param stuntman The Stuntman
     * @param enemy     The enemy with which detect the collision
     */
    void collideWithEnemy(Stuntman stuntman, Enemy enemy);

//    /**
//     * Check if the stuntman collied with a hawk.
//     * 
//     * @param stuntman The Stuntman
//     * @param hawk     The hawk with which detect the collision
//     */
//    void collideWithHawk(Stuntman stuntman, Enemy hawk);

}
