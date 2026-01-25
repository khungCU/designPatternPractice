// User.java
import java.util.Set;
import java.util.HashSet;

public class User {
    private String id;
    private String accountType;
    private double creditLimit;
    private Set<String> permissions;

    public User(String id, String accountType, double creditLimit) {
        this.id = id;
        this.accountType = accountType;
        this.creditLimit = creditLimit;
        this.permissions = new HashSet<>();
    }

    public void addPermission(String permission) {
        permissions.add(permission);
    }

    public boolean hasPermission(String permission) {
        return permissions.contains(permission);
    }

    public String getId() { return id; }
    public String getAccountType() { return accountType; }
    public double getCreditLimit() { return creditLimit; }
}