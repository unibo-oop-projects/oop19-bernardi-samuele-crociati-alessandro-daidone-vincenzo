package uicontrollers;

import java.io.IOException;

import controller.ControllerDummy;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;

/**
 * Implementation of the view controller class dedicated to the game settings.
 */
public class PrePickerController {

    @FXML
    private ChoiceBox<String> arenaList;

    @FXML
    private TextField teamSizeBox;

    @FXML
    private Button btnConfirm;

    @FXML
    private void confirmButtonAction() { // NOPMD
        ControllerDummy.getInstance().setTeamSize(Integer.parseInt(this.teamSizeBox.getText()));
        try {
            ControllerDummy.getInstance()
                    .chooseArenaMap(this.arenaList.getSelectionModel().getSelectedItem().toString());
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        ControllerDummy.getInstance().loadHeroImages();
    }
}
