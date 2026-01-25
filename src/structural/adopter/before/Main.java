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

// CLIENT CODE - This is messy!
class ShoppingCart {
    public void checkout(double total, String userInfo, String paymentType) {
        if (paymentType.equals("stripe")) {
            PaymentProcessor stripe = new StripePayment();
            stripe.pay(userInfo, total);
        } else if (paymentType.equals("legacy")) {
            // PROBLEM: Different interface! Can't use polymorphism
            OldPaymentSystem legacy = new OldPaymentSystem();
            legacy.processOldPayment(userInfo, total);
        }
        // If we add more payment types, this gets worse!
    }
}

public class Main{
   public static void main(String[] args) {
    ShoppingCart shopCart = new ShoppingCart();
    shopCart.checkout(100, "ken@gmail.com", "legacy");
   } 
}