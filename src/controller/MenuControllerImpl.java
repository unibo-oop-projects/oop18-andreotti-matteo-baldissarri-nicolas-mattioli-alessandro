package controller;

import view.View;

/**
 * 
 * Implementation of Menu Controller.
 *
 */
public final class MenuControllerImpl implements MenuController {

    private final MainController controller;
    private final View view;

    /**
     * 
     * @param controller MainController.
     * @param view MainView.
     */
    public MenuControllerImpl(final View view, final MainController controller) {
        this.controller = controller;
        this.view = view;
        goToMainMenu();
    }

    @Override
    public void goToMainMenu() {
        view.mainMenu(this);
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
    public void quit() {
       controller.exit();

    }

}
