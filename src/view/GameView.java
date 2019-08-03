package view;

import java.awt.Toolkit;
import java.util.Arrays;

import controller.EntityFactory;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import model.palace.Window.StatusOfWindow;

/**
 * 
 * @author mannaro
 *
 */
public class GameView extends Pane {

    private double translateY = 0;
    private double translateEntityY = 0;
    private final ElementsViewFactory factoryView = new ElementsViewFactory();
    private final Canvas canvas = new Canvas(Toolkit.getDefaultToolkit().getScreenSize().getWidth(),
            Toolkit.getDefaultToolkit().getScreenSize().getHeight());
    private final Hud hud = new Hud(canvas.getWidth(), canvas.getHeight());
    private final GraphicsContext gc = canvas.getGraphicsContext2D();

    /**
     * 
     * @param stage main scene of the game.
     */
    public GameView(final Stage stage) {
        super();
        this.setWidth(stage.getWidth());
        this.setHeight(stage.getHeight());
        this.getChildren().add(canvas);
        this.getChildren().add(hud);
        this.getStylesheets().add("style.css");
        stage.getScene().setRoot(this);
    }

    /**
     * 
     * @param factory all entities.
     */
    public void update(final EntityFactory factory) {
    }
}
