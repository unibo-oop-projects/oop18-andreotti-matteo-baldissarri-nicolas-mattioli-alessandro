package view;

import java.awt.Toolkit;

import javafx.scene.layout.VBox;

/**
 * 
 * Redefine class VBox.
 *
 */
public class MenuBox extends VBox {

    private static final double TRANSLATEX = Toolkit.getDefaultToolkit().getScreenSize().getWidth() / 10;
    private static final double TRANSLATEY = Toolkit.getDefaultToolkit().getScreenSize().getWidth() / 3.8;

    /**
     * constructor.
     */
    public MenuBox() {
        super();
        setTranslateX(TRANSLATEX);
        setTranslateY(TRANSLATEY);
    }

}
