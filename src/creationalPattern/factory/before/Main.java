// Main class to run the application
public class Main {
    public static void main(String[] args) {
        // Create some test orders
        Order creditCardOrder = new Order();
        creditCardOrder.setPaymentMethod("CREDIT_CARD");
        creditCardOrder.setAmount(100.50);
        creditCardOrder.setCustomerEmail("customer@example.com");
        creditCardOrder.setCardNumber("1234-5678-9012-3456");
        creditCardOrder.setCvv("123");
        creditCardOrder.setExpiryDate("12/25");
        
        Order paypalOrder = new Order();
        paypalOrder.setPaymentMethod("PAYPAL");
        paypalOrder.setAmount(250.00);
        paypalOrder.setCustomerEmail("paypal@example.com");
        paypalOrder.setPaypalEmail("user@paypal.com");
        paypalOrder.setPaypalPassword("secret123");
        
        Order cryptoOrder = new Order();
        cryptoOrder.setPaymentMethod("CRYPTO");
        cryptoOrder.setAmount(500.00);
        cryptoOrder.setCustomerEmail("crypto@example.com");
        cryptoOrder.setWalletAddress("0x742d35Cc6634C0532925a3b844Bc9e7595f0bEb");
        cryptoOrder.setNetwork("Ethereum");
        
        // Process orders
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

// The messy OrderProcessor class
class OrderProcessor {
    public void processOrder(Order order) {
        System.out.println("Processing order...");
        String paymentMethod = order.getPaymentMethod();
        
        // 😱 Problem: Repeated if-else logic
        if (paymentMethod.equals("CREDIT_CARD")) {
            CreditCardPayment ccPayment = new CreditCardPayment();
            ccPayment.setCardNumber(order.getCardNumber());
            ccPayment.setCvv(order.getCvv());
            ccPayment.setExpiryDate(order.getExpiryDate());
            ccPayment.validateCard();
            ccPayment.processPayment(order.getAmount());
            ccPayment.sendReceipt(order.getCustomerEmail());
        } else if (paymentMethod.equals("PAYPAL")) {
            PayPalPayment paypalPayment = new PayPalPayment();
            paypalPayment.setEmail(order.getPaypalEmail());
            paypalPayment.setPassword(order.getPaypalPassword());
            paypalPayment.authenticate();
            paypalPayment.processPayment(order.getAmount());
            paypalPayment.sendReceipt(order.getCustomerEmail());
        } else if (paymentMethod.equals("CRYPTO")) {
            CryptoPayment cryptoPayment = new CryptoPayment();
            cryptoPayment.setWalletAddress(order.getWalletAddress());
            cryptoPayment.setNetwork(order.getNetwork());
            cryptoPayment.verifyWallet();
            cryptoPayment.processPayment(order.getAmount());
            cryptoPayment.sendReceipt(order.getCustomerEmail());
        } else {
            System.out.println("Unknown payment method!");
        }
    }
    
    public void refundOrder(Order order) {
        System.out.println("Refunding order...");
        String paymentMethod = order.getPaymentMethod();
        
        // 😱 Same if-else DUPLICATED again
        if (paymentMethod.equals("CREDIT_CARD")) {
            CreditCardPayment ccPayment = new CreditCardPayment();
            ccPayment.setCardNumber(order.getCardNumber());
            ccPayment.refund(order.getAmount());
        } else if (paymentMethod.equals("PAYPAL")) {
            PayPalPayment paypalPayment = new PayPalPayment();
            paypalPayment.setEmail(order.getPaypalEmail());
            paypalPayment.refund(order.getAmount());
        } else if (paymentMethod.equals("CRYPTO")) {
            CryptoPayment cryptoPayment = new CryptoPayment();
            cryptoPayment.setWalletAddress(order.getWalletAddress());
            cryptoPayment.refund(order.getAmount());
        } else {
            System.out.println("Unknown payment method!");
        }
    }
    
    public void checkPaymentStatus(Order order) {
        String paymentMethod = order.getPaymentMethod();
        
        // 😱 Same if-else DUPLICATED yet again
        if (paymentMethod.equals("CREDIT_CARD")) {
            CreditCardPayment ccPayment = new CreditCardPayment();
            String status = ccPayment.getStatus();
            System.out.println("Payment Status: " + status);
        } else if (paymentMethod.equals("PAYPAL")) {
            PayPalPayment paypalPayment = new PayPalPayment();
            String status = paypalPayment.getStatus();
            System.out.println("Payment Status: " + status);
        } else if (paymentMethod.equals("CRYPTO")) {
            CryptoPayment cryptoPayment = new CryptoPayment();
            String status = cryptoPayment.getStatus();
            System.out.println("Payment Status: " + status);
        } else {
            System.out.println("Unknown payment method!");
        }
    }
}

// Payment implementation classes
class CreditCardPayment {
    private String cardNumber;
    private String cvv;
    private String expiryDate;
    
    public void setCardNumber(String cardNumber) { 
        this.cardNumber = cardNumber; 
    }
    
    public void setCvv(String cvv) { 
        this.cvv = cvv; 
    }
    
    public void setExpiryDate(String expiryDate) { 
        this.expiryDate = expiryDate; 
    }
    
    public void validateCard() { 
        System.out.println("Validating credit card: " + cardNumber);
    }
    
    public void processPayment(double amount) { 
        System.out.println("Processing credit card payment: $" + amount);
    }
    
    public void sendReceipt(String email) { 
        System.out.println("Sending receipt to: " + email);
    }
    
    public void refund(double amount) { 
        System.out.println("Refunding to credit card: $" + amount);
    }
    
    public String getStatus() { 
        return "APPROVED";
    }
}

class PayPalPayment {
    private String email;
    private String password;
    
    public void setEmail(String email) { 
        this.email = email; 
    }
    
    public void setPassword(String password) { 
        this.password = password; 
    }
    
    public void authenticate() { 
        System.out.println("Authenticating PayPal account: " + email);
    }
    
    public void processPayment(double amount) { 
        System.out.println("Processing PayPal payment: $" + amount);
    }
    
    public void sendReceipt(String email) { 
        System.out.println("Sending receipt to: " + email);
    }
    
    public void refund(double amount) { 
        System.out.println("Refunding to PayPal: $" + amount);
    }
    
    public String getStatus() { 
        return "COMPLETED";
    }
}

class CryptoPayment {
    private String walletAddress;
    private String network;
    
    public void setWalletAddress(String walletAddress) { 
        this.walletAddress = walletAddress; 
    }
    
    public void setNetwork(String network) { 
        this.network = network; 
    }
    
    public void verifyWallet() { 
        System.out.println("Verifying wallet on " + network + ": " + walletAddress);
    }
    
    public void processPayment(double amount) { 
        System.out.println("Processing crypto payment: $" + amount);
    }
    
    public void sendReceipt(String email) { 
        System.out.println("Sending receipt to: " + email);
    }
    
    public void refund(double amount) { 
        System.out.println("Refunding to crypto wallet: $" + amount);
    }
    
    public String getStatus() { 
        return "CONFIRMED";
    }
}

// Order class with all payment fields
class Order {
    private String paymentMethod;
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
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    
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