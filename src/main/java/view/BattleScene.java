package view;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.util.Pair;
import uicontrollers.BattleController;

/**
 * 
 * 
 *
 */
public class BattleScene extends Scene {

    public BattleScene(final Parent root, final BattleController bc, final Pair<Integer, Integer> p) {
        super(root);
        bc.initData(bc, p);
    }

}
