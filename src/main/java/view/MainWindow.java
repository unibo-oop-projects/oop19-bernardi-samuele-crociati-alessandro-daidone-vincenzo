package view;

import java.awt.Dimension;
import java.awt.Toolkit;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainWindow extends Application {

    //private static final int SCENE_WIDTH = 900;
    //private static final int SCENE_HEIGHT = 900;
    private static final int PROPORTION = 2;

    @Override
    public void start(final Stage stage) throws Exception {
        final Parent root = FXMLLoader.load(ClassLoader.getSystemResource("layouts/main.fxml"));
        final Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        final int sw = (int) screen.getWidth();
        final int sh = (int) screen.getHeight();
        final Scene scene = new Scene(root, sw/PROPORTION, sh/PROPORTION);

        // Stage configuration
        stage.setTitle("Battle Tatics");
        stage.setScene(scene);
        scene.getStylesheets().add("style/style.css");
        stage.show();
    }
    
}
