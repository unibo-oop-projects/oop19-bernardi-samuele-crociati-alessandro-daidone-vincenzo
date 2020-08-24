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
     * 
     * @param p
     */
    void showGameScreen(Pair<Integer, Integer> p);

    /**
     * Show the Map editor screen.
     */
    void showEditorScreen();

    /**
     * Show the Character editor screen.
     */
    void showCharacterEditorScreen();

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
     * 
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
     * @param bc
     */
    void showSelectionAttackCandidates(List<Pair<Integer, Integer>> positions, BattleController bc);

    /**
     * Shows in the arena grid the cells candidates where the selected hero can
     * move.
     * 
     * @param positions
     *            list of position of the cells where the hero can move
     * @param bc
     */
    void showSelectionMovementCandidates(List<Pair<Integer, Integer>> positions, BattleController bc);

    /**
     * Shows in the arena grid the cells candidates where the hero hovered by the
     * arena cursor can attack.
     *
     * @param positions
     *            list of position of the cells where the hovered hero can attack
     * @param bc
     */
    void showCursorSelectionAttackCandidates(List<Pair<Integer, Integer>> positions, BattleController bc);

    /**
     * Shows in the arena grid the cells candidates where the hero hovered by the
     * arena cursor can move.
     * 
     * @param positions
     *            list of position of the cells where the hovered hero can move
     * @param bc
     */
    void showCursorSelectionMovementCandidates(List<Pair<Integer, Integer>> positions, BattleController bc);

    /**
     * 
     * @param name
     * @param maxHp
     * @param attack
     * @param defence
     * @param movementRange
     * @param attackRange
     * @param hpc
     */
    void showPickerSelectionInfo(String name, String maxHp, String attack, String defence, String movementRange,
            String attackRange, HeroPickerController hpc);

    /**
     * 
     * @param name
     * @param maxHP
     * @param currentHP
     * @param attack
     * @param defence
     * @param movementType
     * @param attackType
     * @param attackStatus
     * @param movementStatus
     * @param bc
     */
    void showGameSelectionInfo(String name, String maxHP, String currentHP, String attack, String defence,
            String movementType, String attackType, String attackStatus, String movementStatus, BattleController bc);

    /**
     * 
     * @param name
     * @param maxHP
     * @param currentHP
     * @param attack
     * @param defence
     * @param movementType
     * @param attackType
     * @param attackStatus
     * @param movementStatus
     * @param bc
     */
    void showGameCursorInfo(String name, String maxHP, String currentHP, String attack, String defence,
            String movementType, String attackType, String attackStatus, String movementStatus, BattleController bc);

    /**
     * 
     * @param bc
     * @param newPos
     * @param oldPos
     */
    void updateEntityPosition(BattleController bc, Pair<Integer, Integer> newPos, Pair<Integer, Integer> oldPos);

    /**
     * 
     * @param bc
     * @param turn
     */
    void updateGameTurn(BattleController bc, String turn);
}
