package uicontrollers;
import javafx.stage.Stage;
import view.ViewImpl;
/**
 * 
 * 
 *
 */
public class MainMenuControllerImpl implements MainMenuController { 
    private final ViewImpl view = new ViewImpl();
    private Stage stage;  
    @Override
    public void setStage(final Stage stage) {
       this.stage = stage;
    }
    @Override
    /**
     * 
     */
    public void start1PGame() {
        view.startSP();
    }

    @Override
    /**
     * 
     */
    public void start2PGame() {
       
    }
    /**
     * 
     */
    @Override
    public void openSettings() {
    
    }
    /**
     * 
     */
    @Override
    public void exitGame() {
        Runtime.getRuntime().exit(0);
    }
}