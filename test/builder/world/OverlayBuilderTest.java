package builder.world;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for OverlayBuilder class, specifically testing the anonymous classes
 * that implement SpawnerDetails, PlayerDetails, and CabbageDetails interfaces.
 */
public class OverlayBuilderTest {

    /**
     * Test SpawnerDetails anonymous class (OverlayBuilder$1)
     * Tests getX() method
     */
    @Test
    public void testSpawnerDetailsGetX() {
        String line = "x:100 y:200 duration:500";
        SpawnerDetails spawner = OverlayBuilder.extractSpawnDetailsFromLine(line);
        assertEquals(100, spawner.getX());
    }

    /**
     * Test SpawnerDetails anonymous class (OverlayBuilder$1)
     * Tests getY() method
     */
    @Test
    public void testSpawnerDetailsGetY() {
        String line = "x:150 y:250 duration:600";
        SpawnerDetails spawner = OverlayBuilder.extractSpawnDetailsFromLine(line);
        assertEquals(250, spawner.getY());
    }

    /**
     * Test SpawnerDetails anonymous class (OverlayBuilder$1)
     * Tests getDuration() method
     */
    @Test
    public void testSpawnerDetailsGetDuration() {
        String line = "x:50 y:75 duration:1000";
        SpawnerDetails spawner = OverlayBuilder.extractSpawnDetailsFromLine(line);
        assertEquals(1000, spawner.getDuration());
    }

    /**
     * Test SpawnerDetails anonymous class (OverlayBuilder$1)
     * Tests toString() method
     */
    @Test
    public void testSpawnerDetailsToString() {
        String line = "x:10 y:20 duration:30";
        SpawnerDetails spawner = OverlayBuilder.extractSpawnDetailsFromLine(line);
        String expected = "OverlayBuilder[x:10,y:20,duration:30]";
        assertEquals(expected, spawner.toString());
    }

    /**
     * Test SpawnerDetails with different values
     */
    @Test
    public void testSpawnerDetailsWithZeroValues() {
        String line = "x:0 y:0 duration:0";
        SpawnerDetails spawner = OverlayBuilder.extractSpawnDetailsFromLine(line);
        assertEquals(0, spawner.getX());
        assertEquals(0, spawner.getY());
        assertEquals(0, spawner.getDuration());
    }

    /**
     * Test SpawnerDetails with large values
     */
    @Test
    public void testSpawnerDetailsWithLargeValues() {
        String line = "x:999 y:888 duration:7777";
        SpawnerDetails spawner = OverlayBuilder.extractSpawnDetailsFromLine(line);
        assertEquals(999, spawner.getX());
        assertEquals(888, spawner.getY());
        assertEquals(7777, spawner.getDuration());
        assertTrue(spawner.toString().contains("999"));
        assertTrue(spawner.toString().contains("888"));
        assertTrue(spawner.toString().contains("7777"));
    }

    /**
     * Test PlayerDetails anonymous class (OverlayBuilder$2)
     * Tests getX() method
     */
    @Test
    public void testPlayerDetailsGetX() {
        String line = "x:300 y:400 coins:50 food:100";
        PlayerDetails player = OverlayBuilder.extractPlayerDetailsFromLine(line);
        assertEquals(300, player.getX());
    }

    /**
     * Test PlayerDetails anonymous class (OverlayBuilder$2)
     * Tests getY() method
     */
    @Test
    public void testPlayerDetailsGetY() {
        String line = "x:350 y:450 coins:60 food:110";
        PlayerDetails player = OverlayBuilder.extractPlayerDetailsFromLine(line);
        assertEquals(450, player.getY());
    }

    /**
     * Test PlayerDetails anonymous class (OverlayBuilder$2)
     * Tests getStartingCoins() method
     */
    @Test
    public void testPlayerDetailsGetStartingCoins() {
        String line = "x:100 y:200 coins:75 food:150";
        PlayerDetails player = OverlayBuilder.extractPlayerDetailsFromLine(line);
        assertEquals(75, player.getStartingCoins());
    }

    /**
     * Test PlayerDetails anonymous class (OverlayBuilder$2)
     * Tests getStartingFood() method
     */
    @Test
    public void testPlayerDetailsGetStartingFood() {
        String line = "x:100 y:200 coins:80 food:160";
        PlayerDetails player = OverlayBuilder.extractPlayerDetailsFromLine(line);
        assertEquals(160, player.getStartingFood());
    }

    /**
     * Test PlayerDetails anonymous class (OverlayBuilder$2)
     * Tests toString() method
     */
    @Test
    public void testPlayerDetailsToString() {
        String line = "x:10 y:20 coins:30 food:40";
        PlayerDetails player = OverlayBuilder.extractPlayerDetailsFromLine(line);
        String expected = "OverlayBuilder[x:10,y:20,coins:30,food:40]";
        assertEquals(expected, player.toString());
    }

    /**
     * Test PlayerDetails with zero values
     */
    @Test
    public void testPlayerDetailsWithZeroValues() {
        String line = "x:0 y:0 coins:0 food:0";
        PlayerDetails player = OverlayBuilder.extractPlayerDetailsFromLine(line);
        assertEquals(0, player.getX());
        assertEquals(0, player.getY());
        assertEquals(0, player.getStartingCoins());
        assertEquals(0, player.getStartingFood());
    }

    /**
     * Test PlayerDetails with all methods
     */
    @Test
    public void testPlayerDetailsAllMethods() {
        String line = "x:500 y:600 coins:123 food:456";
        PlayerDetails player = OverlayBuilder.extractPlayerDetailsFromLine(line);
        assertEquals(500, player.getX());
        assertEquals(600, player.getY());
        assertEquals(123, player.getStartingCoins());
        assertEquals(456, player.getStartingFood());
        assertTrue(player.toString().contains("500"));
        assertTrue(player.toString().contains("600"));
        assertTrue(player.toString().contains("123"));
        assertTrue(player.toString().contains("456"));
    }

    /**
     * Test CabbageDetails anonymous class (OverlayBuilder$3)
     * Tests getX() method
     */
    @Test
    public void testCabbageDetailsGetX() {
        String line = "x:700 y:800";
        CabbageDetails cabbage = OverlayBuilder.extractCabbageDetailsFromLine(line);
        assertEquals(700, cabbage.getX());
    }

    /**
     * Test CabbageDetails anonymous class (OverlayBuilder$3)
     * Tests getY() method
     */
    @Test
    public void testCabbageDetailsGetY() {
        String line = "x:750 y:850";
        CabbageDetails cabbage = OverlayBuilder.extractCabbageDetailsFromLine(line);
        assertEquals(850, cabbage.getY());
    }

    /**
     * Test CabbageDetails anonymous class (OverlayBuilder$3)
     * Tests toString() method
     */
    @Test
    public void testCabbageDetailsToString() {
        String line = "x:10 y:20";
        CabbageDetails cabbage = OverlayBuilder.extractCabbageDetailsFromLine(line);
        String expected = "OverlayBuilder[x:10,y:20]";
        assertEquals(expected, cabbage.toString());
    }

    /**
     * Test CabbageDetails with zero values
     */
    @Test
    public void testCabbageDetailsWithZeroValues() {
        String line = "x:0 y:0";
        CabbageDetails cabbage = OverlayBuilder.extractCabbageDetailsFromLine(line);
        assertEquals(0, cabbage.getX());
        assertEquals(0, cabbage.getY());
    }

    /**
     * Test CabbageDetails with large values
     */
    @Test
    public void testCabbageDetailsWithLargeValues() {
        String line = "x:9999 y:8888";
        CabbageDetails cabbage = OverlayBuilder.extractCabbageDetailsFromLine(line);
        assertEquals(9999, cabbage.getX());
        assertEquals(8888, cabbage.getY());
        assertTrue(cabbage.toString().contains("9999"));
        assertTrue(cabbage.toString().contains("8888"));
    }

    /**
     * Test CabbageDetails all methods together
     */
    @Test
    public void testCabbageDetailsAllMethods() {
        String line = "x:555 y:666";
        CabbageDetails cabbage = OverlayBuilder.extractCabbageDetailsFromLine(line);
        assertEquals(555, cabbage.getX());
        assertEquals(666, cabbage.getY());
        String str = cabbage.toString();
        assertNotNull(str);
        assertFalse(str.isEmpty());
        assertTrue(str.contains("555"));
        assertTrue(str.contains("666"));
    }

    // ========== New tests to cover getSection and string-parsing helpers ==========

    @Test
    public void testGetSectionParsesSpawnerSection() throws Exception {
        String contents = ":eagleSpawner:\n" +
                "x:1 y:2 duration:3\n" +
                "end;\n";
        java.util.List<String> sec = OverlayBuilder.getSection("eagleSpawner", contents);
        assertEquals(1, sec.size());
        assertEquals("x:1 y:2 duration:3", sec.get(0));
    }

    @Test
    public void testGetSectionThrowsWhenMissing() {
        String contents = ":other:\nend;\n";
        try {
            OverlayBuilder.getSection("eagleSpawner", contents);
            fail("Expected IOException for missing section");
        } catch (java.io.IOException expected) {
            // pass
        }
    }

    @Test
    public void testGetEagleSpawnDetailsFromString() throws Exception {
        String contents = ":eagleSpawner:\n" +
                "x:10 y:20 duration:30\n" +
                "x:40 y:50 duration:60\n" +
                "end;\n";
        java.util.List<SpawnerDetails> list = OverlayBuilder.getEagleSpawnDetailsFromString(contents);
        assertEquals(2, list.size());
        assertEquals(10, list.get(0).getX());
        assertEquals(20, list.get(0).getY());
        assertEquals(30, list.get(0).getDuration());
        assertEquals(40, list.get(1).getX());
        assertEquals(50, list.get(1).getY());
        assertEquals(60, list.get(1).getDuration());
    }

    @Test
    public void testGetPlayerDetailsFromFile() throws Exception {
        String contents = ":chickenFarmer:\n" +
                "x:7 y:8 coins:9 food:10\n" +
                "end;\n";
        PlayerDetails pd = OverlayBuilder.getPlayerDetailsFromFile(contents);
        assertEquals(7, pd.getX());
        assertEquals(8, pd.getY());
        assertEquals(9, pd.getStartingCoins());
        assertEquals(10, pd.getStartingFood());
    }
}

