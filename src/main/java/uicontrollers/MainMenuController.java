package uicontrollers;
import controller.ControllerDummy;
import javafx.fxml.FXML;
/**
 * the main menu of the application.
 * 
 */
public class MainMenuController {
    @FXML
    private void start1PGame() {
        //ControllerDummy.getInstance().getView().showPickerScreen();
    }

    @FXML
    private void start2PGame() {
       ControllerDummy.getInstance().getView().showPrePickerScreen();
       System.out.println("test");
    }

    @FXML
    void openSettings() {

    }

    @FXML
   private void exitGame() {
        Runtime.getRuntime().exit(0);
    }
}
