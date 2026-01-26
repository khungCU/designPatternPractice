// BEFORE Builder Pattern - Code Smell Example
class Pizza {
    private String size;
    private boolean cheese;
    private boolean pepperoni;
    private boolean bacon;
    private boolean mushrooms;
    private boolean onions;
    private boolean extraSauce;

    // CODE SMELL: Too many constructor parameters - hard to read and maintain
    // What does "true, false, true, false, true, false" even mean?
    public Pizza(String size, boolean cheese, boolean pepperoni, 
                 boolean bacon, boolean mushrooms, boolean onions, 
                 boolean extraSauce) {
        this.size = size;
        this.cheese = cheese;
        this.pepperoni = pepperoni;
        this.bacon = bacon;
        this.mushrooms = mushrooms;
        this.onions = onions;
        this.extraSauce = extraSauce;
    }

    @Override
    public String toString() {
        return "Pizza: " + size + ", Cheese=" + cheese + ", Pepperoni=" + pepperoni +
               ", Bacon=" + bacon + ", Mushrooms=" + mushrooms + ", Onions=" + onions +
               ", ExtraSauce=" + extraSauce;
    }
}


public class Main {
    public static void main(String[] args) {
        System.out.println("=== BEFORE Builder Pattern ===");
        
        // CODE SMELL: Constructor call is confusing - what does each boolean mean?
        // Hard to remember parameter order
        Pizza messyPizza = new Pizza("Large", true, false, true, false, true, false);
        System.out.println(messyPizza);        
    }
}