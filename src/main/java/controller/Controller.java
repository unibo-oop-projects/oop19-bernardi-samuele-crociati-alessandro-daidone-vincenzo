package controller;

import view.View;

/**
 * Interface for a generic Controller.
 */
public interface Controller {

    /**
     * Sets the Controller "view".
     *
     * @param v
     *            The provided ViewInterface
     */
    void setView(View v);

    /**
     * Creates the model by reading the arena and hero pool settings.
     */
    void loadModel();

    /**
     * Starts the game loop.
     * 
     */
    void startGameLoop();

    /**
     * Getter for the Singleton instance of the controller.
     * 
     * @return the singleton instance of the controller
     */
    Controller getInstance();
}
