package controller;

import java.util.Optional;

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
        GameState.getGameState().setState(StateList.MENU);
        new MenuControllerImpl(view, this, player);
    }

    @Override
    public void newGame() {
        player.playMusic(Sound.GAMETRACK.getPath());
        GameState.getGameState().setState(StateList.INGAME);
    }

    @Override
    public void pause() {
        player.pauseMusic();
        GameState.getGameState().setState(StateList.PAUSE);
    }

    @Override
    public void continueGame() {
        player.resumeMusic();
        GameState.getGameState().setState(StateList.INGAME);
    }

    @Override
    public void gameOver() {
        GameState.getGameState().setState(StateList.GAMEOVER);
    }

    @Override
    public void exit() {
        System.exit(0);
    }
}
