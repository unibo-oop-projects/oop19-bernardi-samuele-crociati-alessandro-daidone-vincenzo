package model.utilities;

public enum TerrainType {
    /**
     * Defines EARTH.
     */
    EARTH(0, "Earth"),
    /**
     * Defines MOUNTAIN.
     */
    MOUNTAIN(1, "Mountain"),
    /**
     * Defines WATER.
     */
    WATER(2, "Water");

    private final int terrainCode;
    private final String text;

    TerrainType(final int i, final String text) {
        this.terrainCode = i;
        this.text = text;
    }

    /**
     * Returns the enumerator corresponding to the integer passed.
     * 
     * @param x
     *            the integer passed
     * @return the enumerator value associated to the integer value
     */
    public static TerrainType fromInteger(final int x) {
        switch (x) {
        case 0:
            return TerrainType.EARTH;
        case 1:
            return TerrainType.MOUNTAIN;
        case 2:
            return TerrainType.WATER;
        default:
            return TerrainType.EARTH;
        }
    }

    /**
     * @return the terrainCode
     */
    public int getTerrainCode() {
        return this.terrainCode;
    }

    /**
     * Returns a string representation of the enumerator.
     * 
     * @return the string representing the enumerator.
     */
    @Override
    public String toString() {
        return this.text;
    }

}
