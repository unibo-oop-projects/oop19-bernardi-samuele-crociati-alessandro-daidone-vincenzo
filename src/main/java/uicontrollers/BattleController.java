package uicontrollers;
import java.util.Map;

import controller.ControllerDummy;
import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;
import javafx.util.Pair;
/**
 * 
 * 
 *
 */
public class BattleController {

    private static final int ARENA_WIDTH = 5;
    private static final int ARENA_HEIGHT= 5;
    
    
    @FXML
    private GridPane battlegrid;
    
    private BattleController bc;
    /**
     * 
     * @param bc
     * @param arenaMap
     */
    public void initData(final BattleController bc) {
        if (this.bc == null) {
            this.bc = bc;
        }
        ControllerDummy.getInstance().loadBattleMap(this.bc);
    }
    
    public void drawTerrain(final Map<Pair<Integer, Integer>, String> arenaMap) {
         
    }

}
