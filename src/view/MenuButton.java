package view;

import java.awt.Toolkit;

import javafx.scene.control.Button;

/**
 * 
 * Redefine class Button.
 *
 */
public class MenuButton extends Button {

    private static final double FONT_SIZE = 0.025;

    /**
     * 
     * @param text
     *          text of the button
     */
    public MenuButton(final String text) {
        super();
        this.setText(text);
        this.setId("menu-buttons");
        this.setMaxWidth(Toolkit.getDefaultToolkit().getScreenSize().getWidth() / 4);
        this.setMaxHeight(Toolkit.getDefaultToolkit().getScreenSize().getHeight() / 4);
        this.setStyle(String.format("-fx-font-size: %dpx;", (int) ((Toolkit.getDefaultToolkit().getScreenSize().getWidth() * FONT_SIZE))));
    }
}
