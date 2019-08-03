package controller;

import javafx.animation.AnimationTimer;
import view.View;

/**
 * 
 * Implementation of GameController.
 *
 */
public final class GameControllerImpl implements GameController {

    private static final int NANOSECOND_PER_FRAME = 16000;
    private long lastUpdate = 0;
    private final AnimationTimer animationTimer;
    private final MainController controller;


    /**
     * Constructor.
     * 
     * @param view       View of the game.
     * @param input      Input handler.
     * @param controller The main controller.
     */
    public GameControllerImpl(final View view, final KeyboardInput input, final MainController controller) {
        this.controller = controller;

    }

    @Override
    public void start() {
        animationTimer.start();
    }

    @Override
    public void stop() {
        animationTimer.stop();
    }
}
