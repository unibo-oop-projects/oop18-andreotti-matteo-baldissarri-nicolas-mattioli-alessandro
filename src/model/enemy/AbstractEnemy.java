package model.enemy;

import java.util.Optional;

import org.dyn4j.geometry.Vector2;

import model.entities.EntityEnvironment;
import model.entities.Environment;
import utils.Pair;

/**
 * 
 * Abstract Enemy class.
 *
 */
public abstract class AbstractEnemy implements Enemy {

    /**
     * The position of Enemy.
     */
    private final EntityEnvironment environment;

    private final Pair<Double, Double> size;

    /**
     * @param size The size of Enemy.
     */
    public AbstractEnemy(final Pair<Double, Double> size) {
        this.size = size;
        this.environment = new EntityEnvironment(new Vector2(), size.getY(), size.getX(), Optional.empty());
    }

    /**
     * @return The Position of Enemy.
     */
    public Vector2 getPosition() {
        return this.environment.getPosition();
    }

    /**
     * Set the new enemy position.
     * 
     * @param position The new Enemy Position.
     */
    public void setPosition(final Vector2 position) {
        this.environment.move(position.x, position.y);
    }

    /**
     * @return The size of Enemy.
     */
    public Pair<Double, Double> getSize() {
        return this.size;
    }

    /**
     * @return The enemy environment
     */
    @Override
    public Environment getEnvironment() {
        return this.environment;
    }

}
