package uicontrollers;

import java.util.Map;

import controller.ControllerDummy;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.GridPane;
import javafx.util.Pair;

/**
 * 
 * 
 *
 */
public class BattleController {
    private static final int DEFAULT_DIMENSION = 40;

    @FXML
    private GridPane battlegrid;

    private BattleController bc;

    @FXML
    private Label srcMaxHp;

    @FXML
    private Label srcMov;

    @FXML
    private Label srcName;

    @FXML
    private Label srcHp;

    @FXML
    private Label srcAtk;

    @FXML
    private Label trgtMaxHp;

    @FXML
    private Label trgtDef;

    @FXML
    private Label tgrtHp;

    @FXML
    private Label trgtName;

    @FXML
    private Label srcAtkType;

    @FXML
    private Label srcDef;

    @FXML
    private Label trgtAtk;

    @FXML
    private Label trgtMov;

    @FXML
    private Label trgtAtkType;

    @FXML
    private Label playerTurn;

    /**
     * 
     * @param bc
     * @param p
     */
    public void initData(final BattleController bc, Pair<Integer, Integer> p) {
        if (this.bc == null) {
            this.bc = bc;
        }
        this.battlegrid.setVgap(0);
        this.battlegrid.setHgap(0);
        System.out.println(p.toString());
        ControllerDummy.getInstance().loadBattleMap(this.bc);
        for (int i = 0; i <= p.getKey(); i++) {
            for (int j = 0; j <= p.getValue(); j++) {
                final Button btn = new Button();
                btn.setOnAction(a -> {
                    System.out.println(btn.getId());
                });
                btn.setId(Integer.toString(i) + Integer.toString(j));
                this.battlegrid.add(btn, i, j);
            }
        }
    }

    /**
     * 
     * @param arenaMap
     */
    public void drawTerrain(final Map<Pair<Integer, Integer>, String> arenaMap) {

        for (final Map.Entry<Pair<Integer, Integer>, String> e : arenaMap.entrySet()) {
            final Image terrainImg = new Image(getClass().getResource(e.getValue().toString()).toExternalForm());
            final ImageView iv = new ImageView();
            iv.setImage(terrainImg);
            iv.setFitWidth(DEFAULT_DIMENSION);
            iv.setPreserveRatio(true);
            iv.setSmooth(true);
            iv.setCache(true);
            for (final Node b : this.battlegrid.getChildren()) {
                System.out.println(b.getId());
                System.out.println(Integer.toString(e.getKey().getValue() + e.getKey().getKey()));
                if (b.getId().equals(Integer.toString(e.getKey().getValue() + e.getKey().getKey()))) {
                    final Button btn = (Button) b;
                    final BackgroundImage bImage = new BackgroundImage(terrainImg, BackgroundRepeat.NO_REPEAT,
                            BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
                            new BackgroundSize(btn.getWidth(), btn.getHeight(), false, false, false, true));
                    final Background backGround = new Background(bImage);
                    btn.setGraphic(iv);
                    btn.setBackground(backGround);
                }
            }
        }
    }

    /**
     * 
     * @param aliveEntities
     */
    public void drawAlive(final Map<Pair<Integer, Integer>, String> aliveEntities) {
        /*
         * for (final Map.Entry<Pair<Integer, Integer>, String> a :
         * aliveEntities.entrySet()) { final Node node = getButton(battlegrid,
         * a.getKey().getValue(), a.getKey().getKey()); final Image heroImage = new
         * Image(a.getValue()); final ImageView iv = new ImageView();
         * iv.setImage(heroImage); iv.setFitWidth(DEFAULT_DIMENSION);
         * iv.setPreserveRatio(true); iv.setSmooth(true); iv.setCache(true);
         * this.battlegrid.getChildren().remove(node); final Button btn = (Button) node;
         * btn.setOnAction(x -> { //this.cellClick(); });
         * btn.hoverProperty().addListener((obs, oldVal, newVal) -> {
         * //this.cellHover(btn); }); btn.focusedProperty().addListener((obs, oldVal,
         * newVal) -> { //this.cellFocusChanged(btn); }); btn.setGraphic(iv);
         * //this.battlegrid.add(btn, a.getKey().getValue(), a.getKey().getKey());
         * 
         * }
         */

    }

    private Button getButton(final GridPane battlegrid, final int col, final int row) {
        for (final Node node : battlegrid.getChildren()) {
            if (GridPane.getColumnIndex(node) == col && GridPane.getRowIndex(node) == row) {
                return (Button) node;
            }
        }
        return null;
    }

    private void cellClick() {
        // ControllerDummy.getInstance().battleSelectionInfo(this.bc);

    }

    private void cellFocusChanged(final Button btnSource) {
        if (btnSource.isFocused()) {
            btnSource.setStyle("-fx-border-color: #ff0000; -fx-border-width: 1px;");
            ControllerDummy.getInstance().changeGameCursorPosition(GridPane.getRowIndex(btnSource),
                    GridPane.getColumnIndex(btnSource), this.bc);
        } else {
            btnSource.setStyle("-fx-border-color: transparent;");
        }
    }

    /**
     * 
     * @param btnSource
     */
    private void cellHover(final Button btnSource) {
        if (btnSource.isHover()) {
            btnSource.requestFocus();
            ControllerDummy.getInstance().battleCursorInfo(this.bc);
            btnSource.setStyle("-fx-border-color: #ff0000; -fx-border-width: 1px;");
            ControllerDummy.getInstance().changeGameCursorPosition(GridPane.getRowIndex(btnSource),
                    GridPane.getColumnIndex(btnSource), this.bc);
        } else {
            btnSource.setStyle("-fx-border-color: transparent;");
        }
    }

    /**
     * 
     * @param name
     * @param maxHP
     * @param currentHP
     * @param attack
     * @param defence
     * @param movementType
     * @param attackType
     */
    public void showSelectionInfo(final String name, final String maxHP, final String currentHP, final String attack,
            final String defence, final String movementType, final String attackType) {
        this.srcName.setText(name);
        this.srcMaxHp.setText(maxHP);
        this.srcHp.setText(currentHP);
        this.srcAtk.setText(attack);
        this.srcDef.setText(defence);
        this.srcMov.setText(movementType);
        this.srcAtkType.setText(attackType);
    }

}
