package uicontrollers;
import java.util.List;

import controller.ControllerDummy;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.util.Pair;

/**
 * Controller of the scene where you pick your heroes and add them to your team.
 */
public class HeroPickerController {
    @FXML
    private Label heroname, hp, range, mp;

    @FXML
    private BorderPane heroPickerScreen;

    @FXML
    private VBox team1;

    @FXML
    private VBox team2;

    @FXML
    private FlowPane heropool;
    
    /**
     * 
     * @param e
     */
    public static void heroClick(final ActionEvent e) {
        final Button btnSource = (Button) e.getSource();
        btnSource.setDisable(true);
        ControllerDummy.getInstance().updatePool();
    }
    /**
     * 
     * @param btnSource
     * @param newVal
     */
    public static void heroFocusChanged(final Button btnSource, final Boolean newVal) {
        if (btnSource.isFocused()) {
            btnSource.setStyle("-fx-border-color: #ff0000; -fx-border-width: 1px;");
        } else {
            btnSource.setStyle("-fx-border-color: transparent;");
        }
    }
    
    public static void updatePool(final List<Pair<String, Boolean>> heroImagesNames) {
        //("warrior.png",true)
        //("warrior.png",false)
    }
}
