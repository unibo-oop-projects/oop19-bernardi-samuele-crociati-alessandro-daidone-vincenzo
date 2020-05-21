/**
 * 
 */
package model.entities;

/**
 * Enumeration that represents how the hero moves.
 */
public enum MovementType {
    /**
     * Represent an Entity that cannot move.
     */
    NONE(0),
    /**
     * Represent a hero that walks by feet.
     */
    FEET(4),
    /**
     * Represents a flying hero.
     */
    FLYING(2);

    private final int range;

    MovementType(final int range) {
        this.range = range;
    }

    /**
     * Returns the enumerator corresponding to the integer passed.
     * 
     * @param x
     *            the integer passed
     * @return the enumerator value associated to the integer value
     */
    public static MovementType fromInteger(final int x) {
        switch (x) {
        case 0:
            return MovementType.NONE;
        case 1:
            return MovementType.FEET;
        case 2:
            return MovementType.FLYING;
        default:
            return MovementType.FEET;
        }
    }

    /**
     * Getter for the movement range.
     * 
     * @return the range
     */
    public int getRange() {
        return this.range;
    }
}
