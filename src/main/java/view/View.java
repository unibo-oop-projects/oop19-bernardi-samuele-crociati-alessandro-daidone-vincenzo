package view;

import java.util.List;
import java.util.Map;

import javafx.util.Pair;
import uicontrollers.BattleController;
import uicontrollers.HeroPickerController;

/**
 * Interface for a generic View.
 */
public interface View {

    /**
     * Start the View of the application.
     */
    void startView();

    /**
     * Show the Main Menu of the application.
     */
    void showMainMenu();

    /**
     * Show the prepicker screen.
     * 
     * @param arenaNames
     *            the arena names
     */
    void showPrePickerScreen(List<String> arenaNames);

    /**
     * Show the Hero Picker screen.
     * 
     * @param heroPool
     * @param initialPlayerTurn
     *            the initial player turn
     */
    void showPickerScreen(List<String> heroPool, String initialPlayerTurn);

    /**
     * Show the game screen.
     */
    void showGameScreen();

    /**
     * Show the editor screen.
     */
    void showEditorScreen();

    /**
     * Show the screen of the endgame.
     */
    void showEndgameScreen();

    /**
     * Add the hero to team one.
     * 
     * @param heroImageName
     *            the image name
     * @param identifier
     *            the identifier
     * @param hpc
     *            the controller of the scene
     */
    void addTeamOne(String heroImageName, int identifier, HeroPickerController hpc);

    /**
     * Add the hero to team two.
     * 
     * @param heroImageName
     *            the image name
     * @param identifier
     *            the identifier
     * @param hpc
     *            the controller of the scene
     */
    void addTeamTwo(String heroImageName, int identifier, HeroPickerController hpc);

    /**
     * Removes the hero from team one.
     * 
     * @param hpc
     *            the controller
     * @param identifier
     *            the identifier
     * 
     */
    void removeTeamOne(HeroPickerController hpc, int identifier);

    /**
     * Removes the hero from team one.
     * 
     * @param hpc
     *            the controller
     * @param identifier
     *            the identifier
     * 
     */
    void removeTeamTwo(HeroPickerController hpc, int identifier);

    /**
     * Updates the hero pool picker.
     * 
     * @param isPickable
     *            wether the hero is pickable or not
     * 
     * @param index
     *            the index
     * @param hpc
     */
    void updatePickerHeroPool(boolean isPickable, int index, HeroPickerController hpc);

    /**
     * Udates the turn of the player who has to pick an hero.
     * 
     * @param playerTurn
     *            the name of the player who has to pick.
     * @param hpc
     *            the controller
     */
    void updatePickerTurn(String playerTurn, HeroPickerController hpc);

    /**
     * Updates the position of the cursor in the hero pool.
     * @param pair 
     */
    void updatePickerSelectionPosition(Pair<Integer, Integer> pair);

    /**
     * Draw the terrain blocks of the arena.
     * 
     * @param arenaMap
     *            the Map wich each element has a pair of x and y coordinates and
     *            the name of the image of the terrain
     * @param bc
     */
    void drawArenaTerrain(Map<Pair<Integer, Integer>, String> arenaMap, BattleController bc);

    /**
     * Draw the alive heroes in the arena.
     * 
     * @param aliveEntities
     *            the Map wich each element has a pair of x and y coordinates and
     *            the name of the image of the hero
     * @param bc
     */
    void drawAliveEntities(Map<Pair<Integer, Integer>, String> aliveEntities, BattleController bc);

    /**
     * Show all the stats of the element selected.
     * 
     * @param infos
     *            list containing all the infos of the selected element
     */
    void showSelectionInfo(List<String> infos);

    /**
     * Show all the stats of the element hovered by the cursor of the arena.
     * 
     * @param infos
     *            list containing all the infos of the element hovered by the cursor
     */
    void showCursorSelectionInfo(List<String> infos);

    /**
     * Update the element selected in the arena.
     * 
     * @param position
     *            the new position wich the cursor must be located
     */
    void updateSelectionPosition(Pair<Integer, Integer> position);

    /**
     * Update the position of the cursor in the arena.
     * 
     * @param position
     *            the new position wich the cursor must be located
     */
    void updateCursorSelectedPosition(Pair<Integer, Integer> position);

    /**
     * Shows in the arena grid the cells candidates where the selected hero can
     * attack.
     * 
     * @param positions
     *            list of position of the cells where the hero can attack
     */
    void showSelectionAttackCandidates(List<Pair<Integer, Integer>> positions);

    /**
     * Shows in the arena grid the cells candidates where the selected hero can
     * move.
     * 
     * @param positions
     *            list of position of the cells where the hero can move
     */
    void showSelectionMovementCandidates(List<Pair<Integer, Integer>> positions);

    /**
     * Shows in the arena grid the cells candidates where the hero hovered by the
     * arena cursor can attack.
     *
     * @param positions
     *            list of position of the cells where the hovered hero can attack
     */
    void showCursorSelectionAttackCandidates(List<Pair<Integer, Integer>> positions);

    /**
     * Shows in the arena grid the cells candidates where the hero hovered by the
     * arena cursor can move.
     * 
     * @param positions
     *            list of position of the cells where the hovered hero can move
     */
    void showCursorSelectionMovementCandidates(List<Pair<Integer, Integer>> positions);

    void showPickerSelectionInfo(String name, String maxHp, String attack, String defence, String movementRange,
            String attackRange, HeroPickerController hpc);

    void showGameSelectionInfo(String string, String string2, String string3, String string4, String string5,
            String string6, String string7, BattleController bc);

    void showGameCursorInfo(String string, String string2, String string3, String string4, String string5,
            String string6, String string7, BattleController bc);

    void updateEntityPosition(BattleController bc, int identifier, Pair<Integer, Integer> pair);
}
