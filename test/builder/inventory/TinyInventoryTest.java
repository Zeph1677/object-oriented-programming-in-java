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

//    @Test

}