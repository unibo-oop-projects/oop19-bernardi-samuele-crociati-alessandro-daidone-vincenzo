package uicontrollers;

import java.util.List;

import controller.ControllerDummy;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import model.Model;
import model.ModelImpl;

/**
 * Controller of the scene where you pick your heroes and add them to your team.
 */
public class HeroPickerController {

    private static final double IMG_CONTRAST = 0.4;
    private static final double IMG_HUE = 0.05;
    private static final double IMG_BRIGHTNESS = 0.8;
    private static final double IMG_SATURATION = 0.8;
    private static final int COLS_IN_ROW = 5;
    private static final int DEFAULT_DIMENSION = 40;

    @FXML
    private Label heroname;

    @FXML
    private Label mp;

    @FXML
    private BorderPane heroPickerScreen;

    @FXML
    private VBox team1;

    @FXML
    private VBox team2;

    @FXML
    private Label hp;

    @FXML
    private Label range;
    
    @FXML
    private Label turn;

    @FXML
    private GridPane heropool;

    private HeroPickerController hpc;

    /**
     * 
     * @param heroImages
     * @param hpc
     */
    public void initData(final List<String> heroImages, final HeroPickerController hpc) {
        if (this.hpc == null) {
            this.hpc = hpc;
        }
        int irow = 0;
        int icol = 0;
        this.turn.setText("");
        for (final String s : heroImages) {
            final Image heroImg = new Image(getClass().getResource(s).toExternalForm());
            final ImageView iv = new ImageView();
            iv.setImage(heroImg);
            iv.setFitWidth(DEFAULT_DIMENSION);
            iv.setPreserveRatio(true);
            iv.setSmooth(true);
            iv.setCache(true);
            final Button btn = new Button();
            btn.setGraphic(iv);
            btn.setOnAction(e -> {
                this.heroClick(e);
            });
            btn.focusedProperty().addListener((obs, oldVal, newVal) -> {
                this.heroFocusChanged(btn, newVal);
            });
            btn.hoverProperty().addListener((obs, oldVal, newVal) -> {
                this.heroHover(btn, COLS_IN_ROW);
            });
            this.heropool.add(btn, icol, irow);
            icol++;
            if (icol == COLS_IN_ROW) {
                icol = 0;
                irow++;
            }
        }
    }

    /**
     * 
     * @param e
     */
    public void heroClick(final ActionEvent e) {
        ControllerDummy.getInstance().updatePool(this.hpc);
        /*if heropickable
            aggiungi al team di cui è il turno
            else
              lo rendi disponibile ma solo se è il turno del team di quella persona*/ 
        //ControllerDummy.getInstance().updateTeamOne(this.hpc);
    }

    /**
     * 
     * @param btnSource
     * @param newVal
     */
    public void heroFocusChanged(final Button btnSource, final Boolean newVal) {
        if (btnSource.isFocused()) {
            btnSource.setStyle("-fx-border-color: #ff0000; -fx-border-width: 1px;");
        } else {
            btnSource.setStyle("-fx-border-color: transparent;");
        }
    }

    /**
     * 
     * @param btnSource
     * @param columns
     */
    public void heroHover(final Button btnSource, final int columns) {
        if (btnSource.isHover()) {
            ControllerDummy.getInstance().changePickerPosition(GridPane.getRowIndex(btnSource),
                    GridPane.getColumnIndex(btnSource), columns);
        }
    }

    /**
     * 
     * @param isPickable
     * @param index
     */
    public void updatePool(final boolean isPickable, final int index) {
        final var btn = (Button) heropool.getChildren().get(index);
        final ColorAdjust colorAdjust = new ColorAdjust();
        colorAdjust.setContrast(IMG_CONTRAST);
        colorAdjust.setHue(-IMG_HUE);
        colorAdjust.setBrightness(IMG_BRIGHTNESS);
        colorAdjust.setSaturation(IMG_SATURATION);
        final Image heroImage = ((ImageView) btn.getGraphic()).getImage();
        final ImageView iv = new ImageView();
        iv.setImage(heroImage);
        iv.setFitWidth(DEFAULT_DIMENSION);
        iv.setPreserveRatio(true);
        iv.setSmooth(true);
        iv.setCache(true);
        iv.setEffect(colorAdjust);
        btn.setGraphic(iv);
    }
    
    public void updateTurn(final String playerTurn) {
        this.turn.setText(playerTurn);
    }
}
