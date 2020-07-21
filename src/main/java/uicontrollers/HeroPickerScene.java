package uicontrollers;
import java.util.List;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.FlowPane;
/**
 * Implementation of the scene where the player creates the team of heroes.
 * 
 */
public class HeroPickerScene extends Scene {
    private final Scene heroScene;
    private final FlowPane heroPoolPane;
    private static final int OFFSET = 20;
    /**
     * 
     * @param root
     *            the parent used to load the window
     */
    public HeroPickerScene(final Parent root) {
        super(root);
        this.heroScene = root.getScene();
        // this.heroScene = MainWindow.getScene();
        root.getScene().getStylesheets().add("style/style.css");
        // this.heroScene = new Scene(root);
        heroPoolPane = (FlowPane) heroScene.lookup("#heropool");
    }
    /**
     * 
     * @param heroPool
     *            the list of the paths of the hero images
     */
    public void populatePicker(final List<String> heroPool) {
        for (final String s : heroPool) {
            final Image heroImg = new Image(s, 40, 40, false, false);
            final Button btn = new Button();
            btn.setGraphic(new ImageView(heroImg));
            heroPoolPane.getChildren().add(btn);
            FlowPane.setMargin(btn, new Insets(OFFSET));
        }
    }
}
