package view;

import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import controller.MenuController;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/**
 * 
 * Class to create the Main Menu View.
 *
 */
public class MainMenu extends StackPane {

    private static final double BUTTON_DIM = 10;

    private final List<MenuButton> buttons = new ArrayList<>();
    private final VBox buttonList = new VBox();
    private final MenuTitle title = new MenuTitle(3.7, 4);

    /**
     * 
     * @param controller
     *          Main Controller of the application.
     * @param scene
     *          Main Scene
     */
    public MainMenu(final MenuController controller, final Scene scene) {
        super();
        this.setWidth(Toolkit.getDefaultToolkit().getScreenSize().getWidth());
        this.setHeight(Toolkit.getDefaultToolkit().getScreenSize().getHeight());
        this.setCursor(Cursor.CROSSHAIR);
        this.buttonList.setAlignment(Pos.BOTTOM_LEFT);
        this.buttonList.setTranslateX(this.getWidth() / BUTTON_DIM);
        this.buttonList.setTranslateY(-(this.getHeight() / BUTTON_DIM));
        this.buttons.addAll(Arrays.asList(
                new MenuButton("NEW GAME"), 
                new MenuButton("LEADERBOARD"), 
                new MenuButton("OPTIONS"),
                new MenuButton("CREDITS"),
                new MenuButton("EXIT")));

        this.buttons.get(0).setOnAction(e -> {
            controller.goToNewGame();
        });
        this.buttons.get(1).setOnAction(e -> {
            controller.goToLeaderboards();
        });
        this.buttons.get(2).setOnAction(e -> {
            controller.goToOptions();
        });
        this.buttons.get(3).setOnAction(e -> {
            controller.goToCredits();
        });
        this.buttons.get(4).setOnAction(e -> {
            controller.quit();
        });

        this.buttonList.getChildren().addAll(buttons);
        this.getChildren().addAll(title, buttonList);
        this.setId("mainPane");
        this.getStylesheets().add("style.css");
        scene.setRoot(this);
    }
}
