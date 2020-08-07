/**
 * 
 */
package model;

/**
 *
 */
public enum PlayerTurn {
    /**
     * .
     */
    PLAYER_ONE("Player One's turn"),
    /**
     * .
     */
    PLAYER_TWO("Player two's turn");

    private String text;

    PlayerTurn(final String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return this.text;
    }
}
