package uicontrollers;

import java.util.Map;

import controller.ControllerDummy;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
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

    /**
     * 
     * @param bc
     */
    public void initData(final BattleController bc) {
        if (this.bc == null) {
            this.bc = bc;
        }
        ControllerDummy.getInstance().loadBattleMap(this.bc);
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
            final Button btn = new Button();
            btn.setGraphic(iv);
            this.battlegrid.add(btn, (int) (((Pair<Integer, Integer>) e.getKey()).getValue()),
                    (int) (((Pair<Integer, Integer>) e.getKey()).getKey()));
        }
    }
}
