package model.enemy;

import java.util.Optional;

import model.entities.EntityEnvironment;
import model.entities.Environment;
import model.entities.Position;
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
        this.environment = new EntityEnvironment(new Position(), size.getY(), size.getX(), Optional.empty());
    }

    /**
     * @return The Position of Enemy.
     */
    public Position getPosition() {
        return this.environment.getPosition();
    }

    /**
     * Set the new enemy position.
     * 
     * @param position The new Enemy Position.
     */
    public void setPosition(final Position position) {
        this.environment.move(position.getX(), position.getY());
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
