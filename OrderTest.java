package DessertShop;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

public class OrderTest {

    @Test
    public void testAddItem() {
        Order order = new Order();
        DessertItem candy = new Candy("Chocolate Bar", 2.0, 1.5);
        DessertItem cookie = new Cookie("Chocolate Chip", 12, 3.99);

        order.addItem(candy);
        order.addItem(cookie);

        assertEquals(2, order.orderSize());
        assertEquals(2.0, ((Candy) order.getOrderList().get(0)).getCandyWeight());
    }

    @Test
    public void testAddSameItemCandy() {
        Order order = new Order();
        DessertItem candy1 = new Candy("Chocolate Bar", 2.0, 1.5);
        DessertItem candy2 = new Candy("Chocolate Bar", 1.0, 1.5);

        order.addItem(candy1);
        order.addItem(candy2);

        assertEquals(1, order.orderSize());
        assertEquals(3.0, ((Candy) order.getOrderList().get(0)).getCandyWeight());
    }

    @Test
    public void testAddSameItemCookie() {
        Order order = new Order();
        DessertItem cookie1 = new Cookie("Oatmeal", 10, 3.5);
        DessertItem cookie2 = new Cookie("Oatmeal", 5, 3.5);

        order.addItem(cookie1);
        order.addItem(cookie2);

        assertEquals(1, order.orderSize());
        assertEquals(15, ((Cookie) order.getOrderList().get(0)).getCookieQty());
    }

    @Test
    public void testOrderCost() {
        Order order = new Order();
        DessertItem candy = new Candy("Chocolate Bar", 2.0, 1.5);  // 2.0 pounds * $1.5/pound = $3.0
        DessertItem cookie = new Cookie("Chocolate Chip", 12, 0.5); // 12 cookies * $0.5/cookie = $6.0

        order.addItem(candy);
        order.addItem(cookie);

        double expectedCost = 3.0 + 6.0;
        assertEquals(expectedCost, order.orderCost(), 0.01);
    }

    @Test
    public void testOrderTax() {
        Order order = new Order();
        DessertItem candy = new Candy("Gummy Bears", 3.0, 2.0);  // Cost = $6.0
        DessertItem cookie = new Cookie("Shortbread", 10, 0.75);  // Cost = $7.5

        order.addItem(candy);
        order.addItem(cookie);

        // Assume tax is applied to each item's cost
        double expectedTax = candy.calculateTax() + cookie.calculateTax();
        assertEquals(expectedTax, order.orderTax(), 0.01);
    }

    @Test
    public void testRemoveItem() {
        Order order = new Order();
        DessertItem candy = new Candy("Chocolate Bar", 2.0, 1.5);
        DessertItem cookie = new Cookie("Sugar Cookie", 10, 2.5);

        order.addItem(candy);
        order.addItem(cookie);

        // Implementing a remove item feature for this test (you'll need to add this in your Order class)
        assertTrue(order.removeItem(candy));  // Assume removeItem() method exists in Order
        assertEquals(1, order.orderSize());
    }

    @Test
    public void testOrderToString() {
        Order order = new Order();
        DessertItem candy = new Candy("Chocolate Bar", 2.0, 1.5);
        DessertItem cookie = new Cookie("Macadamia Nut", 12, 4.0);

        order.addItem(candy);
        order.addItem(cookie);

        String receipt = order.toString();
        assertTrue(receipt.contains("Chocolate Bar"));
        assertTrue(receipt.contains("Macadamia Nut"));
    }
}