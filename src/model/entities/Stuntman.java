package model.entities;

import java.util.Optional;

import model.property.Life;
import model.property.Property;
import utils.ComputeBorders;
import utils.Pair;

/**
 * The Climber.
 */
public final class Stuntman implements Character {

    private static final double RATIO = 0.63;
    private final StuntmanEnvironment environment;
    private final Pair<Double, Double> stuntmanshift;
    private final Property life;

    /**
     * Defines the stuntman based on the game map.
     * 
     * @param initPos The initial position of the stuntman
     * @param shift   The displacement size of the stuntman
     */
    public Stuntman(final Position initPos, final Pair<Double, Double> shift) {
        this.stuntmanshift = new Pair<Double, Double>(shift.getX(), shift.getY());
        this.environment = new StuntmanEnvironment(initPos, this.getHeight(), this.getWidth(),
                Optional.of(ComputeBorders.computeStuntmanBorder(initPos, shift)));
        this.life = new Life();
    }

    @Override
    public void moveUp() {
        this.move(0, -this.stuntmanshift.getY());
    }

    @Override
    public void moveLeft() {
        this.move(-this.stuntmanshift.getX(), 0);
    }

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

    @Override
    public double getHeight() {
        return this.stuntmanshift.getY() * 2;
    }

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

    @Override
    public Position getPosition() {
        return this.environment.getPosition();
    }

    @Override
    public Environment getEnvironment() {
        return this.environment;
    }

}
