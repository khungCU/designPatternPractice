// Main.java - Test the Chain of Responsibility Pattern
import java.util.List;

public class Main {
    public static void main(String[] args) {
        OrderValidator validator = new OrderValidator();

        System.out.println("=== Testing Chain of Responsibility Order Validator ===\n");
        System.out.println("Chain: Auth -> Permission -> Data -> Inventory -> Credit -> Rate\n");

        // Test 1: No token (fails at AuthenticationHandler)
        Order order1 = new Order(null, List.of(), 0);
        System.out.println("Test 1 - No token:");
        System.out.println("Expected: Fails at AuthenticationHandler");
        System.out.println("Result: " + validator.validateOrder(order1));
        System.out.println();

        // Test 2: Invalid token (fails at AuthenticationHandler)
        Order order2 = new Order("invalid-token", List.of(), 0);
        System.out.println("Test 2 - Invalid token:");
        System.out.println("Expected: Fails at AuthenticationHandler");
        System.out.println("Result: " + validator.validateOrder(order2));
        System.out.println();

        // Test 3: User without permission (fails at PermissionHandler)
        Order order3 = new Order("no-permission-token",
            List.of(new Item("LAPTOP-001", 1, 999.99)), 999.99);
        System.out.println("Test 3 - No permission:");
        System.out.println("Expected: Fails at PermissionHandler");
        System.out.println("Result: " + validator.validateOrder(order3));
        System.out.println();

        // Test 4: Empty items (fails at DataValidationHandler)
        Order order4 = new Order("valid-token-123", List.of(), 100.0);
        System.out.println("Test 4 - Empty items:");
        System.out.println("Expected: Fails at DataValidationHandler");
        System.out.println("Result: " + validator.validateOrder(order4));
        System.out.println();

        // Test 5: Invalid amount (fails at DataValidationHandler)
        Order order5 = new Order("valid-token-123",
            List.of(new Item("LAPTOP-001", 1, 999.99)), -50.0);
        System.out.println("Test 5 - Invalid amount:");
        System.out.println("Expected: Fails at DataValidationHandler");
        System.out.println("Result: " + validator.validateOrder(order5));
        System.out.println();

        // Test 6: Out of stock item (fails at InventoryHandler)
        Order order6 = new Order("valid-token-123",
            List.of(new Item("KEYBOARD-012", 5, 79.99)), 399.95);
        System.out.println("Test 6 - Out of stock:");
        System.out.println("Expected: Fails at InventoryHandler");
        System.out.println("Result: " + validator.validateOrder(order6));
        System.out.println();

        // Test 7: Business user exceeds credit limit (fails at CreditLimitHandler)
        Order order7 = new Order("business-token-456",
            List.of(new Item("LAPTOP-001", 1, 999.99)), 999.99);
        System.out.println("Test 7 - Exceeds credit limit:");
        System.out.println("Expected: Fails at CreditLimitHandler");
        System.out.println("Result: " + validator.validateOrder(order7));
        System.out.println();

        // Test 8: Rate limit exceeded (fails at RateLimitHandler)
        Order order8 = new Order("business-token-456",
            List.of(new Item("MOUSE-050", 2, 29.99)), 59.98);
        System.out.println("Test 8 - Rate limit exceeded:");
        System.out.println("Expected: Fails at RateLimitHandler");
        System.out.println("Result: " + validator.validateOrder(order8));
        System.out.println();

        // Test 9: Valid order! (passes all handlers)
        Order order9 = new Order("valid-token-123",
            List.of(new Item("LAPTOP-001", 1, 999.99),
                    new Item("MOUSE-050", 2, 29.99)),
            1059.97);
        System.out.println("Test 9 - Valid order:");
        System.out.println("Expected: Passes ALL handlers -> OK");
        System.out.println("Result: " + validator.validateOrder(order9));
        System.out.println();

        // ============================================================
        // ✨ Benefits of Chain of Responsibility demonstrated:
        // ============================================================
        System.out.println("=== Pattern Benefits ===");
        System.out.println("✅ Each handler has a single responsibility");
        System.out.println("✅ Easy to add new handlers (e.g., FraudDetectionHandler)");
        System.out.println("✅ Easy to reorder the chain");
        System.out.println("✅ Each handler can be unit tested in isolation");
        System.out.println("✅ Handlers can be reused in different chains");
    }
}
