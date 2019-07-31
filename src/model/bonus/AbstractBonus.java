package model.bonus;

import model.entities.EntityPosition;
import model.entities.Position;
import utils.Pair;

/**
 * 
 * Abstract Bonus class.
 *
 */
public abstract class AbstractBonus {

    /**
     * 
     * The dimension of bonus image.
     * 
     */
    private final Pair<Double, Double> size;

    /**
     * 
     * The position of bonus.
     * 
     */
    private Position position;

    /**
     * 
     * @param size The size of Bonus.
     * 
     */
    public AbstractBonus(final Pair<Double, Double> size) {
        this.size = size;
        this.position = null;
    }

    /**
     * 
     * @return The Position of Bonus.
     * 
     */
    public Position getPosition() {
        return this.position;
    }

    /**
     * 
     * Set the new bonus position.
     * @param position The new Bonus Position.
     * 
     */
    public void setPosition(final EntityPosition position) {
        this.position = position;
    }

    /**
     * 
     * @return The size of Bonus.
     */
    public Pair<Double, Double> getSize() {
        return this.size;
    }
}
