package view;

import java.awt.Toolkit;
import java.util.Optional;

import controller.MainController;
import controller.MenuController;
import javafx.scene.Scene;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

/**
 * 
 * Implementation of View.
 *
 */
public final class ViewImpl implements View {

    private final Stage stage = new Stage();
    private final Scene scene = new Scene(new Pane());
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
    public void mainMenu(final MenuController controller) {
        new KeyboardInput(scene, this.controller);
        new MainMenuView(controller, scene);
    }

    @Override
    public GameView newGameView() {
        return new GameView(controller, scene);
    }

    @Override
    public void setController(final MainController controller) {
        this.controller = Optional.of(controller);
    }
}
