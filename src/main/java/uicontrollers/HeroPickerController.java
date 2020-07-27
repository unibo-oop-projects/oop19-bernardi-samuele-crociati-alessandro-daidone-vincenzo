package uicontrollers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;

/**
 * controller of the scene where you pick your heores and add them in your team.
 */
public class HeroPickerController {
    /*
     * move cursor and show to video hero stats
     */ 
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
    
    

}
