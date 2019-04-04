package view;

import controller.MainController;
import javafx.geometry.Rectangle2D;
import javafx.scene.input.KeyCombination;
import javafx.stage.Screen;
import javafx.stage.Stage;

/**
 * 
 * Implementation of View.
 *
 */
public class ViewImpl implements View {

    private final Rectangle2D primaryScreenBounds = Screen.getPrimary().getVisualBounds();
    private static final Stage MAINSTAGE = new Stage();
    private MainController controller;

    /**
     * ViewImpl builder.
     */
    public ViewImpl() {
        MAINSTAGE.setTitle("CRAZY CLIMBER");
        MAINSTAGE.setWidth(primaryScreenBounds.getWidth());
        MAINSTAGE.setHeight(primaryScreenBounds.getHeight());
        MAINSTAGE.setFullScreen(true);
        MAINSTAGE.setFullScreenExitKeyCombination(KeyCombination.NO_MATCH);

        MAINSTAGE.setScene(MainMenu.getMenu());
        MAINSTAGE.show();
    }

    /**
     * 
     * @return main stage
     */
    public static Stage getMainStage() {
        return MAINSTAGE;
    }
}
