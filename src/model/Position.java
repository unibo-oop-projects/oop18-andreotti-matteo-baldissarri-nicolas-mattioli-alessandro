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
     * @param pos The new position
     * @return The entity's new position
     */
    Position changePosition(Position pos);

    /**
     * Change entity's position.
     * 
     * @param x The new horizontal position
     * @param y The new vertical position
     * @return The entity's new position
     */
    Position changePosition(int x, int y);

}
