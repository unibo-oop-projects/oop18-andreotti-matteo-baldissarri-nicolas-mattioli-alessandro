package model;

/**
 * Models the environment in which a entity is situated.
 */
public class EntityEnvironment {

    private final EntityPosition position;

    /**
     * @param position The initial position of the entity
     */
    public EntityEnvironment(final EntityPosition position) {
        this.position = position;
    }

    /**
     * @return The entity position
     */
    public Position getPosition() {
        return this.position;
    }
}
