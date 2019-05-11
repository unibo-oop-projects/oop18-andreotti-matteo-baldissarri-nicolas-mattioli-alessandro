package controller;

import view.View;
import view.ViewImpl;

/**
 * 
 * Implementation of MainController.
 *
 */
public final class MainControllerImpl implements MainController {

    private final View view = new ViewImpl();


    /**
     * 
     */
    public MainControllerImpl() {
        view.setController(this);
        menu();
    }

    @Override
    public void menu() {
        new MenuControllerImpl(view, this);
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
