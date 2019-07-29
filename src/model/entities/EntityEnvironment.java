package model.entities;

import java.util.Optional;

import org.dyn4j.geometry.Vector2;

/**
 * Models the environment in which a entity is situated.
 */
public class EntityEnvironment extends AbstractEnvironment {

    public EntityEnvironment(double height, double width, Optional<Border> borders) {
        super(height, width, borders);
        // TODO Auto-generated constructor stub
    }

    @Override
    public boolean canMove(Vector2 position) {
        // TODO Auto-generated method stub
        return false;
    }
    
}
