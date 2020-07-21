package uicontrollers;

import javafx.stage.Stage;
/**
 * 
 * Represents the controller for the Main Menu Scene.
 *
 */
public interface MainMenuController {
    /**
     * opens the pre picker page.
     */
    void start1PGame();
    /**
     * opens the pre-picker page but for the two player mode.
     */
    void start2PGame();
    /**
     * opens the settings page.
     * 
     */
    void openSettings();
    /**
     * closes the window and stops the application.
     * 
     */
    void exitGame();
    /**
     * @param stage
     *          the stage used for the application
     * 
     */
    void setStage(Stage stage);

}
