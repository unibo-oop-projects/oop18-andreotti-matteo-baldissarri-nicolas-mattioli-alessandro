package model.palace;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import model.entities.Position;

/**
 * 
 * Implements the Palace.
 *
 */
public class PalaceImpl implements Palace {

    private static final int VISIBLE_FLOORS = 11;

    private List<Floor> floors;

    /**
     * 
     * Palace builder.
     * @param p List contains the Position of all Windows.
     * 
     */
    public PalaceImpl(final List<List<Position>> p) {
        this.floors = Stream.generate(() -> new FloorImpl(p.remove(0)))
                            .limit(VISIBLE_FLOORS)
                            .collect(Collectors.toList());
    }

    /**
     * 
     * @return A random Floor of this Palace.
     * 
     */
    public Floor getRandomFloor() {
        return this.floors.get(new Random().nextInt(VISIBLE_FLOORS));
    }

    /**
     * 
     * @return the list of all the floors of this Palace.
     * 
     */
    public List<Floor> getFloors() {
        return this.floors;
    }
}
