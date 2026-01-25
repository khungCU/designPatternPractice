// OrderValidator.java
import java.util.HashMap;
import java.util.Map;

// ⭐ [Chain of Responsibility Pattern] - Handler Interface
// Defines the contract for all handlers in the chain
interface ValidationHandler {
    // 🎯 Set the next handler in the chain (returns handler for fluent API)
    ValidationHandler setNext(ValidationHandler next);

    // 🎯 Handle the validation request
    String handle(ValidationContext context);
}

// ⭐ [Chain of Responsibility Pattern] - Request/Context Object
//
// PURPOSE: Acts as a "messenger bag" that travels through the entire chain.
//
// WHY DO WE NEED THIS?
// 1. SHARED DATA: Multiple handlers need access to the same data (Order, User)
//    - AuthenticationHandler looks up User from token and stores it here
//    - PermissionHandler, CreditLimitHandler, RateLimitHandler all need that User
//    - Without context, we'd have to pass many parameters or repeat lookups
//
// 2. ACCUMULATED STATE: Early handlers can enrich data for later handlers
//    - AuthenticationHandler finds User -> stores in context
//    - Later handlers just call context.getUser() instead of looking up again
//
// 3. DECOUPLING: Handlers don't need to know about each other
//    - Each handler just reads/writes to context
//    - If we add new data, we update Context, not every handler signature
//
//   ┌─────────────┐    ┌─────────────┐    ┌─────────────┐    ┌─────────────┐            
//   │    Auth     │───▶│ Permission  │───▶│    Data     │───▶│  Inventory  │──▶ ...     
//   │  Checkpoint │    │ Checkpoint  │    │ Checkpoint  │    │ Checkpoint  │            
//   └─────────────┘    └─────────────┘    └─────────────┘    └─────────────┘            
//          │                  │                  │                  │                   
//          ▼                  ▼                  ▼                  ▼                   
//      ┌───────────────────────────────────────────────────────────────┐                
//      │                    ValidationContext                          │                
//      │  (the "mail" carrying Order, User, and any accumulated data)  │                
//      └───────────────────────────────────────────────────────────────┘            
//
class ValidationContext {
    private Order order;
    private User user;
    private OrderValidator validator; // For accessing shared services

    public ValidationContext(Order order, OrderValidator validator) {
        this.order = order;
        this.validator = validator;
    }

    public Order getOrder() { return order; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public OrderValidator getValidator() { return validator; }
}

// ⭐ [Chain of Responsibility Pattern] - Base Handler
// Provides default chaining behavior - each concrete handler extends this
abstract class BaseValidationHandler implements ValidationHandler {
    // ✨ Reference to the next handler in the chain
    protected ValidationHandler nextHandler;

    @Override
    public ValidationHandler setNext(ValidationHandler next) {
        this.nextHandler = next;
        return next; // Return next for fluent chaining
    }

    // ✨ Default behavior: pass to next handler if validation passes
    protected String passToNext(ValidationContext context) {
        if (nextHandler != null) {
            return nextHandler.handle(context);
        }
        return "OK"; // End of chain, all validations passed
    }
}

// ⭐ [Chain of Responsibility Pattern] - Concrete Handler 1
// 🎯 Single Responsibility: Only handles authentication
class AuthenticationHandler extends BaseValidationHandler {
    @Override
    public String handle(ValidationContext context) {
        Order order = context.getOrder();

        // Check if token exists
        if (order.getUserToken() == null || order.getUserToken().isEmpty()) {
            return "Error: User not authenticated";
        }

        // Check if token is valid
        User user = context.getValidator().getUserFromToken(order.getUserToken());
        if (user == null) {
            return "Error: Invalid authentication token";
        }

        // ✨ Store user in context for subsequent handlers
        context.setUser(user);

        // ✨ Pass to next handler in chain
        return passToNext(context);
    }
}

// ⭐ [Chain of Responsibility Pattern] - Concrete Handler 2
// 🎯 Single Responsibility: Only handles permission checks
class PermissionHandler extends BaseValidationHandler {
    @Override
    public String handle(ValidationContext context) {
        User user = context.getUser();

        if (!user.hasPermission("CREATE_ORDER")) {
            return "Error: User lacks permission to create orders";
        }

        return passToNext(context);
    }
}

// ⭐ [Chain of Responsibility Pattern] - Concrete Handler 3
// 🎯 Single Responsibility: Only handles data validation
class DataValidationHandler extends BaseValidationHandler {
    @Override
    public String handle(ValidationContext context) {
        Order order = context.getOrder();

        if (order.getItems() == null || order.getItems().isEmpty()) {
            return "Error: Order must have at least one item";
        }

        if (order.getTotalAmount() <= 0) {
            return "Error: Invalid order amount";
        }

        return passToNext(context);
    }
}

// ⭐ [Chain of Responsibility Pattern] - Concrete Handler 4
// 🎯 Single Responsibility: Only handles inventory checks
class InventoryHandler extends BaseValidationHandler {
    @Override
    public String handle(ValidationContext context) {
        Order order = context.getOrder();
        OrderValidator validator = context.getValidator();

        for (Item item : order.getItems()) {
            if (!validator.hasEnoughStock(item.getProductId(), item.getQuantity())) {
                return "Error: Insufficient stock for product " + item.getProductId();
            }
        }

        return passToNext(context);
    }
}

// ⭐ [Chain of Responsibility Pattern] - Concrete Handler 5
// 🎯 Single Responsibility: Only handles credit limit checks
class CreditLimitHandler extends BaseValidationHandler {
    @Override
    public String handle(ValidationContext context) {
        User user = context.getUser();
        Order order = context.getOrder();

        // Only applies to BUSINESS accounts
        if (user.getAccountType().equals("BUSINESS")) {
            if (order.getTotalAmount() > user.getCreditLimit()) {
                return "Error: Order exceeds credit limit";
            }
        }

        return passToNext(context);
    }
}

// ⭐ [Chain of Responsibility Pattern] - Concrete Handler 6
// 🎯 Single Responsibility: Only handles rate limiting
class RateLimitHandler extends BaseValidationHandler {
    @Override
    public String handle(ValidationContext context) {
        User user = context.getUser();
        OrderValidator validator = context.getValidator();

        if (validator.getOrderCountLastHour(user.getId()) > 100) {
            return "Error: Too many orders. Please try again later";
        }

        return passToNext(context);
    }
}

/**
 * ✨ REFACTORED using Chain of Responsibility Pattern
 *
 * BENEFITS:
 * ✅ Single Responsibility: Each handler has ONE job
 * ✅ Open/Closed: Add new validations without modifying existing code
 * ✅ Flexible: Can reorder, skip, or add handlers easily
 * ✅ Testable: Each handler can be unit tested in isolation
 * ✅ Reusable: Handlers can be used in different chains
 */
public class OrderValidator {

    private Map<String, User> tokenToUser = new HashMap<>();
    private Map<String, Integer> inventory = new HashMap<>();
    private Map<String, Integer> orderCountLastHour = new HashMap<>();

    // ⭐ The chain of handlers
    private ValidationHandler validationChain;

    public OrderValidator() {
        // Setup test data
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

        // ⭐ Build the chain of responsibility
        buildValidationChain();
    }

    /**
     * ✨ Build the chain - order matters!
     * Each handler links to the next one
     */
    private void buildValidationChain() {
        // Create handlers
        AuthenticationHandler authHandler = new AuthenticationHandler();
        PermissionHandler permHandler = new PermissionHandler();
        DataValidationHandler dataHandler = new DataValidationHandler();
        InventoryHandler inventoryHandler = new InventoryHandler();
        CreditLimitHandler creditHandler = new CreditLimitHandler();
        RateLimitHandler rateHandler = new RateLimitHandler();

        // 🎯 Chain them together (fluent API)
        // Order: Auth -> Permission -> Data -> Inventory -> Credit -> Rate
        authHandler
            .setNext(permHandler)
            .setNext(dataHandler)
            .setNext(inventoryHandler)
            .setNext(creditHandler)
            .setNext(rateHandler);

        // Store the head of the chain
        this.validationChain = authHandler;
    }

    /**
     * ✨ Now this method is clean and simple!
     * Just create context and start the chain
     */
    public String validateOrder(Order order) {
        ValidationContext context = new ValidationContext(order, this);
        return validationChain.handle(context);
    }

    // 😱 These methods are now accessed via context.getValidator()
    // In a real app, these would be separate services injected into handlers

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
