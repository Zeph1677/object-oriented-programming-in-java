package builder.entities.resources;

import builder.GameState;
import builder.entities.Usable;
import builder.inventory.items.Item;
import builder.inventory.items.Jackhammer;
import builder.player.Player;
import builder.ui.SpriteGallery;
import engine.EngineState;
import engine.art.sprites.SpriteGroup;
import engine.game.Entity;

public class Chest extends Entity implements Usable{

    private SpriteGroup sprite = SpriteGallery.chest;

    private int original = 40;

    private int value;

    private boolean opened;
    private boolean destroyed;

    public Chest(int x, int y){
        super(x,y);
        this.value = this.original;
        setSprite(sprite.getSprite("default"));
    }

    @Override
    public void tick(EngineState state) {
        setSprite(sprite.getSprite("default"));
        if(!opened && !destroyed){
            setSprite(sprite.getSprite("closed"));
        } else {
            setSprite(sprite.getSprite("open"));
        }
    }

    @Override
    public void use(EngineState state, GameState game) {
        Player player = game.getPlayer();
        int tick = state.currentTick();
//        if(player.getX() == chest.getX() && player.getY() == chest.getY())


        int harvested =this.value;

        if(!opened && !destroyed){
            game.getInventory().addCoins(harvested);
        }else{return; }

        if (tick > 0) {
            this.opened = true;
            this.destroyed = false;
        }
    }
}
