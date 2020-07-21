package view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ChoiceBox;
import javafx.scene.layout.FlowPane;
/**
 * Implementation of the scene dedicated to the match settings.
 */
public class PrePickerScene extends Scene {
    private final ChoiceBox<String> arenaBox;
    private final Scene prePicker;
    /**
     * 
     * @param root
     *          the parent used to load the window
     */
    public PrePickerScene(final Parent root) {
        super(root);
        this.prePicker = root.getScene();
        
        arenaBox = (ChoiceBox<String>) prePicker.lookup("#arenaList");
        this.arenaBox.setItems(FXCollections.observableArrayList("DUMMY","SECOND_DUMMY"));
        this.arenaBox.setValue("DUMMY");
    }
}
