package builder.ui;

import engine.art.sprites.Sprite;
import engine.renderer.Renderable;

public class FloatingSprite implements Renderable {

    private final int x;
    private final int y;
    private final Sprite sprite;

    public FloatingSprite(int x, int y, Sprite sprite) {
        this.x = x;
        this.y = y;
        this.sprite = sprite;
    }

    @Override
    public int getX() {
        return x;
    }

    @Override
    public int getY() {
        return y;
    }

    @Override
    public Sprite getSprite() {
        return sprite;
    }
}
