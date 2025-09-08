import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

// AI-generated test class based on the SchoolPurchaseSystem implementation
class SchoolPurchaseSystemTest {

    private Material material;
    private MaterialWithDiscount materialWithDiscount;

    // AI-generated setup method to initialize test objects
    @BeforeEach
    void setUp() {
        material = new Material("Notebook", 2.50, 10);
        materialWithDiscount = new MaterialWithDiscount("Pencil", 1.00, 20, 10.0);
    }

    // AI-generated test for basic material total calculation
    @Test
    void testMaterialCalculateTotal() {
        double expectedTotal = 2.50 * 10; // price * quantity
        double actualTotal = material.calculateTotal();

        assertEquals(expectedTotal, actualTotal, 0.001, "Basic material total calculation should be correct");
    }

    // AI-generated test for discounted material total calculation
    @Test
    void testMaterialWithDiscountCalculateTotal() {
        double discountedPrice = 1.00 * (1 - 10.0/100); // price with 10% discount
        double expectedTotal = discountedPrice * 20; // discounted price * quantity
        double actualTotal = materialWithDiscount.calculateTotal();

        assertEquals(expectedTotal, actualTotal, 0.001, "Discounted material total calculation should be correct");
    }

    // AI-generated test for discount application verification
    @Test
    void testMaterialWithDiscountDiscountApplication() {
        double originalTotal = 1.00 * 20; // original price without discount
        double discountedTotal = materialWithDiscount.calculateTotal();

        assertTrue(discountedTotal < originalTotal, "Discounted total should be less than original total");
        assertEquals(18.0, discountedTotal, 0.001, "10% discount on $1.00 for 20 items should be $18.00");
    }
}