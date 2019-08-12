package model.entities;

import model.property.Life;
import model.property.Property;
import utils.Counter;
import utils.CounterFloor;
import utils.Pair;

/**
 * The Climber.
 */
public final class Stuntman extends AbstractEntity implements Character {

    private static final double RATIO = 0.63;
    private final Pair<Double, Double> stuntmanshift;
    private final Property life;
    private boolean climbing;
    private final Counter scaledFloors;

    /**
     * Defines the stuntman based on the game map.
     * 
     * @param initPos    The initial position of the stuntman
     * @param shift      The displacement size of the stuntman
     * @param environmet The stuntman's environment
     */
    public Stuntman(final Position initPos, final Pair<Double, Double> shift, final Environment environmet) {
        super(environmet);
        this.stuntmanshift = shift;
        this.life = new Life();
        this.climbing = false;
        this.scaledFloors = new CounterFloor();
    }

    @Override
    public void setClimbing(final boolean climbing) {
        this.climbing = climbing;
    }

    @Override
    public void moveUp() {
        this.move(0, 0);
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
    private void move(final double x, final double y) {
        this.getEnvironment().move(x, y);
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
    public boolean isClimbing() {
        return this.climbing;
    }

    @Override
    public Counter getCounterFloors() {
        return this.scaledFloors;
    }

}
