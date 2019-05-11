package view;

import controller.MainController;
import controller.MenuController;


/**
 * 
 * Interface of the Application view.
 *
 */
public interface View {

    /**
     * 
     * @param controller
     *          controller for menus
     */
    void mainMenu(MenuController controller);

    /**
     * 
     * @return
     *          game view root.
     */
    GameView newGameView();

    /**
     * 
     * @param controller main
     */
    void setController(MainController controller);
}
