package view;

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
     * @param name Button's content
     */
    public MenuButton(final String name) {
        super();
        this.setText(name);
        this.setId("menu-buttons");
        this.setMaxWidth(ViewImpl.getMainStage().getWidth() / 4);
        this.setMaxHeight(ViewImpl.getMainStage().getHeight() / 4);
        this.setStyle(String.format("-fx-font-size: %dpx;", (int) ((ViewImpl.getMainStage().getWidth() * FONT_SIZE))));
    }
}
