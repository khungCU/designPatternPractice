// OrderValidator.java
import java.util.HashMap;
import java.util.Map;

/**
 * SMELLY CODE - This class violates several design principles:
 * 
 * PROBLEM 1: Single Responsibility Principle (SRP) Violation
 * - This one class handles: authentication, permission, data validation,
 *   inventory check, credit limit check, and rate limiting
 * - Each of these is a separate concern!
 * 
 * PROBLEM 2: Open/Closed Principle (OCP) Violation
 * - To add new validation (e.g., fraud detection), we must MODIFY this class
 * - We should be able to EXTEND without modifying existing code
 * 
 * PROBLEM 3: Rigid and Inflexible
 * - Cannot reorder validations without rewriting method
 * - Cannot skip validations for different scenarios
 * - Cannot reuse individual validations elsewhere
 * 
 * PROBLEM 4: Hard to Test
 * - Must test entire method even if only one validation changes
 * - Cannot unit test individual validations in isolation
 * 
 * PROBLEM 5: Code Duplication Risk
 * - If another class needs similar validation, code gets copied
 * - Changes must be made in multiple places
 */

public class OrderValidator {

    private Map<String, User> tokenToUser = new HashMap<>();
    private Map<String, Integer> inventory = new HashMap<>();
    private Map<String, Integer> orderCountLastHour = new HashMap<>();

    public OrderValidator() {
        User normalUser = new User("user1", "PERSONAL", 0);
        normalUser.addPermission("CREATE_ORDER");
        tokenToUser.put("valid-token-123", normalUser);

        User businessUser = new User("user2", "BUSINESS", 500.0);
        businessUser.addPermission("CREATE_ORDER");
        tokenToUser.put("business-token-456", businessUser);

        User noPermissionUser = new User("user3", "PERSONAL", 0);
        tokenToUser.put("no-permission-token", noPermissionUser);

        inventory.put("LAPTOP-001", 10);
        inventory.put("MOUSE-050", 100);
        inventory.put("KEYBOARD-012", 0);

        orderCountLastHour.put("user1", 5);
        orderCountLastHour.put("user2", 101);
        orderCountLastHour.put("user3", 0);
    }

    /**
     * GIANT METHOD that does too many things!
     * 
     * Chain of Responsibility would split this into separate handlers:
     * - AuthenticationHandler
     * - PermissionHandler
     * - DataValidationHandler
     * - InventoryHandler
     * - CreditLimitHandler
     * - RateLimitHandler
     */
    public String validateOrder(Order order) {

        // ============================================================
        // VALIDATION 1: Authentication Check
        // SMELL: This should be its own handler class
        // WHY: Authentication logic might change independently
        //      (e.g., add OAuth, JWT validation, etc.)
        // ============================================================
        if (order.getUserToken() == null || order.getUserToken().isEmpty()) {
            return "Error: User not authenticated";
        }
        if (!isValidToken(order.getUserToken())) {
            return "Error: Invalid authentication token";
        }

        // ============================================================
        // VALIDATION 2: Permission Check
        // SMELL: This should be its own handler class
        // WHY: Permission rules change frequently
        //      Different endpoints need different permissions
        //      Admin users might skip this entirely
        // ============================================================
        User user = getUserFromToken(order.getUserToken());
        if (!user.hasPermission("CREATE_ORDER")) {
            return "Error: User lacks permission to create orders";
        }

        // ============================================================
        // VALIDATION 3: Data Validation
        // SMELL: This should be its own handler class
        // WHY: Business rules for valid orders change often
        //      Different order types have different rules
        //      Could add: max items, min amount, valid currencies, etc.
        // ============================================================
        if (order.getItems() == null || order.getItems().isEmpty()) {
            return "Error: Order must have at least one item";
        }
        if (order.getTotalAmount() <= 0) {
            return "Error: Invalid order amount";
        }

        // ============================================================
        // VALIDATION 4: Inventory Check
        // SMELL: This should be its own handler class
        // WHY: Inventory system might be external service
        //      Some orders (pre-orders) skip inventory check
        //      Logic could become complex (reservations, backorders)
        // ============================================================
        for (Item item : order.getItems()) {
            if (!hasEnoughStock(item.getProductId(), item.getQuantity())) {
                return "Error: Insufficient stock for product " + item.getProductId();
            }
        }

        // ============================================================
        // VALIDATION 5: Credit Limit Check
        // SMELL: This should be its own handler class
        // WHY: Only applies to BUSINESS accounts
        //      Personal accounts don't need this at all
        //      Credit rules are complex (payment terms, history, etc.)
        // ============================================================
        if (user.getAccountType().equals("BUSINESS")) {
            if (order.getTotalAmount() > user.getCreditLimit()) {
                return "Error: Order exceeds credit limit";
            }
        }

        // ============================================================
        // VALIDATION 6: Rate Limiting
        // SMELL: This should be its own handler class
        // WHY: Rate limits differ by user tier (free vs premium)
        //      Might want different limits for different operations
        //      Could be moved to API gateway level entirely
        // ============================================================
        if (getOrderCountLastHour(user.getId()) > 100) {
            return "Error: Too many orders. Please try again later";
        }

        return "OK";
    }

    private boolean isValidToken(String token) {
        return tokenToUser.containsKey(token);
    }

    public User getUserFromToken(String token) {
        return tokenToUser.get(token);
    }

    public boolean hasEnoughStock(String productId, int quantity) {
        Integer stock = inventory.get(productId);
        return stock != null && stock >= quantity;
    }

    public int getOrderCountLastHour(String userId) {
        return orderCountLastHour.getOrDefault(userId, 0);
    }
}
