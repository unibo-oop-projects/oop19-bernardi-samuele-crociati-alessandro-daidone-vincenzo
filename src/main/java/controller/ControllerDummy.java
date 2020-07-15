package controller;

import model.Model;
import model.ModelImpl;
import view.View;

public final class ControllerDummy implements Controller {

    private static Controller controllerInstance;
    private View v;
    private Model m;

    private ControllerDummy() {
    }

    public static synchronized Controller getInstance() {
        if (ControllerDummy.controllerInstance == null) {
            ControllerDummy.controllerInstance = new ControllerDummy();
        }
        return ControllerDummy.controllerInstance;
    }

    @Override
    public void loadModel() {
        this.m = new ModelImpl();
    }

    @Override
    public void startGameLoop() {
        v.startView();
    }

    @Override
    public void setTeamSize(final int teamSize) {
        this.m.setTeamSize(teamSize);
    }

    @Override
    public void chooseArenaMap(final String name) {
        this.m.generateArenaMap(null);
    }

    @Override
    public void setView(final View v) {
        this.v = v;
    }

    @Override
    public View getView() {
        return this.v;
    }

}
