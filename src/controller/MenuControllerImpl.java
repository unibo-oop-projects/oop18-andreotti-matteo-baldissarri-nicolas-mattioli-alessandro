package controller;

import view.AudioPlayer;
import view.MainMenuView;
import view.View;

/**
 * 
 * Implementation of Menu Controller.
 *
 */
public final class MenuControllerImpl implements MenuController {

    private final MainController controller;
    private final View view;
    private final AudioPlayer player;

    /**
     * 
     * @param controller the main controller.
     * @param view       the application view.
     * @param player     the application audio.
     */
    public MenuControllerImpl(final View view, final MainController controller, final AudioPlayer player) {
        this.controller = controller;
        this.view = view;
        this.player = player;
        goToMainMenu();
    }

    @Override
    public void goToMainMenu() {
        view.setMenu(new MainMenuView(this, view.getScene()));
    }

    @Override
    public void goToNewGame() {
        controller.newGame();

    }

    @Override
    public void goToLeaderboards() {
        // TODO Auto-generated method stub

    }

    @Override
    public void goToOptions() {
        // TODO Auto-generated method stub

    }

    @Override
    public void goToCredits() {
        // TODO Auto-generated method stub

    }

    @Override
    public void sfxVolumeChanger(final double volume) {
        player.setSfxVol(volume);
    }

    @Override
    public void musicVolumeChanger(final double volume) {
        player.setMusicVol(volume);
    }

    @Override
    public void quit() {
        controller.exit();

    }

}
