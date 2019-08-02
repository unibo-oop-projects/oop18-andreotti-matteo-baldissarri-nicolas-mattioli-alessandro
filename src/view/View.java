package view;

import controller.MainController;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;


/**
 * 
 * Interface of the Application view.
 *
 */
public interface View {

    /**
     * 
     * @param root The new scene root.
     */
    void setMenu(StackPane root);

    /**
     * 
     * @return the mainScene.
     */
    Scene getScene();

    /**
     * 
     * @param controller main
     */
    void setController(MainController controller);
}
