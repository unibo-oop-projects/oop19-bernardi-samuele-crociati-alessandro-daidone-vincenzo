package application;

import controller.Controller;
import controller.ControllerDummy;
import view.View;
import view.ViewImpl;

/**
 * This class represents the Launcher of the system, to bypass JAVA 11 modules
 * constraints.
 */
public final class Launcher {

    private Launcher() {
    }

    /**
     * @param args
     *            unused
     */
    public static void main(final String[] args) {
        final View v = new ViewImpl();
        final Controller c = ControllerDummy.getInstance();
        c.setView(v);
        c.loadModel();
        c.startGameLoop();
    }
}
