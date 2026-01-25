// Legacy payment system (you can't modify this)
class OldPaymentSystem {
    public void processOldPayment(String accountNumber, double amount) {
        System.out.println("Processing $" + amount + " from account: " + accountNumber);
    }
}

// New interface your app expects
interface PaymentProcessor {
    void pay(String email, double amount);
}

// Your current implementation
class StripePayment implements PaymentProcessor {
    public void pay(String email, double amount) {
        System.out.println("Stripe: Charging $" + amount + " to " + email);
    }
}

// Payment adaptor 
class OldPaymentSystemAdapter implements PaymentProcessor {
    private OldPaymentSystem oldSystem; // Wrap the legacy system
    
    public OldPaymentSystemAdapter(OldPaymentSystem oldSystem) {
        this.oldSystem = oldSystem;
    }
    
    @Override
    public void pay(String email, double amount) {
        // Translate new interface → old interface
        oldSystem.processOldPayment(email, amount);
        System.out.println("First good version that can't change: Charging $" + amount + " to " + email);
    }
}

class ShoppingCart {
    // Accept interface, not concrete class!
    public void checkout(double total, String userInfo, PaymentProcessor processor) {
        processor.pay(userInfo, total);
    }
}


public class Main {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        
        // Use Stripe directly
        cart.checkout(100, "ken@gmail.com", new StripePayment());
        
        // Use legacy system through adapter
        OldPaymentSystem legacy = new OldPaymentSystem();
        PaymentProcessor legacyAdapter = new OldPaymentSystemAdapter(legacy);
        cart.checkout(200, "ken@gmail.com", legacyAdapter);
    }
}