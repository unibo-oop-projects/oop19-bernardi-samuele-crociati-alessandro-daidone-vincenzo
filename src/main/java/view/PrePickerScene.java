package view;

import java.util.List;

import javafx.collections.FXCollections;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ChoiceBox;

/**
 * Implementation of the scene dedicated to the match settings.
 */
public class PrePickerScene extends Scene {

    /**
     * 
     * @param root
     *            the parent used to load the window
     * @param arenaNames
     *            the list of the names of the arenas
     */
    public PrePickerScene(final Parent root, final List<String> arenaNames) {
        super(root);
        final var prePicker = root.getScene();
        final var arenaBox = (ChoiceBox<String>) prePicker.lookup("#arenaList");
        arenaBox.setItems(FXCollections.observableArrayList(arenaNames));
        arenaBox.setValue(arenaBox.getItems().get(0));
    }
}
