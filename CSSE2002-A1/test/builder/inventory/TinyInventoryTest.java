package builder.inventory;
import builder.inventory.TinyInventory;
import builder.inventory.items.Item;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class TinyInventoryTest {
    private Inventory inventory;

    @Before
    public void setUp() {
        inventory = new TinyInventory(5);
    }

    @Test
    public void testCapacity() {
        assertEquals(5, inventory.getCapacity());
        Inventory inv10 = new TinyInventory(10);
        assertEquals(10, inv10.getCapacity());
    }

    @Test
    public void testSetAndGetItem() {
        Item hoe = new builder.inventory.items.Hoe();
        inventory.setItem(0, hoe);
        assertEquals(hoe, inventory.getItem(0));
        assertNull(inventory.getItem(1));
    }

    @Test
    public void testSetActiveSlotAndGetHolding() {
        Item hoe = new builder.inventory.items.Hoe();
        Item bucket = new builder.inventory.items.Bucket();
        inventory.setItem(0, hoe);
        inventory.setItem(1, bucket);
        inventory.setActiveSlot(1);
        assertEquals(1, inventory.getActiveSlot());
        assertEquals(bucket, inventory.getHolding());
        inventory.setActiveSlot(0);
        assertEquals(hoe, inventory.getHolding());
    }

    @Test
    public void testAddAndGetCoins() {
        assertEquals(0, inventory.getCoins());
        inventory.addCoins(5);
        assertEquals(5, inventory.getCoins());
        inventory.addCoins(-3);
        assertEquals(2, inventory.getCoins());
        inventory.addCoins(-5);
        assertEquals(0, inventory.getCoins());
    }

    @Test
    public void testAddAndGetFood() {
        assertEquals(0, inventory.getFood());
        inventory.addFood(7);
        assertEquals(7, inventory.getFood());
        inventory.addFood(-2);
        assertEquals(5, inventory.getFood());
        inventory.addFood(-10);
        assertEquals(0, inventory.getFood());
    }

    @Test
    public void testNullItemHandling() {
        assertNull(inventory.getItem(0));
        assertNull(inventory.getHolding());
        inventory.setActiveSlot(2);
        assertNull(inventory.getHolding());
    }

    @Test(expected = AssertionError.class)
    public void testSetItemInvalidSlotLow() {
        inventory.setItem(-1, new builder.inventory.items.Hoe());
    }

    @Test(expected = AssertionError.class)
    public void testSetItemInvalidSlotHigh() {
        inventory.setItem(5, new builder.inventory.items.Hoe());
    }

    @Test(expected = AssertionError.class)
    public void testSetActiveSlotInvalidLow() {
        inventory.setActiveSlot(-1);
    }

    @Test(expected = AssertionError.class)
    public void testSetActiveSlotInvalidHigh() {
        inventory.setActiveSlot(5);
    }

}