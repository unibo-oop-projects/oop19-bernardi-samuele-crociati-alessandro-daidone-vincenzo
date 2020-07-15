package controller;

import model.Model;
import model.ModelImpl;
import view.View;

public final class ControllerDummy implements Controller {

    private static Controller controllerInstance;
    private Model m;
    private View v;

    private ControllerDummy() {
    }

    @Override
    public void setView(final View v) {
        this.v = v;
    }

    @Override
    public void loadModel() {
        this.m = new ModelImpl();
    }

    @Override
    public void startGameLoop() {
        v.startView();
    }

    public synchronized Controller getInstance() {
        if (ControllerDummy.controllerInstance == null) {
            ControllerDummy.controllerInstance = new ControllerDummy();
        }
        return ControllerDummy.controllerInstance;
    }

}
