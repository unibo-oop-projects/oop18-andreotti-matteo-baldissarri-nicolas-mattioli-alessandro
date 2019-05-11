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
    private final Optional<MainController> controller;

    /**
     * Constructor of KeyboardInput.
     * 
     * @param mainScene   NewGame scene.
     * @param controller2 MainController.
     */
    public KeyboardInput(final Scene mainScene, final Optional<MainController> controller2) {
        this.controller = controller2;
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
}
