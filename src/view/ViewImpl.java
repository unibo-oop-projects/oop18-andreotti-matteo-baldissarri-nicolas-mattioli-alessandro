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
    private final Stage mainStage = new Stage();
    private MainController controller;

    /**
     * ViewImpl builder.
     */
    public ViewImpl() {
        this.mainStage.setTitle("CRAZY CLIMBER");
        this.mainStage.setWidth(primaryScreenBounds.getWidth());
        this.mainStage.setHeight(primaryScreenBounds.getHeight());
        this.mainStage.setFullScreen(true);
        this.mainStage.setFullScreenExitKeyCombination(KeyCombination.NO_MATCH);

        this.mainStage.show();
    }
}
