package view;

import java.util.Optional;

import controller.MainController;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

/**
 * 
 * Manages all keyboard inputs.
 *
 */
public class KeyboardInput {

    private KeyCode pressedKey = KeyCode.UNDEFINED;
    private Optional<MainController> controller;

    /**
     * @param mainScene The view main scene.
     */
    public KeyboardInput(final Scene mainScene) {
        mainScene.addEventHandler(KeyEvent.KEY_PRESSED, this::onKeyEvent);
    }

    private void onKeyEvent(final KeyEvent event) {
        if (event.getEventType().equals(KeyEvent.KEY_PRESSED)) {
            pressedKey = event.getCode();
        }
        execution();
    }

    /**
     * getter of pressedKey.
     * 
     * @return pressedKey.
     */
    private KeyCode getPressedKey() {
        return pressedKey;
    }

    /**
     * 
     */
    public void execution() {
        if (getPressedKey().equals(KeyCode.ESCAPE)) {
            controller.get().exit();
        }
        pressedKey = KeyCode.UNDEFINED;
    }

    /**
     * 
     * @param controller The main controller.
     */
    public void setController(final MainController controller) {
        this.controller = Optional.of(controller);
    }
}
