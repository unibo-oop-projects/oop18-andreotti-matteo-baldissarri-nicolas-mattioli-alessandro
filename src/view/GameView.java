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

    private long cicleCount = 0;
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
        cicleCount++;
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        hud.drawLife(factoryView.getHeart(), factory.getStuntman().getLife().getValue());
        gc.drawImage(factoryView.getBackground().getSprites().get(0), 0, 0);
        /*
        if (translateY < this.getHeight()) {
                gc.drawImage(factoryView.getBackground().getSprites().get(0), 0, translateY);
        }
        gc.drawImage(factoryView.getBackground().getSprites().get(1), 0, -(this.getHeight() - translateY));
        gc.drawImage(factoryView.getBackground().getSprites().get(1), 0, -(this.getHeight() * 2 - translateY));
        gc.drawImage(factoryView.getBackground().getSprites().get(1), 0, -(this.getHeight() * 3 - translateY));
        if (translateY >= this.getHeight() * 2) {
            translateY = this.getHeight();
        }
        */
        for (int i = 0; i < factory.getPalace().getFloors().size(); i++) {
            for (int j = 0; j < factory.getPalace().getFloors().get(0).getWindows().size(); j++) {
                gc.drawImage(
                        factoryView.getWindow().getSprites()
                                .get(Arrays.asList(StatusOfWindow.values()).indexOf(
                                        factory.getPalace().getFloors().get(i).getWindows().get(j).getStatus())),
                        factory.getPalace().getFloors().get(i).getWindows().get(j).getPosition().getX()
                                - (factoryView.getWindow().getDimension().getWidth() / 2),
                        factory.getPalace().getFloors().get(i).getWindows().get(j).getPosition().getY()
                                - (factoryView.getWindow().getDimension().getHeight() / 2));
            }
        }
        gc.drawImage(factoryView.getStuntman().getSprites().get(0),
                factory.getStuntman().getPosition().getX() - (factoryView.getStuntman().getDimension().getWidth() / 2),
                this.getHeight() - factoryView.getStuntman().getDimension().getHeight());

        factory.getHawks().forEach(hawk -> {
            if (hawk.isInGame()) {
                final int index = factory.getHawks().indexOf(hawk);
                gc.drawImage(factoryView.getHawk().getSprites().get(factoryView.getHawk().getSpriteCounter()),
                        factory.getHawks().get(index).getPosition().getX()
                                - (factory.getHawks().get(index).getWidth() / 2),
                        factory.getHawks().get(index).getPosition().getY()
                                - (factory.getHawks().get(index).getHeight() / 2));
            }
        });
        if(cicleCount%10 == 0) {
            factoryView.getHawk().incSpriteCounter();
        }

        if (factory.getVases().get(0).isInGame()) {
            gc.drawImage(factoryView.getVase().getSprites().get(0),
                    factory.getVases().get(0).getPosition().getX() - (factory.getVases().get(0).getWidth() / 2),
                    factory.getVases().get(0).getPosition().getY() - (factory.getVases().get(0).getHeight() / 2));
        }
        if (factory.getVases().get(1).isInGame()) {
            gc.drawImage(factoryView.getVase().getSprites().get(1),
                    factory.getVases().get(1).getPosition().getX() - (factory.getVases().get(1).getWidth() / 2),
                    factory.getVases().get(1).getPosition().getY() - (factory.getVases().get(1).getHeight() / 2));
        }
        /*
        if ((int) (this.getHeight() - factoryView.getWindow().getDimension().getHeight()
                - translateEntityY) != (int) factory.getStuntman().getPosition().getY()) {
            translateY += factoryView.getWindow().getDimension().getHeight() / 120;
            translateEntityY += factoryView.getWindow().getDimension().getHeight() / 120;
        } */
    }
}
