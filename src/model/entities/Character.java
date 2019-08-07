package model.entities;

/**
 * Model the Stuntman.
 */
public interface Character extends Entity {

    /**
     * @throws UnsupportedOperationException {@link Stuntman} cannot move down
     */
    void moveDown();

}
