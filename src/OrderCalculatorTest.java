import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderCalculatorTest {

    @Test
    void testCalcOrderTotal() {
        String order = "Soup_bouyabese:20, Soup_bouyabese:20, " +
                "Machete_steak:100, Coffee_espresso:10, Croisan:12";

        int expected = 20 + 20 + 100 + 10 + 12;

        int actual = OrderCalculator.calcOrderTotal(order);

        assertEquals(expected, actual);
    }

    @Test
    void testSingleItem() {
        String order = "Tea:5";
        assertEquals(5, OrderCalculator.calcOrderTotal(order));
    }

    @Test
    void testNoSpaces() {
        String order = "Tea:5,Coffee:10,Cake:15";
        assertEquals(30, OrderCalculator.calcOrderTotal(order));
    }

    @Test
    void testMessyFormatting() {
        String order = "Tea:5 ,  Coffee:10 ,Cake:15   ,   Juice:20";
        assertEquals(50, OrderCalculator.calcOrderTotal(order));
    }

    @Test
    void testZeroPrice() {
        String order = "Water:0, Bread:0, Air:0";
        assertEquals(0, OrderCalculator.calcOrderTotal(order));
    }

    @Test
    void testEmptyOrder() {
        String order = "";
        assertEquals(0, OrderCalculator.calcOrderTotal(order));
    }
}