package controller;

import model.Direction;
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
     * 
     * @throws IllegalStateException
     *             if the model already exists
     */
    void loadModel();

    /**
     * Changes turn.
     */
    void changeTurn();

    /**
     * Starts the picker.
     */
    void startPicker();

    /**
     * Moves the currently selected position in the hero picker in a certain direction.
     * 
     * @param direction
     *            the direction in which to move the selection
     */
    void movePickerPosition(Direction direction);

    /**
     * Moves the currently selected position in the game screen in a certain direction.
     * 
     * @param direction
     *            the direction in which to move the selection
     */
    void moveGamePosition(Direction direction);

    /**
     * Gives the select input during picker.
     */
    void choosePickerSelection();

    /**
     * Gives the select input during game.
     */
    void chooseGameSelection();

    /**
     * Starts the game.
     */
    void startGame();
}
