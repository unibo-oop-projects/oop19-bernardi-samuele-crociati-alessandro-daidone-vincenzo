package uicontrollers;

import controller.ControllerImpl;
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
        ControllerImpl.getInstance().loadMapNames();
    }

    @FXML
    private void openSettings() { // NOPMD

    }

    @FXML
    private void openMapEditor() { // NOPMD
        ControllerImpl.getInstance().getView().showEditorScreen();
    }

    @FXML
    private void exitGame() { // NOPMD
        Runtime.getRuntime().exit(0);
    }
}
