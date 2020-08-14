package view;

import javafx.scene.Parent;
import javafx.scene.Scene;
import uicontrollers.BattleController;

/**
 * 
 * 
 *
 */
public class BattleScene extends Scene {

    public BattleScene(final Parent root, final BattleController bc) {
        super(root);
        bc.initData(bc);
    }

}
