package view;

import java.awt.Toolkit;
import java.util.Optional;

import controller.MainController;
import javafx.scene.Scene;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * 
 * Implementation of View.
 *
 */
public final class ViewImpl implements View {

    private final Stage stage = new Stage();
    private final Scene scene = new Scene(new Pane());
    private final KeyboardInput input = new KeyboardInput(scene);
    private Optional<MainController> controller = Optional.empty();


    /**
     * ViewImpl builder.
     * 
     */
    public ViewImpl() {
        this.stage.setTitle("CRAZY CLIMBER");
        this.stage.setWidth(Toolkit.getDefaultToolkit().getScreenSize().getWidth());
        this.stage.setHeight(Toolkit.getDefaultToolkit().getScreenSize().getHeight());
        this.stage.setFullScreenExitKeyCombination(KeyCombination.NO_MATCH);
        this.stage.setScene(scene);
        this.stage.setFullScreen(true);
        stage.show();
    }

    @Override
    public Scene getScene() {
        return this.scene;
    }

    @Override
    public void setMenu(final StackPane root) {
        scene.setRoot(root);
    }

    @Override
    public void setController(final MainController controller) {
        input.setController(controller);
        this.controller = Optional.of(controller);
    }
}
