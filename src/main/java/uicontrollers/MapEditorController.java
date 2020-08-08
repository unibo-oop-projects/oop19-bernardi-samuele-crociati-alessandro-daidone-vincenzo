package uicontrollers;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

public class MapEditorController {

    @FXML
    private Button btnSave;

    @FXML
    private Button btnImport;

    @FXML
    private Button btnQuit;

    @FXML
    private GridPane grid;

    @FXML
    private Button btnSmallSize;

    @FXML
    private Button btnMediumSize;

    @FXML
    private Button btnHighSize;

    @FXML
    private HBox hbMapSize;

    private MapEditorController mec;

    public void initData(final MapEditorController mec) {
        if (this.mec == null) {
            this.mec = mec;
        }
    }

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
        grid.getChildren().clear();
        for (int i = 0; i < columns; i++) {
            for (int j = 0; j < rows; j++) {
                Button bottone = new Button("( " + Integer.toString(i) + "," + Integer.toString(j) + " )");
                grid.add(bottone, i, j);
                grid.setFillWidth(bottone, true);
                grid.setFillHeight(bottone, true);
            }
        }
    }
}
