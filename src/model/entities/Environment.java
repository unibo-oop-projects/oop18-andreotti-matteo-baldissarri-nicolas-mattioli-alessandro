package model.entities;

import java.util.Optional;

import org.dyn4j.geometry.Vector2;

/**
 * Models the game environment and the logical representation of the entities.
 */
public interface Environment {
    /**
     * @param position The position to compare
     * @return If the position is within the boundaries
     */
    boolean canMove(Vector2 position);

    /**
     * Move the entity in a new position.
     * 
     * @param x The horizontal displacement
     * @param y The vertical displacement
     */
    void move(double x, double y);

    /**
     * @return The entity position
     */
    Vector2 getPosition();

    /**
     * @return The boundaries of the entity's environment
     */
    Optional<Border> getBorders();

}
