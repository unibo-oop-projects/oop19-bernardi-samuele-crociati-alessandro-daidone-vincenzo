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
     * @return the terrainCode
     */
    public int getTerrainCode() {
        return this.terrainCode;
    }
}
