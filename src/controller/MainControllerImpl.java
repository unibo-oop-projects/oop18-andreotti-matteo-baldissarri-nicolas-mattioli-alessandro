package controller;

import view.AudioPlayer;
import view.Sound;
import view.View;
import view.ViewImpl;

/**
 * 
 * Implementation of MainController.
 *
 */
public final class MainControllerImpl implements MainController {

    private final View view = new ViewImpl();
    private final AudioPlayer player = new AudioPlayer();

    /**
     * Constructor.
     */
    public MainControllerImpl() {
        new KeyboardInput(view.getScene(), this);
        view.setController(this);
        menu();
    }

    @Override
    public void menu() {
        player.playMusic(Sound.MENUTRACK.getPath());
        new MenuControllerImpl(view, this, player);
    }

    @Override
    public void newGame() {
    }

    @Override
    public void pause() {
    }

    @Override
    public void continueGame() {

    }

    @Override
    public void gameOver() {
    }

    @Override
    public void exit() {
        System.exit(0);
    }
}
