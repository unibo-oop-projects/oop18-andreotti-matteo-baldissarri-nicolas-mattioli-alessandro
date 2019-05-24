package model.enemy;

import model.entities.Position;
import utils.Pair;

/**
 * 
 * Abstract Enemy class.
 *
 */
public abstract class AbstractEnemy implements Enemy {

    /**
     * 
     * The position of Enemy.
     * 
     */
    private Position position;

    private final Pair<Double, Double> size;

    /**
     * 
     * @param position The position of enemy.
     * 
     */
    public AbstractEnemy(final Position position) {
        this.position = position;
        this.size = null;
    }

    /**
     * 
     * @param position The position of enemy.
     * @param size The size of Enemy.
     * 
     */
    public AbstractEnemy(final Position position, final Pair<Double, Double> size) {
        this.position = position;
        this.size = size;
    }

    /**
     * 
     * @return The Position of Enemy.
     * 
     */
    public Position getPosition() {
        return this.position;
    }

    /**
     * 
     * @return The size of Enemy.
     */
    public Pair<Double, Double> getSize() {
        return this.size;
    }

}
