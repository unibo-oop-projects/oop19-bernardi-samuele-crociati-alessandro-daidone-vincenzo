package view;

import java.awt.Point;
import java.io.IOException;
import java.util.List;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.util.Pair;
import utilities.EntityStatus;
import utilities.Input;
/**
 * 
 */
public final class ViewImpl implements View {

    
    @Override
    public void startView() {
       Application.launch(MainWindow.class);
    }

    @Override
    public void draw(final List<Pair<String, Point>> listEntities) {
        // TODO Auto-generated method stub
    }
 
    @Override
    public void showInfoSource(final List<String> info) {
        // TODO Auto-generated method stub

    }

    @Override
    public void showInfoTarget(final List<String> info) {
        // TODO Auto-generated method stub

    }

    @Override
    public void updateStatus(final Pair<String, EntityStatus> p) {
        // TODO Auto-generated method stub

    }

    @Override
    public void updatePosition(final Pair<String, Point> p) {
        // TODO Auto-generated method stub

    }

    @Override
    public void updateSelection(final Input direction) {
        // TODO Auto-generated method stub

    }

    @Override
    public void updateTurn(final String string) {
        // TODO Auto-generated method stub

    }

    @Override
    public void populateGrid(final String[][] resGrid) {
        // TODO Auto-generated method stub

    }

    @Override
    public void populatePicker(final List<String> heroPool) {
        
        
    }

    @Override
    public void startSP() {
        try {
            MainWindow.getStage().setScene(new HeroPickerScene(FXMLLoader.load(ClassLoader.getSystemResource("layouts/heropicker.fxml"))));
        } catch (IOException e) {
            e.printStackTrace();
        }
        
    }

    @Override
    public void startMP() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void openSettings() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void openEditor() {
        // TODO Auto-generated method stub
        
    }
}
