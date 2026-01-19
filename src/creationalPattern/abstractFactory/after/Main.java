// ============================================
// STEP 1: Product Interfaces (Categories)
// ============================================
interface Button {
    void paint();
    void onClick();
}

interface Checkbox {
    void paint();
}

interface TextField {
    void paint();
    void validate(String input);
}

interface ScrollBar {
    void paint();
}

// ============================================
// STEP 2: Concrete Products (Family Members)
// ============================================

// Windows Family
class WindowsButton implements Button {
    public void paint() { System.out.println("🟦 Windows button"); }
    public void onClick() { System.out.println("Windows clicked!"); }
}

class WindowsCheckbox implements Checkbox {
    public void paint() { System.out.println("☑️ Windows checkbox"); }
}

class WindowsTextField implements TextField {
    public void paint() { System.out.println("📝 Windows text field"); }
    public void validate(String input) { System.out.println("Windows validation"); }
}

class WindowsScrollBar implements ScrollBar {
    public void paint() { System.out.println("📊 Windows scrollbar"); }
}

// Mac Family (similar structure)
class MacButton implements Button {
    public void paint() { System.out.println("🍎 Mac button"); }
    public void onClick() { System.out.println("Mac clicked!"); }
}

class MacCheckbox implements Checkbox {
    public void paint() { System.out.println("✅ Mac checkbox"); }
}

class MacTextField implements TextField {
    public void paint() { System.out.println("✏️ Mac text field"); }
    public void validate(String input) { System.out.println("Mac validation"); }
}

class MacScrollBar implements ScrollBar {
    public void paint() { System.out.println("📈 Mac scrollbar"); }
}

// Linux Family (similar structure)
class LinuxButton implements Button {
    public void paint() { System.out.println("🐧 Linux button"); }
    public void onClick() { System.out.println("Linux clicked!"); }
}

class LinuxCheckbox implements Checkbox {
    public void paint() { System.out.println("✔️ Linux checkbox"); }
}

class LinuxTextField implements TextField {
    public void paint() { System.out.println("🖊️ Linux text field"); }
    public void validate(String input) { System.out.println("Linux validation"); }
}

class LinuxScrollBar implements ScrollBar {
    public void paint() { System.out.println("📉 Linux scrollbar"); }
}

// ============================================
// STEP 3: Abstract Factory Interface
// ============================================
interface GUIFactory {
    Button createButton();
    Checkbox createCheckbox();
    TextField createTextField();
    ScrollBar createScrollBar();
}

// ============================================
// STEP 4: Concrete Factories (ONE PER FAMILY!)
// ============================================

// 🏭 Windows Factory - Creates Windows family
class WindowsFactory implements GUIFactory {
    public Button createButton() {
        return new WindowsButton();
    }
    public Checkbox createCheckbox() {
        return new WindowsCheckbox();
    }
    public TextField createTextField() {
        return new WindowsTextField();
    }
    public ScrollBar createScrollBar() {
        return new WindowsScrollBar();
    }
}

// 🏭 Mac Factory - Creates Mac family
class MacFactory implements GUIFactory {
    public Button createButton() {
        return new MacButton();
    }
    public Checkbox createCheckbox() {
        return new MacCheckbox();
    }
    public TextField createTextField() {
        return new MacTextField();
    }
    public ScrollBar createScrollBar() {
        return new MacScrollBar();
    }
}

// 🏭 Linux Factory - Creates Linux family
class LinuxFactory implements GUIFactory {
    public Button createButton() {
        return new LinuxButton();
    }
    public Checkbox createCheckbox() {
        return new LinuxCheckbox();
    }
    public TextField createTextField() {
        return new LinuxTextField();
    }
    public ScrollBar createScrollBar() {
        return new LinuxScrollBar();
    }
}

// ============================================
// STEP 5: Clean Application Code
// ============================================
class Application {
    private GUIFactory factory;
    
    public Application(GUIFactory factory) {
        this.factory = factory;
    }
    
    public void renderUI() {
        // ✅ NO if-else! Factory creates matching family
        Button button = factory.createButton();
        Checkbox checkbox = factory.createCheckbox();
        TextField textField = factory.createTextField();
        ScrollBar scrollBar = factory.createScrollBar();
        
        button.paint();
        checkbox.paint();
        textField.paint();
        scrollBar.paint();
    }
    
    public void handleButtonClick() {
        // ✅ NO if-else!
        Button button = factory.createButton();
        button.onClick();
    }
    
    public void validateInput(String input) {
        // ✅ NO if-else!
        TextField textField = factory.createTextField();
        textField.validate(input);
    }
}

// ============================================
// MAIN - If-else ONLY here!
// ============================================
public class Main {
    public static void main(String[] args) {
        GUIFactory factory;
        
        // 🎯 If-else in ONE place only
        String os = "WINDOWS";  // Could come from config
        
        if (os.equals("WINDOWS")) {
            factory = new WindowsFactory();
        } else if (os.equals("MAC")) {
            factory = new MacFactory();
        } else {
            factory = new LinuxFactory();
        }
        
        // Use the application
        Application app = new Application(factory);
        
        System.out.println("=== Rendering UI ===");
        app.renderUI();
        
        System.out.println("\n=== Button Click ===");
        app.handleButtonClick();
        
        System.out.println("\n=== Validate Input ===");
        app.validateInput("test@example.com");
    }
}
