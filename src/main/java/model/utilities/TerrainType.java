package model.utilities;

public enum TerrainType {
    /**
     * Defines EARTH.
     */
    EARTH(0),
    /**
     * Defines MOUNTAIN.
     */
    MOUNTAIN(1),
    /**
     * Defines WATER.
     */
    WATER(2);

    private final int terrainCode;

    TerrainType(final int i) {
        this.terrainCode = i;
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
}
