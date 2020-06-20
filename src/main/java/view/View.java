package view;

import java.awt.Point;
import java.util.List;

import utilities.EntityStatus;
import utilities.Input;
import javafx.util.Pair;

/**
 * Interface for a generic View.
 */
public interface View {

    /**
     * It starts the application and shows the main menu.
     */
    void startView();
    /**
     * launches the heropickerscene for a single player game
     * 
     */
    void startSP();
    
    void startMP();
    
    void openSettings();
    
    void openEditor();
    /**
     * It prints on screen all the entities in their correct positions.
     * 
     * @param listEntities
     *            a list of the Entities that will be printed on screen
     */
    void draw(List<Pair<String, Point>> listEntities);

    /**
     * It updates the view with the most recent information about the player.
     * 
     * @param info
     *            A List of strings to be printed on screen representing the info of
     *            an entity.
     */
    void showInfoSource(List<String> info);

    /**
     * It updates the view with the most recent information about the player.
     * 
     * @param info
     *            A List of strings to be printed on screen representing the info of
     *            an entity.
     */
    void showInfoTarget(List<String> info);

    /**
     * Updates the status of an entity.
     * 
     * @param p
     *            represents an entity and its status
     */
    void updateStatus(Pair<String, EntityStatus> p);

    /**
     * Updates the position of an entity.
     * 
     * @param p
     *            represents an entity and its new position
     */
    void updatePosition(Pair<String, Point> p);

    /**
     * Updates the current selected position.
     * 
     * @param direction
     *            the direction to move the selection to
     */
    void updateSelection(Input direction);

    /**
     * Updates the current turn.
     * 
     * @param string
     *            the turn (player one or player two)
     */
    void updateTurn(String string);

    /**
     * Populate the grid.
     * 
     * @param resGrid
     *            the grid of strings representing arena's images
     */
    void populateGrid(String[][] resGrid);

    /**
     * Populate the hero picker.
     * @param heroPool
     *          the list of file images of the heroes
     */
    void populatePicker(List<String> heroPool); 
}
