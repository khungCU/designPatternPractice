// Main.java - Test the smelly code
import java.util.List;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        OrderValidator validator = new OrderValidator();

        System.out.println("=== Testing Smelly Order Validator ===\n");

        // Test 1: No token
        Order order1 = new Order(null, List.of(), 0);
        System.out.println("Test 1 - No token:");
        System.out.println("Result: " + validator.validateOrder(order1));
        System.out.println();

        // Test 2: Invalid token
        Order order2 = new Order("invalid-token", List.of(), 0);
        System.out.println("Test 2 - Invalid token:");
        System.out.println("Result: " + validator.validateOrder(order2));
        System.out.println();

        // Test 3: User without permission
        Order order3 = new Order("no-permission-token", 
            List.of(new Item("LAPTOP-001", 1, 999.99)), 999.99);
        System.out.println("Test 3 - No permission:");
        System.out.println("Result: " + validator.validateOrder(order3));
        System.out.println();

        // Test 4: Empty items
        Order order4 = new Order("valid-token-123", List.of(), 100.0);
        System.out.println("Test 4 - Empty items:");
        System.out.println("Result: " + validator.validateOrder(order4));
        System.out.println();

        // Test 5: Invalid amount
        Order order5 = new Order("valid-token-123", 
            List.of(new Item("LAPTOP-001", 1, 999.99)), -50.0);
        System.out.println("Test 5 - Invalid amount:");
        System.out.println("Result: " + validator.validateOrder(order5));
        System.out.println();

        // Test 6: Out of stock item
        Order order6 = new Order("valid-token-123",
            List.of(new Item("KEYBOARD-012", 5, 79.99)), 399.95);
        System.out.println("Test 6 - Out of stock:");
        System.out.println("Result: " + validator.validateOrder(order6));
        System.out.println();

        // Test 7: Business user exceeds credit limit
        Order order7 = new Order("business-token-456",
            List.of(new Item("LAPTOP-001", 1, 999.99)), 999.99);
        System.out.println("Test 7 - Exceeds credit limit:");
        System.out.println("Result: " + validator.validateOrder(order7));
        System.out.println();

        // Test 8: Rate limit exceeded
        Order order8 = new Order("business-token-456",
            List.of(new Item("MOUSE-050", 2, 29.99)), 59.98);
        System.out.println("Test 8 - Rate limit exceeded:");
        System.out.println("Result: " + validator.validateOrder(order8));
        System.out.println();

        // Test 9: Valid order!
        Order order9 = new Order("valid-token-123",
            List.of(new Item("LAPTOP-001", 1, 999.99), 
                    new Item("MOUSE-050", 2, 29.99)), 
            1059.97);
        System.out.println("Test 9 - Valid order:");
        System.out.println("Result: " + validator.validateOrder(order9));
    }
}