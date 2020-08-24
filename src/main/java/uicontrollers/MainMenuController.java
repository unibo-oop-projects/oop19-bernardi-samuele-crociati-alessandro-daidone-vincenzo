package uicontrollers;

import controller.ControllerDummy;
import javafx.fxml.FXML;

/**
 * the main menu of the application.
 * 
 */
public class MainMenuController {
    @FXML
    private void start1PGame() { // NOPMD
        // ControllerDummy.getInstance().getView().showPickerScreen();
    }

    @FXML
    private void start2PGame() { // NOPMD
        ControllerDummy.getInstance().loadMapNames();
    }

    @FXML
    private void openSettings() { // NOPMD

    }

    @FXML
    private void openMapEditor() { // NOPMD
        ControllerDummy.getInstance().getView().showEditorScreen();
    }

    @FXML
    private void openCharacterEditor() { // NOPMD
        ControllerDummy.getInstance().getView().showCharacterEditorScreen();
    }

    @FXML
    private void exitGame() { // NOPMD
        Runtime.getRuntime().exit(0);
    }
}
