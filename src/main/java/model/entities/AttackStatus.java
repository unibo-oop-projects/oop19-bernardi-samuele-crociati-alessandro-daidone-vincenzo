/**
 * 
 */
package model.entities;

/**
 * Enumeration to represent if an hero can attack or not.
 */
public enum AttackStatus {
    /**
     * The Hero can still attack.
     */
    IDLE("IDLE"),
    /**
     * The Hero is exhausted from attacking.
     */
    EXHAUSTED("EXHAUSTED");

    private String text;

    AttackStatus(final String text) {
        this.text = text;
    }

    /**
     * Returns a string representation of the enumerator status.
     * 
     * @return the string representing the enumerator status.
     */
    @Override
    public String toString() {
        return this.text;
    }
}
