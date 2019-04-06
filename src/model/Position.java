package model;

/**
 * Define entities position.
 */
public interface Position {

    /**
     * @return The horizontal position
     */
    int getX();

    /**
     * @return The vertical position
     */
    int getY();

    /**
     * Change entity's position.
     * 
     * @param pos The possible new position
     * @return The entity's new position
     */
    Position changePosition(Position pos);

}
