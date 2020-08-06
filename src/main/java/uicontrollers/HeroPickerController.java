package uicontrollers;


import controller.ControllerDummy;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;


/**
 * Controller of the scene where you pick your heroes and add them to your team.
 */
public class HeroPickerController {

    private static final double IMG_CONTRAST = 0.4;
    private static final double IMG_HUE = 0.05;
    private static final double IMG_BRIGHTNESS = 0.8;
    private static final double IMG_SATURATION = 0.8;

    @FXML
    private Label heroname, hp, range, mp;

    @FXML
    private BorderPane heroPickerScreen;

    @FXML
    private VBox team1;

    @FXML
    private VBox team2;

    @FXML
    private static GridPane heropool;

    /**
     * 
     * @param e
     */
    public static void heroClick(final ActionEvent e) {
        final ColorAdjust colorAdjust = new ColorAdjust();
        final Button btnSource = (Button) e.getSource();
        colorAdjust.setContrast(IMG_CONTRAST);
        colorAdjust.setHue(-IMG_HUE);
        colorAdjust.setBrightness(IMG_BRIGHTNESS);
        colorAdjust.setSaturation(IMG_SATURATION);
        final Image image = ((ImageView) btnSource.getGraphic()).getImage();
        final ImageView imageView = new ImageView(image);
        imageView.setEffect(colorAdjust);
        btnSource.setGraphic(imageView);
        ControllerDummy.getInstance().updatePool();
    }

    /**
     * 
     * @param btnSource
     * @param newVal
     */
    public static void heroFocusChanged(final Button btnSource, final Boolean newVal) {
        if (btnSource.isFocused()) {
            btnSource.setStyle("-fx-border-color: #ff0000; -fx-border-width: 1px;");
        } else {
            btnSource.setStyle("-fx-border-color: transparent;");
        }
    }

    public static void heroHover(final Button btnSource){
        if (btnSource.isHover()) {
            ControllerDummy.getInstance().changePickerPosition(GridPane.getRowIndex(btnSource), GridPane.getColumnIndex(btnSource), heropool.getColumnCount());
        }
    }

    public static void updatePool(final boolean isPickable, final int index) {
        final var btn = (Button) heropool.getChildren().get(index);
    }
}
