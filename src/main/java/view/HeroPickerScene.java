package view;

import java.io.IOException;
import java.util.List;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import uicontrollers.HeroPickerController;

/**
 * Implementation of the scene where the player creates the team of heroes.
 * 
 */
public class HeroPickerScene extends Scene {
    private static final int COLS_IN_ROW = 5;

    /**
     * 
     * @param root
     *            the parent used to load the window
     * @param heroPool
     *            the list of the paths of the hero images
     */
    public HeroPickerScene(final Parent root, final List<String> heroPool) {
        super(root);
        int irow = 0;
        int icol = 0;
        try {
            final FXMLLoader loader = new FXMLLoader(getClass().getResource("/layouts/heropicker.fxml"));
            loader.load();
            final Scene heroScene = root.getScene();
            final GridPane heroPoolPane = (GridPane) heroScene.lookup("#heropool");
            final HeroPickerController hpc = loader.getController();
            for (final String s : heroPool) {
                final Image heroImg = new Image(s, 40, 40, false, false);
                final Button btn = new Button();
                btn.setGraphic(new ImageView(heroImg));
                btn.setOnAction(e -> {
                    Platform.runLater(() -> {
                        hpc.heroClick(e);
                    });
                });
                btn.focusedProperty().addListener((obs, oldVal, newVal) -> {
                    hpc.heroFocusChanged(btn, newVal);
                });
                btn.hoverProperty().addListener((obs, oldVal, newVal) -> {
                    hpc.heroHover(btn, COLS_IN_ROW);
                });
                heroPoolPane.add(btn, icol, irow);
                icol++;
                if (icol == COLS_IN_ROW) {
                    icol = 0;
                    irow++;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
