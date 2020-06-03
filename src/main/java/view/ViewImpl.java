package view;

import java.awt.Point;
import java.util.List;

import application.Main;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.util.Pair;
import utilities.EntityStatus;
import utilities.Input;

public class ViewImpl implements View {
        
    
    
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
        // TODO Auto-generated method stub

    }

}
