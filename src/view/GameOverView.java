package view;

import javafx.scene.layout.StackPane;

/**
 * 
 * This Class create the game over view.
 *
 */
public class GameOverView extends StackPane {

    /**
     * 
     * @param view The main view.
     */
    public GameOverView(final View view) {
        super();
        view.getScene().setRoot(this);
    }
}
