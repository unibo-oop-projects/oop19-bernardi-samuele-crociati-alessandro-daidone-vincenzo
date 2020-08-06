package view;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.Parent;
import javafx.scene.Scene;
import java.util.List;
import javafx.geometry.Insets;
import javafx.scene.layout.FlowPane;
import uicontrollers.HeroPickerController;

/**
 * Implementation of the scene where the player creates the team of heroes.
 * 
 */
public class HeroPickerScene extends Scene {
    private static final int OFFSET = 20;

    /**
     * 
     * @param root
     *            the parent used to load the window
     * @param heroPool
     *            the list of the paths of the hero images
     */
    public HeroPickerScene(final Parent root, final List<String> heroPool) {
        super(root);
        final var heroScene = root.getScene();
        final var heroPoolPane = (FlowPane) heroScene.lookup("#heropool");
        for (final String s : heroPool) {
            final Image heroImg = new Image(s, 40, 40, false, false);
            final Button btn = new Button();
            btn.setGraphic(new ImageView(heroImg));
            btn.setOnAction(e -> {
                HeroPickerController.heroClick(e);
            });
            btn.focusedProperty().addListener((obs, oldVal, newVal) -> {
                HeroPickerController.heroFocusChanged(btn, newVal);
            });
             btn.hoverProperty().addListener((obs, oldVal, newVal) -> {
                HeroPickerController.heroHover(btn);
            });
            heroPoolPane.getChildren().add(btn);
            FlowPane.setMargin(btn, new Insets(OFFSET));
        }
    }
}
