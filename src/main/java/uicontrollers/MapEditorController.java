package uicontrollers;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

public class MapEditorController {
    private static final int DEFAULT_SMALL_HEIGHT = 6;
    private static final int DEFAULT_SMALL_WIDTH = 6;
    private static final int DEFAULT_MEDIUM_HEIGHT = 6;
    private static final int DEFAULT_MEDIUM_WIDTH = 8;
    private static final int DEFAULT_HIGH_HEIGHT = 10;
    private static final int DEFAULT_HIGH_WIDTH = 12;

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

    /**
     * 
     * @param mec
     */
    public void initData(final MapEditorController mec) {
        if (this.mec == null) {
            this.mec = mec;
        }
    }

    @FXML
    private void handleButtonEventMapEditor(final ActionEvent e) { // NOPMD
        if (e.getTarget() == btnSave) {
            System.out.println("Saving...");
        }

        if (e.getTarget() == btnImport) {
            System.out.println("Importing...");
        }

        if (e.getTarget() == btnQuit) {
            System.out.println("Quitting...");
            Platform.exit();
        }
    }

    @FXML
    private void eventButtonMapSize(final ActionEvent e) { // NOPMD
        if (e.getTarget() == btnSmallSize) {
            onLoad(DEFAULT_SMALL_HEIGHT, DEFAULT_SMALL_WIDTH);
        }
        if (e.getTarget() == btnMediumSize) {
            onLoad(DEFAULT_MEDIUM_HEIGHT, DEFAULT_MEDIUM_WIDTH);
        }
        if (e.getTarget() == btnHighSize) {
            onLoad(DEFAULT_HIGH_HEIGHT, DEFAULT_HIGH_WIDTH);
        }
    }

    private void onLoad(final int columns, final int rows) {
        grid.getChildren().clear();
        for (int i = 0; i < columns; i++) {
            for (int j = 0; j < rows; j++) {
                final Button btn = new Button("( " + Integer.toString(i) + "," + Integer.toString(j) + " )");
                grid.add(btn, i, j);
                GridPane.setFillWidth(btn, true);
                GridPane.setFillHeight(btn, true);
            }
        }
    }
}
