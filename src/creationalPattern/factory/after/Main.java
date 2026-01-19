// Main class - Clean and simple!
public class Main {
    public static void main(String[] args) {
        // Create some test orders
        // [Strategy Pattern] Selection happens here at client level - no if-else in factory!
        Order creditCardOrder = new Order();
        creditCardOrder.setPaymentMethod(new CreditCardMethod());  // Strategy object
        creditCardOrder.setAmount(100.50);
        creditCardOrder.setCustomerEmail("customer@example.com");
        creditCardOrder.setCardNumber("1234-5678-9012-3456");
        creditCardOrder.setCvv("123");
        creditCardOrder.setExpiryDate("12/25");

        Order paypalOrder = new Order();
        paypalOrder.setPaymentMethod(new PayPalMethod());  // Strategy object
        paypalOrder.setAmount(250.00);
        paypalOrder.setCustomerEmail("paypal@example.com");
        paypalOrder.setPaypalEmail("user@paypal.com");
        paypalOrder.setPaypalPassword("secret123");

        Order cryptoOrder = new Order();
        cryptoOrder.setPaymentMethod(new CryptoMethod());  // Strategy object
        cryptoOrder.setAmount(500.00);
        cryptoOrder.setCustomerEmail("crypto@example.com");
        cryptoOrder.setWalletAddress("0x742d35Cc6634C0532925a3b844Bc9e7595f0bEb");
        cryptoOrder.setNetwork("Ethereum");
        
        // Process orders - same as before!
        OrderProcessor processor = new OrderProcessor();
        
        System.out.println("=== Processing Credit Card Order ===");
        processor.processOrder(creditCardOrder);
        processor.checkPaymentStatus(creditCardOrder);
        
        System.out.println("\n=== Processing PayPal Order ===");
        processor.processOrder(paypalOrder);
        processor.checkPaymentStatus(paypalOrder);
        
        System.out.println("\n=== Processing Crypto Order ===");
        processor.processOrder(cryptoOrder);
        processor.checkPaymentStatus(cryptoOrder);
        
        System.out.println("\n=== Refunding Credit Card Order ===");
        processor.refundOrder(creditCardOrder);
    }
}

// ✨ PRODUCT INTERFACE - Common interface for all payments
interface Payment {
    void processPayment(double amount);
    void sendReceipt(String email);
    void refund(double amount);
    String getStatus();
}

// ✨ CONCRETE PRODUCT 1 - Credit Card
class CreditCardPayment implements Payment {
    private String cardNumber;
    private String cvv;
    private String expiryDate;
    
    public CreditCardPayment(String cardNumber, String cvv, String expiryDate) {
        this.cardNumber = cardNumber;
        this.cvv = cvv;
        this.expiryDate = expiryDate;
    }
    
    private void validateCard() {
        System.out.println("Validating credit card: " + cardNumber);
    }
    
    @Override
    public void processPayment(double amount) {
        validateCard();
        System.out.println("Processing credit card payment: $" + amount);
    }
    
    @Override
    public void sendReceipt(String email) {
        System.out.println("Sending receipt to: " + email);
    }
    
    @Override
    public void refund(double amount) {
        System.out.println("Refunding to credit card: $" + amount);
    }
    
    @Override
    public String getStatus() {
        return "APPROVED";
    }
}

// ✨ CONCRETE PRODUCT 2 - PayPal
class PayPalPayment implements Payment {
    private String email;
    private String password;
    
    public PayPalPayment(String email, String password) {
        this.email = email;
        this.password = password;
    }
    
    private void authenticate() {
        System.out.println("Authenticating PayPal account: " + email);
    }
    
    @Override
    public void processPayment(double amount) {
        authenticate();
        System.out.println("Processing PayPal payment: $" + amount);
    }
    
    @Override
    public void sendReceipt(String email) {
        System.out.println("Sending receipt to: " + email);
    }
    
    @Override
    public void refund(double amount) {
        System.out.println("Refunding to PayPal: $" + amount);
    }
    
    @Override
    public String getStatus() {
        return "COMPLETED";
    }
}

// ✨ CONCRETE PRODUCT 3 - Crypto
class CryptoPayment implements Payment {
    private String walletAddress;
    private String network;
    
    public CryptoPayment(String walletAddress, String network) {
        this.walletAddress = walletAddress;
        this.network = network;
    }
    
    private void verifyWallet() {
        System.out.println("Verifying wallet on " + network + ": " + walletAddress);
    }
    
    @Override
    public void processPayment(double amount) {
        verifyWallet();
        System.out.println("Processing crypto payment: $" + amount);
    }
    
    @Override
    public void sendReceipt(String email) {
        System.out.println("Sending receipt to: " + email);
    }
    
    @Override
    public void refund(double amount) {
        System.out.println("Refunding to crypto wallet: $" + amount);
    }
    
    @Override
    public String getStatus() {
        return "CONFIRMED";
    }
}

// ⭐ STRATEGY PATTERN - Interface for payment method strategies
interface PaymentMethod {
    // [Strategy Pattern] Each strategy knows how to create its own Payment
    Payment createPayment(Order order);
}

// ⭐ STRATEGY PATTERN - Concrete Strategy 1: Credit Card
class CreditCardMethod implements PaymentMethod {
    @Override
    public Payment createPayment(Order order) {
        return new CreditCardPayment(
            order.getCardNumber(),
            order.getCvv(),
            order.getExpiryDate()
        );
    }
}

// ⭐ STRATEGY PATTERN - Concrete Strategy 2: PayPal
class PayPalMethod implements PaymentMethod {
    @Override
    public Payment createPayment(Order order) {
        return new PayPalPayment(
            order.getPaypalEmail(),
            order.getPaypalPassword()
        );
    }
}

// ⭐ STRATEGY PATTERN - Concrete Strategy 3: Crypto
class CryptoMethod implements PaymentMethod {
    @Override
    public Payment createPayment(Order order) {
        return new CryptoPayment(
            order.getWalletAddress(),
            order.getNetwork()
        );
    }
}

// ⭐ FACTORY PATTERN - Now simplified, delegates to Strategy
class PaymentFactory {

    // [Factory Pattern + Strategy Pattern]
    // Factory delegates creation to the Strategy - No if-else!
    public static Payment createPayment(Order order) {
        return order.getPaymentMethod().createPayment(order);
    }
}

// ✨ CLEAN CLIENT CODE - OrderProcessor is now super clean!
class OrderProcessor {
    
    public void processOrder(Order order) {
        System.out.println("Processing order...");
        // 🎯 No if-else! Factory creates the right payment
        Payment payment = PaymentFactory.createPayment(order);
        payment.processPayment(order.getAmount());
        payment.sendReceipt(order.getCustomerEmail());
    }
    
    public void refundOrder(Order order) {
        System.out.println("Refunding order...");
        // 🎯 No if-else here either!
        Payment payment = PaymentFactory.createPayment(order);
        payment.refund(order.getAmount());
    }
    
    public void checkPaymentStatus(Order order) {
        // 🎯 Still no if-else!
        Payment payment = PaymentFactory.createPayment(order);
        String status = payment.getStatus();
        System.out.println("Payment Status: " + status);
    }
}

// Order class - now uses Strategy instead of String
class Order {
    // [Strategy Pattern] Holds a strategy object instead of a String
    private PaymentMethod paymentMethod;
    private double amount;
    private String customerEmail;
    
    // Credit card fields
    private String cardNumber;
    private String cvv;
    private String expiryDate;
    
    // PayPal fields
    private String paypalEmail;
    private String paypalPassword;
    
    // Crypto fields
    private String walletAddress;
    private String network;
    
    // Getters and Setters
    // [Strategy Pattern] Returns the strategy object
    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; }
    
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    
    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }
    
    public String getCardNumber() { return cardNumber; }
    public void setCardNumber(String cardNumber) { this.cardNumber = cardNumber; }
    
    public String getCvv() { return cvv; }
    public void setCvv(String cvv) { this.cvv = cvv; }
    
    public String getExpiryDate() { return expiryDate; }
    public void setExpiryDate(String expiryDate) { this.expiryDate = expiryDate; }
    
    public String getPaypalEmail() { return paypalEmail; }
    public void setPaypalEmail(String paypalEmail) { this.paypalEmail = paypalEmail; }
    
    public String getPaypalPassword() { return paypalPassword; }
    public void setPaypalPassword(String paypalPassword) { this.paypalPassword = paypalPassword; }
    
    public String getWalletAddress() { return walletAddress; }
    public void setWalletAddress(String walletAddress) { this.walletAddress = walletAddress; }
    
    public String getNetwork() { return network; }
    public void setNetwork(String network) { this.network = network; }
}
