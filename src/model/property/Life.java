package model.property;

/**
 * Models the property Life of the Stuntman.
 */
public class Life extends AbstractProperty {

    private static final int MAX_VALUE = 3;

    /**
     * Initializes the life's value, which is initially at its maximum.
     */
    public Life() {
        super(MAX_VALUE);
    }

    /**
     * If the property is at its maximum.
     */
    @Override
    public boolean isMaximum() {
        return this.getValue() == MAX_VALUE;
    }

}
