package view;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.TilePane;
/**.
 * 
 */
public class HeroPickerScene extends Scene {
    
   private final Scene heroScene;
   private static TilePane heroPoolPane; 
   //private static GridPane heroPoolPane; 
   private static int row = 5;
   private static int col = 0;
   private static int hero = 30;
    /**
     * 
     * @param root 
     *          the parent used to load the window
     */
    public HeroPickerScene(final Parent root) {
        super(root); 
        this.heroScene = root.getScene();
        //this.heroScene = MainWindow.getScene();
        root.getScene().getStylesheets().add("style/style.css");
        //this.heroScene = new Scene(root);
        heroPoolPane = (TilePane) heroScene.lookup("#heropool");
        
    }
    /**
     * 
     * @param heroPool
     *          the list of the paths of the hero images 
     */
    public static void populate(/*lista*/) { 
        /*for (final String s : heroPool) {
            final Image heroImg = new Image(s, 40, 40, false, false);
            final Button btn = new Button();
            btn.setGraphic(new ImageView(heroImg));
            heroPoolPane.getChildren().add(btn);
            FlowPane.setMargin(btn, new Insets(20));  
    }
        for (String s : heroPool) {
            final Button btn = new Button();
            heroPoolPane.add(btn, 0, 0);
        }*/
        for (int i = 0; i < hero ; i++) {
            /*if(i==row) { con gridpane
                col++;
                hero = hero - i;
                i = 0;
                //heroPoolPane.add(btn, i,col);
                //GridPane.setMargin(btn, new Insets(20));
            }*/
            
            
            final Button btn = new Button();
            btn.setStyle("-fx-border-color: red;");
            final Image heroImg = new Image("images/mage.png", 30, 30, false, false);
            btn.setGraphic(new ImageView(heroImg));
            heroPoolPane.getChildren().add(btn);  
      }  
   }
}
