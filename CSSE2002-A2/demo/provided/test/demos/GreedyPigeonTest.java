package demos;

import builder.JavaBeanFarm;
import builder.world.WorldLoadException;
import engine.Engine;
import engine.game.Game;
import engine.renderer.Dimensions;
import engine.renderer.TileGrid;
import org.junit.Before;
import org.junit.Test;
import scenarios.analysers.AnalyserManager;
import scenarios.analysers.RenderableAnalyser;
import scenarios.analysers.ScenarioViewer;
import scenarios.details.ScenarioDetails;
import scenarios.mocks.MockEngineState;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class GreedyPigeonTest {
    private static final int SIZE = 400;
    private static final int TILES_PER_ROW = 5;
    private static final int TICKS = 100;
    private static final Dimensions dimensions = new TileGrid(TILES_PER_ROW, SIZE);
    private AnalyserManager data;

    @Before
    public void setUp() throws IOException, WorldLoadException {
        ScenarioDetails details = new ScenarioDetails(
                dimensions.tileToPixel(2),
                dimensions.tileToPixel(3),
                3, 0);
        details.addCabbage(dimensions.tileToPixel(1), dimensions.tileToPixel(1));
        details.addCabbage(dimensions.tileToPixel(1), dimensions.tileToPixel(2));
        details.addCabbage(dimensions.tileToPixel(2), dimensions.tileToPixel(1));
        details.addCabbage(dimensions.tileToPixel(2), dimensions.tileToPixel(2));
        details.addPigeonSpawner(dimensions.tileToPixel(3), dimensions.tileToPixel(3), 40);
        final Game game =
                new JavaBeanFarm(
                        dimensions,
                        new FileReader("resources/testmaps/simple.map"),
                        details.toReader());

        data = new AnalyserManager();
        final ScenarioViewer core = new ScenarioViewer(50, data, dimensions);
        // Uncomment the below line to see the test scenario run
//        core.renderTest();

        final Engine engine = new Engine(game, dimensions, core);
        MockEngineState state = new MockEngineState(dimensions);
        for (int i = 0; i < TICKS; i += 1) {
            state = state.withFrame(i);
            core.setState(state);
            engine.tick();
        }
    }

    @Test
    public void totalPigeons() {
        int pigeonsLongerThan2Ticks = 0;
        // count how many pigeons existed for more than 2 ticks
        for (RenderableAnalyser analyser : data.getBySpriteGroup("pigeon")) {
            if (analyser.getFrames().size() > 2) {
                pigeonsLongerThan2Ticks++;
            }
        }
        // the one pigeon will collect all cabbages therefore assert one lasted for a non-trivial time
        assertEquals(1, pigeonsLongerThan2Ticks);
    }

    @Test
    public void allCabbagesStolen() {
        for (RenderableAnalyser analyser : data.getBySpriteGroup("cabbage")) {
            int removedTick = analyser.getFrames().getLast().getFrame();
            assertTrue(removedTick < TICKS - 2);
        }
    }
}
