/**
 * 
 */
package model.entities;

/**
 * Models {@link Hero}'s movement status.
 */
public enum MovementStatus {
    /**
     * Hero can move.
     */
    IDLE("IDLE"),
    /**
     * Hero is exhausted from moving.
     */
    EXHAUSTED("EXHAUSTED");

    private String text;

    MovementStatus(final String text) {
        this.text = text;
    }

    /**
     * Returns a string representation of the enumerator.
     * 
     * @return the string representing the enumerator status
     */
    @Override
    public String toString() {
        return this.text;
    }
}
