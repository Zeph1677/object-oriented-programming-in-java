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
import scenarios.analysers.LetterAnalyser;
import scenarios.analysers.RenderableAnalyser;
import scenarios.analysers.ScenarioViewer;
import scenarios.details.ScenarioDetails;
import scenarios.mocks.MockEngineState;

import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

// steal from player until they hit 50 coins then stop
public class EagleStealIfGreedyTest {
    private static final int SIZE = 400;
    private static final int TILES_PER_ROW = 5;
    private static final int TICKS = 200;
    private static final Dimensions dimensions = new TileGrid(TILES_PER_ROW, SIZE);
    private AnalyserManager data;

    @Before
    public void setUp() throws IOException, WorldLoadException {
        ScenarioDetails details = new ScenarioDetails(
                dimensions.tileToPixel(2),
                dimensions.tileToPixel(2),
                60, 60);
        details.addEagleSpawner(dimensions.tileToPixel(3), dimensions.tileToPixel(3), 10);
        final Game game =
                new JavaBeanFarm(
                        dimensions,
                        new FileReader("resources/testmaps/simple.map"),
                        details.toReader());

        data = new AnalyserManager();
        ScenarioViewer core = new ScenarioViewer(50, data, dimensions);
        // Uncomment the below line to see the test scenario run
//        core.renderTest();

        Engine engine = new Engine(game, dimensions, core);
        MockEngineState state = new MockEngineState(dimensions);
        for (int i = 0; i < TICKS; i += 1) {
            state = state.withFrame(i);
            core.setState(state);
            engine.tick();
        }
    }

    @Test
    public void onlyExpectedLetters() {
        // starts at 60 food, expecting to see 60, 57, 54, 51, 48
        String[] expectedNumbers = {"6", "0", "5", "7", "5", "4", "5", "1", "4", "8"};
        for (final RenderableAnalyser renderableAnalyzer : data.getBySpriteGroup("letter")) {
            LetterAnalyser digit = new LetterAnalyser(renderableAnalyzer);
            boolean isValid = false;
            for (String valid : expectedNumbers) {
                if (digit.is(valid)) {
                    isValid = true;
                }
            }
            String label = digit.getFirstFrame().getSprite().getLabel();
            assertTrue("Expecting to only see 60, 57, 54, 51, 48, found: " + label, isValid);
        }
    }

    @Test
    public void allExpectedLetters() {
        // starts at 60 food, expecting to see 60, 57, 54, 51, 48
        String[] expectedNumbers = {"6", "0", "5", "7", "5", "4", "5", "1", "4", "8"};
        Set<String> foundNumbers = new LinkedHashSet<>();
        for (final RenderableAnalyser renderableAnalyzer : data.getBySpriteGroup("letter")) {
            LetterAnalyser digit = new LetterAnalyser(renderableAnalyzer);
            for (String number : "0123456789".split("")) {
                if (digit.is(number)) {
                    if (!foundNumbers.contains(number)) {
                        foundNumbers.add(number);
                    }
                }
            }
        }
        assertEquals("Expecting 60, 57, 54, 51, 48", new LinkedHashSet<>(List.of(expectedNumbers)), foundNumbers);
    }
}
