package controller;

import view.View;

public final class ControllerDummy implements Controller {

    private static Controller controllerInstance;
    private View v;

    private ControllerDummy() {
    }

    @Override
    public void setView(final View v) {
        this.v = v;
    }

    @Override
    public void loadModel() {
    }

    @Override
    public void startGameLoop() {
        v.startView();
    }

    public static synchronized Controller getInstance() {
        if (ControllerDummy.controllerInstance == null) {
            ControllerDummy.controllerInstance = new ControllerDummy();
        }
        return ControllerDummy.controllerInstance;
    }

}
