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
    PLAYERONE("Player One's turn"),
    /**
     * .
     */
    PLAYERTWO("Player two's turn");
    private String text;

    PlayerTurn(final String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return this.text;
    }
}
