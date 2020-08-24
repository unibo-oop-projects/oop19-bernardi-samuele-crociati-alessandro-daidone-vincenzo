package controller;

import java.io.FileNotFoundException;
import java.io.IOException;

import uicontrollers.BattleController;
import uicontrollers.HeroPickerController;
import view.View;

/**
 * Interface for a generic Controller.
 */
public interface Controller {

    /**
     * Creates the model by reading the arena and hero pool settings.
     */
    void loadModel();

    /**
     * Loads map names into view.
     */
    void loadMapNames();

    /**
     * Loads the hero images into view.
     */
    void loadHeroImages();

    /**
     * Sets the team size in model.
     * 
     * @param teamSize
     *            the size provided
     */
    void setTeamSize(int teamSize);

    /**
     * Finalizes the arena map selection and generates it in model.
     * 
     * @param name
     *            the name of the arena map chosen
     */
    void chooseArenaMap(String name) throws FileNotFoundException, IOException;

    /**
     * Starts the game loop.
     * 
     */
    void startGameLoop();

    /**
     * Sets the Controller "view".
     *
     * @param v
     *            The provided ViewInterface
     */
    void setView(View v);

    /**
     * Getter for the Controller "view".
     * 
     * @return the view
     */
    View getView();

    /**
     * 
     * @param row
     * @param column
     * @param columnCount
     * @param hpc
     */
    void changePickerPosition(int row, int column, int columnCount, HeroPickerController hpc);

    /**
     * 
     * @param hpc
     */
    void updatePool(HeroPickerController hpc);

    /**
     * @param hpc
     * @param identifier
     */
    void pickerSelectionAction(HeroPickerController hpc, int identifier);

    /**
     * 
     * @param hpc
     */
    void pickerSelectionInfo(HeroPickerController hpc);

    /**
     * 
     * 
     */
    void loadBattleScene();

    /**
     * 
     * @param bc
     */
    void loadBattleMap(BattleController bc);

    /**
     * 
     * @param bc
     */
    void battleSelectionInfo(BattleController bc);

    /**
     * 
     * @param bc
     */
    void battleCursorInfo(BattleController bc);

    /**
     * 
     * @param row
     * @param column
     * @param bc
     */
    void changeGameCursorPosition(int row, int column, BattleController bc);

    /**
     * @param bc
     * @param identifier
     */
    void gameSelectionAction(BattleController bc, int identifier);

    /**
     * 
     * @param bc
     */
    void changeGameTurn(BattleController bc);

}
