package model;

import java.awt.Point;
import java.util.List;
import model.entities.Entity;
import model.entities.Hero;

/**
 * Interface for a generic model<br>
 * Defines the main methods of the class model, that's effectively the game
 * itself with all active entities.
 */
public interface Model {
    /**
     * Returns heroes in team one.
     * 
     * @param number
     *          the number representing the team
     * @return 
     *          List of heroes in the team specified by number
     */
    List<Hero> getTeam(int number);
    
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
     * Adds an hero to the Team One.
     * 
     * @param hero
     *            the hero to add to Team One
     * @param number
     *          the number representing the team the hero needs to be added to
     */
    void addToTeamOne(Hero hero, int number);

    /**
     * Getter of the hero pool.
     * 
     * @return The list of heroes in the hero pool as a defensive list
     */
    List<Hero> getHeroPool();
    /**
     * Sets the hero pool.
     */
    void setHeroPool();
    /**
     * Sets the team size.
     * @param dimension
     *          dimension of the teams
     */
    void setTeamSize(int dimension);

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
     * Moves the selection in the provided direction.
     * @param direction
     *          the direction in which to move the selection
     */
    void movePosition(Direction direction);

    /**
     * Gives the select action input.
     */
    void select();
}
