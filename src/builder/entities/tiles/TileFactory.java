package builder.entities.tiles;

import com.sun.jdi.Field;

public class TileFactory extends Object{
    public static Tile fromSymbol(int x, int y, char symbol){
        switch (symbol){
            case 'd':
                return new Dirt(x, y);
            //return new Dirt(x + 16, y + 16);

            case 't':
                Dirt tillDirt = new Dirt(x, y);
                //Dirt tillDirt = new Dirt(x + 16, y + 16);;
                tillDirt.till();
                return tillDirt;

            case 'w':
                return new Water(x, y);
            //return new Water(x + 16, y + 16);

            case 'g':
                return new Grass(x, y);
            //return new Grass(x + 16, y + 16);

            case 'o':
                return new OreVein(x, y);
            //return new OreVein(x + 16, y + 16);


            default:
                throw new IllegalArgumentException();
        }
    }
}

