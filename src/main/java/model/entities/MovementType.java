/**
 * 
 */
package model.entities;

import model.utilities.TerrainType;

/**
 * Enumeration that represents how the hero moves.
 */
public enum MovementType {
    /**
     * Represents an Entity that cannot move.
     */
    NONE(0),
    /**
     * Represents a hero that walks by feet.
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
     * 
     * @param terrainType
     *            the terrain type
     * @return can step on terrain type
     */
    public boolean canStepOn(final TerrainType terrainType) {
        if (this.equals(MovementType.FLYING)) {
            return true;
        } else if (this.equals(MovementType.FEET)) {
            return terrainType.equals(TerrainType.EARTH);
        }
        return false;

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
