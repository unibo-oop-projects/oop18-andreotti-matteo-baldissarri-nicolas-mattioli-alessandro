package model.entities;

import model.property.Life;
import model.property.Property;
import utils.ComputeBorders;
import utils.Pair;

/**
 * The Climber.
 */
public class Stuntman implements Character {

    private static final double RATIO = 0.63;
    private final EntityEnvironment environment;
    private final Pair<Double, Double> stuntmanshift;
    private final Property life;

    /**
     * Defines the stuntman based on the game map.
     * 
     * @param initPos The initial position of the stuntman
     * @param shift   The displacement size of the stuntman
     */
    public Stuntman(final EntityPosition initPos, final Pair<Double, Double> shift) {
        this.stuntmanshift = new Pair<Double, Double>(shift.getX(), shift.getY());
        this.environment = new EntityEnvironment(initPos, ComputeBorders.computeStuntmanBorder(initPos, shift));
        this.life = new Life();
    }

    /**
     * Allows to move forward.
     */
    @Override
    public void moveUp() {
        this.move(0, -this.stuntmanshift.getY());
    }

    /**
     * Allows to move left.
     */
    @Override
    public void moveLeft() {
        this.move(-this.stuntmanshift.getX(), 0);
    }

    /**
     * Allows to move right.
     */
    @Override
    public void moveRight() {
        this.move(this.stuntmanshift.getX(), 0);
    }

    /**
     * Allows the stuntman to move.
     * 
     * @param x Where to move horizontally
     * @param y Where to move vertically
     */
    @Override
    public void move(final double x, final double y) {
        this.environment.move(x, y);
    }

    /**
     * @throws UnsupportedOperationException {@link Stuntman} cannot move down
     */
    @Override
    public void moveDown() {
        throw new UnsupportedOperationException();
    }

    /**
     * @return The height of the Stuntman
     */
    @Override
    public double getHeight() {
        return this.stuntmanshift.getY() * 2;
    }

    /**
     * @return The width of the Stuntman
     */
    @Override
    public double getWidth() {
        return this.stuntmanshift.getX() * RATIO;
    }

    /**
     * @return The Stuntman's life
     */
    public Property getLife() {
        return this.life;
    }

    /**
     * @return The Stuntman environment
     */
    @Override
    public Position getPosition() {
        return this.environment.getPosition();
    }

}
