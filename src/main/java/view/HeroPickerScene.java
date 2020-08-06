package view;

import java.util.List;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import uicontrollers.HeroPickerController;

/**
 * Implementation of the scene where the player creates the team of heroes.
 * 
 */
public class HeroPickerScene extends Scene {

    /**
     * 
     * @param root
     *            the parent used to load the window
     * @param heroPool
     *            the list of the paths of the hero images
     */
    public HeroPickerScene(final Parent root, final List<String> heroPool) {
        super(root);
    }
}
