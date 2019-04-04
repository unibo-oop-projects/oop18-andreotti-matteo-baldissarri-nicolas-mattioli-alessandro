package view;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/**
 * 
 * This Class create the Main Menu View.
 *
 */
public final class MainMenu extends Scene {

    private final List<MenuButton> buttons = new ArrayList<>();
    private final VBox buttonList = new VBox();
    private final ImageView title = new ImageView();
    private static final MainMenu MENU = new MainMenu();

    private static final double TITLESCALEX = 2953;
    private static final double TITLESCALEY = 1661.5;
    private static final double TITLETRANSLATEX = 3.7;
    private static final double TITLETRANSLATEY = 4;

    private MainMenu() {
        super(new StackPane());
        final StackPane layout = new StackPane();

        this.buttons.addAll(Arrays.asList(
                new MenuButton("NEW GAME"), 
                new MenuButton("LEADERBOARD"), 
                new MenuButton("SETTINGS"),
                new MenuButton("CREDITS"),
                new MenuButton("EXIT")));
        this.buttonList.setAlignment(Pos.BOTTOM_LEFT);
        this.buttonList.setTranslateX(ViewImpl.getMainStage().getWidth() / this.buttons.get(0).getButtonDim());
        this.buttonList.setTranslateY(-(ViewImpl.getMainStage().getHeight() / this.buttons.get(0).getButtonDim()));

        this.title.setImage(new Image("menu" +  File.separator + "logo.png"));
        this.title.setScaleX(ViewImpl.getMainStage().getWidth() / TITLESCALEX);
        this.title.setScaleY(ViewImpl.getMainStage().getHeight() / TITLESCALEY);
        this.title.setTranslateX(-(ViewImpl.getMainStage().getWidth() / TITLETRANSLATEX));
        this.title.setTranslateY(-(ViewImpl.getMainStage().getHeight() / TITLETRANSLATEY));

        this.buttons.get(0).setOnAction(e -> {
            // ViewImpl.getMainStage().setScene());
        });
        this.buttons.get(1).setOnAction(e -> {
            // ViewImpl.getMainStage().setScene(new LeaderboardView(mainWindow));
        });
        this.buttons.get(2).setOnAction(e -> {
            // ViewImpl.getMainStage().setScene(SettingsView.getSettingsView());
        });
        this.buttons.get(3).setOnAction(e -> {
            // ViewImpl.getMainStage().setScene(Credits.getCredits());
        });
        this.buttons.get(4).setOnAction(e -> {
            System.exit(0);
        });

        this.buttonList.getChildren().addAll(buttons);
        layout.getChildren().addAll(title, buttonList);
        this.setRoot(layout);
        layout.setId("mainPane");
        this.getStylesheets().add("style" +  File.separator + "style.css");
    }
    /**
     * Singleton getMenu method.
     * @return MENU 
     */
    public static MainMenu getMenu() {
        return MENU;
    }
}
