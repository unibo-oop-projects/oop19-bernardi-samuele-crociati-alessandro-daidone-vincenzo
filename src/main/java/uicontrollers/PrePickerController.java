package uicontrollers;
import controller.ControllerDummy;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;

public class PrePickerController {
    

    

        @FXML
        private ChoiceBox<?> arenaList;

        @FXML
        private TextField teamSizeBox;

        @FXML
        private Button btnConfirm;

        @FXML
        private void confirmButtonAction() {
            ControllerDummy.getInstance().setTeamSize(Integer.parseInt(this.teamSizeBox.getText()));
            ControllerDummy.getInstance().chooseArenaMap(this.arenaList.getSelectionModel().getSelectedItem().toString());
            ControllerDummy.getInstance().getView().showPickerScreen();
        }

    

}
