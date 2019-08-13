package view;

import java.awt.Toolkit;

import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;

/**
 * 
 * This Class create the game over view.
 *
 */
public class GameOverView extends StackPane {

    private static final double INPUT_WIDTH = Toolkit.getDefaultToolkit().getScreenSize().getWidth() / 3;
    private static final double FONT_SIZE = Toolkit.getDefaultToolkit().getScreenSize().getWidth() * 0.025;
    private TextField inNIckname = new TextField();

    /**
     * 
     * @param view The main view.
     */
    public GameOverView(final View view) {
        super();
        inNIckname.setTranslateX(Toolkit.getDefaultToolkit().getScreenSize().getWidth() / 100);
        inNIckname.setTranslateY(Toolkit.getDefaultToolkit().getScreenSize().getHeight() / 3);
        inNIckname.setStyle(String.format("-fx-font-size: %dpx;", (int) ((FONT_SIZE))));
        inNIckname.setMaxWidth(INPUT_WIDTH);
        inNIckname.setPromptText("Enter Your NickName");
        inNIckname.setFocusTraversable(false);

        view.getScene().setRoot(this);
        this.setId("gameOver");
        this.getChildren().add(inNIckname);
        this.getStylesheets().add("style.css");
    }
}
