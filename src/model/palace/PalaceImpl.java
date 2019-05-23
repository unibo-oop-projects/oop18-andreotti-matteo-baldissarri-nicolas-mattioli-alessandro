package model.palace;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import model.entities.EntityPosition;
import model.entities.Position;

/**
 * 
 * Implements the Palace.
 *
 */
public class PalaceImpl implements Palace {

    private static final int VISIBLE_FLOORS = 12;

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

    /**
     * 
     * Remove the first floor and add a new floor on the top of palace.
     * 
     */
    public void addFloor() {
        List<Position> floorPosition = new ArrayList<>();
        for (Window w : this.floors.get(VISIBLE_FLOORS - 1).getWindows()) {
            floorPosition.add(new EntityPosition(w.getPosition().getX(), w.getPosition().getY()));
        }
        double diffPositionY = this.floors.get(0).getWindows().get(0).getPosition().getY() - this.floors.get(1).getWindows().get(0).getPosition().getY();
        for (int i = 0; i < floorPosition.size(); i++) {
            floorPosition.set(i,
                    new EntityPosition(floorPosition.get(i).getX(), floorPosition.get(i).getY() - diffPositionY));
        }
        this.floors.add(new FloorImpl(floorPosition));
        this.floors.remove(0);
    }
}
