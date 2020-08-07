package view;

import java.io.IOException;
import java.util.List;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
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
        try {
            final FXMLLoader loader = new FXMLLoader(getClass().getResource("/layouts/heropicker.fxml"));
            loader.load();
            final HeroPickerController hpc = loader.getController();
            hpc.initData(heroPool);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
