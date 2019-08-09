package model.entities;

import model.property.Property;

/**
 * Model the Stuntman.
 */
public interface Character extends Entity {

    /**
     * @throws UnsupportedOperationException {@link Stuntman} cannot move down
     */
    void moveDown();

    /**
     * @return The life of the character
     */
    Property getLife();

}
