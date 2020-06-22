package model;

import java.awt.Point;
import java.util.List;
import model.entities.Entity;
import model.entities.Hero;
import model.utilities.exceptions.MismatchedPlayerTurnException;
import model.utilities.exceptions.TeamAlreadyFullException;

/**
 * Interface for a generic model.<br>
 * Defines the main methods of the class model, that's effectively the game
 * itself with all active entities.
 */
public interface Model {
    /**
     * Returns heroes in team one.
     * 
     * @return 
     *          List of heroes in team one
     */

    List<Hero> getTeamOne();

    /**
     * Returns heroes in team two.
     * 
     * @return 
     *          List of heroes in team two
     */
    List<Hero> getTeamTwo();

    /**
     * Getter for player turn.
     * 
     * @return Player turn one or two
     */
    PlayerTurn getPlayerTurn();

    /**
     * Get Game Status and reset it.
     * 
     * @return GameStatus Current game status
     */
    GameStatus getGameStatus();

    /**
     * Return the full list of alive entities.
     * 
     * @return List of entire collection of entities currently alive in the model
     */
    List<Entity> getAliveEntities();

    /**
     * Adds an hero to team one.
     * 
     * @param hero
     *          the hero to add to the team
     * @throws TeamAlreadyFullException 
     * @throws MismatchedPlayerTurnException 
     */
    void addToTeamOne(Hero hero) throws TeamAlreadyFullException, MismatchedPlayerTurnException;

    /**
     * Adds an hero to team two.
     * 
     * @param hero
     *          the hero to add to the team
     * @throws MismatchedPlayerTurnException 
     * @throws TeamAlreadyFullException 
     */
    void addToTeamTwo(Hero hero) throws TeamAlreadyFullException, MismatchedPlayerTurnException;

    /**
     * Getter of the hero pool.
     * 
     * @return The list of heroes in the hero pool as a defensive list
     */
    List<Hero> getHeroPool();

    /**
     * Adds an hero to the hero pool.
     * @param hero
     *          the hero to add
     */
    void addHeroToPool(Hero hero);

    /**
     * Changes turn and energizes the correct team.
     */
    void changeTurn();

    /**
     * Gets the info of the selection.
     * @return
     *          the info of the selection
     */
    List<String> getSelectionInfo();

    /**
     * Gets the info of the current selection.
     * @return
     *          the info of the current selection
     */
    List<String> getCurrentHeroInfo();

    /**
     * Gets the coordinates of the current position.
     * @return
     *          a Point representing the coordinates of the current selection
     */
    Point getCurrentPosition();

    /**
     * Moves to the next selection in picker (if available, no action otherwise.
     */
    void nextSelectionPicker();

    /**
     * Moves to the previous selection in picker (if available, no action otherwise).
     */
    void previousSelectionPicker();

    /**
     * Gives the select action input in hero picker.
     * @throws TeamAlreadyFullException 
     * @throws MismatchedPlayerTurnException 
     */
    void selectPicker() throws TeamAlreadyFullException, MismatchedPlayerTurnException;

    /**
     * Gets the info of the selection in hero picker.
     * @return
     *          the info of the selection
     */
    List<String> getPickerSelectionInfo();

    /**
     * Gets the current position in hero picker.
     * @return
     *          the integer representing the current position
     */
    int getCurrentSelectionPosition();
}
