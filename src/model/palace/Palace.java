package model.palace;

import java.util.List;

/**
 * 
 * Model the Palace.
 *
 */
public interface Palace {

    /**
     * 
     * @return A random Floor of this Palace.
     * 
     */
    Floor getRandomFloor();

    /**
     * 
     * @return the list of all the floors of this Palace.
     * 
     */
    List<Floor> getFloors();
}
