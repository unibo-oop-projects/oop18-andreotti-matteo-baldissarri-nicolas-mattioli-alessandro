package view;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import view.elements.HeartView;

/**
 * 
 * @author mannaro
 *
 */
public class Hud extends Canvas {

    private final GraphicsContext gc = this.getGraphicsContext2D();

    /**
     * 
     * @param width  Horizontal dimension of the frame.
     * @param height Vertical dimension of the frame.
     */
    public Hud(final double width, final double height) {
        super(width, height);
    }

    /**
     * 
     * @param actualLife The number of remaining lifes.
     * @param heart The representation of life.
     */
    public void drawLife(final HeartView heart, final int actualLife) {
        for (int i = 0; i < actualLife; i++) {
            gc.drawImage(heart.getSprites().get(0), heart.getDimension().getWidth() * i, 0);
        }
    }
    
    /**
     * Method to clear lifes and score
     */
    public void clearHUD() {
        gc.clearRect(0, 0, this.getWidth(), this.getHeight());
    }
}
