package scenarios.analysers;

import engine.core.Debug;
import engine.core.p4.P4;
import engine.renderer.Dimensions;
import engine.renderer.Renderable;
import processing.core.PApplet;
import scenarios.mocks.MockCore;

import java.util.List;

public class ScenarioViewer extends MockCore {
    private final int delay;
    private boolean display = false;
    private P4 p4;
    private Dimensions dimensions;

    public ScenarioViewer(int delay, AnalyserManager data, Dimensions dimensions) {
        super(data);
        this.delay = delay;
        this.dimensions = dimensions;
    }

    public ScenarioViewer(AnalyserManager data, Dimensions dimensions) {
        this(100, data, dimensions);
    }

    public void renderTest() {
        this.p4 = new P4(this.dimensions, new Debug(false));
        PApplet.runSketch(new String[] {"Engine"}, this.p4);
        this.display = true;
    }

    @Override
    public void draw(List<Renderable> renderables) {
        super.draw(renderables);
        if (!display) {
            return;
        }
        p4.draw(renderables); // this is a custom overlaoded draw method, not p4's base draw method.
        p4.redraw();
        try {
            Thread.sleep(delay);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
