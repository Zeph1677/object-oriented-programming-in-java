package builder.entities.tiles;

public class TileFactory extends Object {
    public static Tile fromSymbol(int x, int y, char symbol) {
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
            default:
                throw new IllegalArgumentException("Unknown tile symbol: " + symbol);
        }
    }
}

