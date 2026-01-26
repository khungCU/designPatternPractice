// Builder Pattern - Clean Solution
class BetterPizza {
    private String size;
    private boolean cheese;
    private boolean pepperoni;
    private boolean bacon;
    private boolean mushrooms;
    private boolean onions;
    private boolean extraSauce;

    // Private constructor - forces users to use Builder instead of 'new Pizza(...)'
    // This prevents the messy constructor calls with many parameters
    private BetterPizza(Builder builder) {
        this.size = builder.size;
        this.cheese = builder.cheese;
        this.pepperoni = builder.pepperoni;
        this.bacon = builder.bacon;
        this.mushrooms = builder.mushrooms;
        this.onions = builder.onions;
        this.extraSauce = builder.extraSauce;
    }

    /**
     * DESIGN PHILOSOPHY: Why Inner Class?
     * 
     * 1. TIGHT COUPLING: Builder exists solely to create Pizza objects.
     *    They're naturally related - no need to separate them.
     * 
     * 2. ENCAPSULATION: Inner class can access Pizza's private constructor.
     *    This prevents direct Pizza instantiation while keeping implementation hidden.
     * 
     * 3. SINGLE RESPONSIBILITY: Pizza class focuses on being a Pizza.
     *    Builder class focuses on constructing Pizza step-by-step.
     * 
     * 4. CONVENIENCE: Everything in one place - easy to find, maintain, and understand.
     *    When you modify Pizza fields, Builder is right there to update.
     * 
     * 5. NAMESPACE: Builder lives under Pizza namespace (Pizza.Builder).
     *    Clear ownership - this Builder is specifically for Pizza.
     * 
     * 6. STANDARD PRACTICE: Follows industry conventions (StringBuilder, Locale.Builder).
     *    Other developers immediately recognize this pattern.
     */
    public static class Builder {
        // Required parameter - must be provided in constructor
        private String size;
        
        // Optional parameters - have default values
        private boolean cheese = false;
        private boolean pepperoni = false;
        private boolean bacon = false;
        private boolean mushrooms = false;
        private boolean onions = false;
        private boolean extraSauce = false;

        // Constructor takes only required parameters
        public Builder(String size) {
            this.size = size;
        }

        // Fluent methods return 'this' for method chaining
        // Each method name clearly describes what it adds
        public Builder cheese() {
            this.cheese = true;
            return this;  // Returns Builder for chaining
        }

        public Builder pepperoni() {
            this.pepperoni = true;
            return this;
        }

        public Builder bacon() {
            this.bacon = true;
            return this;
        }

        public Builder mushrooms() {
            this.mushrooms = true;
            return this;
        }

        public Builder onions() {
            this.onions = true;
            return this;
        }

        // Returns: Builder object (the same one you're calling methods on)
        // Type: Builder
        public Builder extraSauce() {
            this.extraSauce = true;
            return this;
        }

        // build() finalizes construction and returns immutable Pizza
        public BetterPizza build() {
            return new BetterPizza(this);
        }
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
        System.out.println("\n=== AFTER Builder Pattern ===");
        
        // CLEAN: Self-documenting, readable, flexible
        // Only specify what you want, skip the rest
        BetterPizza cleanPizza = new BetterPizza.Builder("Large")
                .cheese()
                .bacon()
                .onions()
                .build();
        System.out.println(cleanPizza);
        
        // Easy to create different variations
        BetterPizza veggiePizza = new BetterPizza.Builder("Medium")
                .cheese()
                .mushrooms()
                .onions()
                .extraSauce()
                .build();
        System.out.println(veggiePizza);
    }
}