/**
 * 
 */
package model;

/**
 * Enumeration to define the status of the Model.
 */
public enum GameStatus {
    /**
     * Game hasn't begun.
     */
    UNINITIALIZED,
    /**
     * A Team has lost every member.
     */
    OVER,
    /**
     * The game is running.
     */
    RUNNING;
}
