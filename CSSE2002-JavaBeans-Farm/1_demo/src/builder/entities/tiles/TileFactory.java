package builder.entities.tiles;

import builder.entities.resources.Chest;

/**
 * Factory class for creating Tile objects from map symbols.
 */
public class TileFactory extends Object {
    /**
     * Creates a Tile instance based on the given symbol.
     * @param x the x coordinate
     * @param y the y coordinate
     * @param symbol the character symbol representing the tile type
     * @return the corresponding Tile object
     * @throws IllegalArgumentException if the symbol is unknown
     */
    public static Tile fromSymbol(int x, int y, char symbol) {
        // REF: Switch-case mapping and tile instantiation logic
        switch (symbol) {
            case 'd', 'D':
                return new Dirt(x, y);
            case 't', 'T':
                Dirt tillDirt = new Dirt(x, y);
                tillDirt.till();
                return tillDirt;
            case 'w', 'W':
                return new Water(x, y);
            case 'g', 'G':
                return new Grass(x, y);
            case 'o', 'O':
                return new OreVein(x, y);
            case 'c','C':
                return new ChestVein(x, y);
            default:
                throw new IllegalArgumentException("Unknown tile symbol: " + symbol);
        }
    }
}
