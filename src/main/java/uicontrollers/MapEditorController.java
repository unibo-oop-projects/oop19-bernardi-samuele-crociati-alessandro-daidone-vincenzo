package uicontrollers;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

public class MapEditorController {

    @FXML
    private Button btnSave, btnImport, btnQuit;
    @FXML
    private GridPane Grid;
    @FXML
    private Button btnSmallSize, btnMediumSize, btnHighSize;

    @FXML
    private void handleButtonEventMapEditor(ActionEvent e) {
        if (e.getTarget() == btnSave) {

        }

        if (e.getTarget() == btnImport) {

        }

        if (e.getTarget() == btnQuit) {

            System.out.println("Quitting...");
            Platform.exit();
        }
    }

    @FXML
    private void eventButtonMapSize(ActionEvent e) {
        if (e.getTarget() == btnSmallSize) {
            onLoad(6, 6);
        }
        if (e.getTarget() == btnMediumSize) {
            onLoad(6, 8);
        }
        if (e.getTarget() == btnHighSize) {
            onLoad(10, 12);
        }
    }

    private void onLoad(int columns, int rows) {
        Grid.getChildren().clear();
        for (int i = 0; i < columns; i++) {
            for (int j = 0; j < rows; j++) {
                Button bottone = new Button("( " + Integer.toString(i) + "," + Integer.toString(j) + " )");
                Grid.add(bottone, i, j);
                Grid.setFillWidth(bottone, true);
                Grid.setFillHeight(bottone, true);
            }
        }
    }
}
