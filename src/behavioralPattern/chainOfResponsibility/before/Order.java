// Order.java
import java.util.List;

public class Order {
    private String userToken;
    private List<Item> items;
    private double totalAmount;

    public Order(String userToken, List<Item> items, double totalAmount) {
        this.userToken = userToken;
        this.items = items;
        this.totalAmount = totalAmount;
    }

    public String getUserToken() { return userToken; }
    public List<Item> getItems() { return items; }
    public double getTotalAmount() { return totalAmount; }
}