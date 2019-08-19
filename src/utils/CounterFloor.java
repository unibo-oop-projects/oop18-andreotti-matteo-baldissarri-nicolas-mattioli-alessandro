package utils;

/**
 * Counts the stuntman's climbed plans.
 */
public final class CounterFloor implements Counter {

    private int scaledFloors = 0;

    /**
     * @return The stuntman's climbed plans
     */
    @Override
    public int getValue() {
        return this.scaledFloors;
    }

    /**
     * The stuntman has climbed another floor.
     */
    @Override
    public void increment() {
        this.scaledFloors++;
    }

}
