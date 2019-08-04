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
            this.factory.getStuntman()
                        .getClass()
                        .getMethod("move" + direction.toString().substring(0, 1)
                            + direction.toString().substring(1, direction.toString().length()).toLowerCase())
                        .invoke(this.factory.getStuntman());
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.collision.collideWithClosedWindow(this.factory.getStuntman(), this.factory.getPalace().getFloors());
        this.factory.getVases()
                    .stream()
                    .filter(vase -> vase.isInGame())
                    .forEach(vase -> this.collision.collideWithVase(this.factory.getStuntman(), vase));
        this.factory.getHawks()
                    .stream()
                    .filter(hawk -> hawk.isInGame())
                    .forEach(hawk -> this.collision.collideWithVase(this.factory.getStuntman(), hawk));
    }

    @Override
    public void moveVase() {
        this.factory.getVases()
                    .stream()
                    .filter(vase -> vase.isInGame())
                    .peek(vase -> vase.move())
                    .forEach(vase -> this.collision.collideWithVase(this.factory.getStuntman(), vase));
    }

    @Override
    public void moveHawk() {
        this.factory.getHawks()
                    .stream()
                    .filter(hawk -> hawk.isInGame())
                    .peek(hawk -> hawk.move())
                    .forEach(hawk -> this.collision.collideWithHawk(this.factory.getStuntman(), hawk));
    }

}
