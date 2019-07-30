package controller;

import utils.Direction;

/**
 * Control the entities movement.
 */
public final class MovementController implements MovementObserver {

    private final EntityFactory factory;
    private final CollisionObserver collision;

    /**
     * @param factory   The {@link EntityFactory}
     * @param collision The {@link CollisionObserver}
     */
    public MovementController(final EntityFactory factory, final CollisionObserver collision) {
        this.factory = factory;
        this.collision = collision;
    }

    @Override
    public void moveStuntman(final Direction direction) {
        try {
            this.factory.getStuntman().getClass()
                    .getMethod("move" + direction.toString().substring(0, 1)
                            + direction.toString().substring(1, direction.toString().length()).toLowerCase())
                    .invoke(this.factory.getStuntman());
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.collision.collideWithClosedWindow(this.factory.getStuntman(), this.factory.getPalace().getFloors(),
                this.factory.getPalace().getFloors().get(0).getWindows().get(0).getPosition().getY()
                        - this.factory.getPalace().getFloors().get(1).getWindows().get(0).getPosition().getY());
    }

    @Override
    public void moveVase() {
        this.factory.getVases().forEach(vase -> vase.move());
    }

    @Override
    public void moveHawk() {
        this.factory.getHawks().forEach(hawk -> hawk.move());
    }

}
