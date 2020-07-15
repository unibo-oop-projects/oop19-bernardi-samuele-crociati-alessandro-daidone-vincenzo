package uicontrollers;
import javafx.stage.Stage;
import view.ViewImpl;
/**
 * Implementation of the Main Menu Scene.
 */
public final class MainMenuControllerImpl implements MainMenuController { 
    private final ViewImpl view = new ViewImpl();
    private Stage stage;
    /*
     * sets the current stage.
     */
    @Override
    public void setStage(final Stage stage) {
       this.stage = stage;
    }
    @Override
    public void start1PGame() {
        view.startView();
    }
    @Override
    public void start2PGame() {
    }
    @Override
    public void openSettings() {
    }
    @Override
    public void exitGame() {
        Runtime.getRuntime().exit(0);
    }
}
