public class Main {
    public static void main(String[] args) {
        Application app = new Application();
        
        // User selects theme
        System.out.println("=== Windows Theme ===");
        app.renderUI("WINDOWS");
        
        System.out.println("\n=== Mac Theme ===");
        app.renderUI("MAC");
        
        System.out.println("\n=== Linux Theme ===");
        app.renderUI("LINUX");
    }
}

class Application {
    
    public void renderUI(String theme) {
        // Render Button
        if (theme.equals("WINDOWS")) {
            WindowsButton button = new WindowsButton();
            button.paint();
        } else if (theme.equals("MAC")) {
            MacButton button = new MacButton();
            button.paint();
        } else if (theme.equals("LINUX")) {
            LinuxButton button = new LinuxButton();
            button.paint();
        }
        
        // Render Checkbox
        if (theme.equals("WINDOWS")) {
            WindowsCheckbox checkbox = new WindowsCheckbox();
            checkbox.paint();
        } else if (theme.equals("MAC")) {
            MacCheckbox checkbox = new MacCheckbox();
            checkbox.paint();
        } else if (theme.equals("LINUX")) {
            LinuxCheckbox checkbox = new LinuxCheckbox();
            checkbox.paint();
        }
        
        // Render TextField
        if (theme.equals("WINDOWS")) {
            WindowsTextField textField = new WindowsTextField();
            textField.paint();
        } else if (theme.equals("MAC")) {
            MacTextField textField = new MacTextField();
            textField.paint();
        } else if (theme.equals("LINUX")) {
            LinuxTextField textField = new LinuxTextField();
            textField.paint();
        }
        
        // Render ScrollBar
        if (theme.equals("WINDOWS")) {
            WindowsScrollBar scrollBar = new WindowsScrollBar();
            scrollBar.paint();
        } else if (theme.equals("MAC")) {
            MacScrollBar scrollBar = new MacScrollBar();
            scrollBar.paint();
        } else if (theme.equals("LINUX")) {
            LinuxScrollBar scrollBar = new LinuxScrollBar();
            scrollBar.paint();
        }
    }
    
    public void handleButtonClick(String theme) {
        if (theme.equals("WINDOWS")) {
            WindowsButton button = new WindowsButton();
            button.onClick();
        } else if (theme.equals("MAC")) {
            MacButton button = new MacButton();
            button.onClick();
        } else if (theme.equals("LINUX")) {
            LinuxButton button = new LinuxButton();
            button.onClick();
        }
    }
    
    public void validateInput(String theme, String input) {
        if (theme.equals("WINDOWS")) {
            WindowsTextField textField = new WindowsTextField();
            textField.validate(input);
        } else if (theme.equals("MAC")) {
            MacTextField textField = new MacTextField();
            textField.validate(input);
        } else if (theme.equals("LINUX")) {
            LinuxTextField textField = new LinuxTextField();
            textField.validate(input);
        }
    }
}

// Button classes
class WindowsButton {
    public void paint() {
        System.out.println("🟦 Rendering Windows-style button");
    }
    public void onClick() {
        System.out.println("Windows button clicked!");
    }
}

class MacButton {
    public void paint() {
        System.out.println("🍎 Rendering Mac-style button");
    }
    public void onClick() {
        System.out.println("Mac button clicked!");
    }
}

class LinuxButton {
    public void paint() {
        System.out.println("🐧 Rendering Linux-style button");
    }
    public void onClick() {
        System.out.println("Linux button clicked!");
    }
}

// Checkbox classes
class WindowsCheckbox {
    public void paint() {
        System.out.println("☑️ Rendering Windows-style checkbox");
    }
}

class MacCheckbox {
    public void paint() {
        System.out.println("✅ Rendering Mac-style checkbox");
    }
}

class LinuxCheckbox {
    public void paint() {
        System.out.println("✔️ Rendering Linux-style checkbox");
    }
}

// TextField classes
class WindowsTextField {
    public void paint() {
        System.out.println("📝 Rendering Windows-style text field");
    }
    public void validate(String input) {
        System.out.println("Validating with Windows rules: " + input);
    }
}

class MacTextField {
    public void paint() {
        System.out.println("✏️ Rendering Mac-style text field");
    }
    public void validate(String input) {
        System.out.println("Validating with Mac rules: " + input);
    }
}

class LinuxTextField {
    public void paint() {
        System.out.println("🖊️ Rendering Linux-style text field");
    }
    public void validate(String input) {
        System.out.println("Validating with Linux rules: " + input);
    }
}

// ScrollBar classes
class WindowsScrollBar {
    public void paint() {
        System.out.println("📊 Rendering Windows-style scrollbar");
    }
}

class MacScrollBar {
    public void paint() {
        System.out.println("📈 Rendering Mac-style scrollbar");
    }
}

class LinuxScrollBar {
    public void paint() {
        System.out.println("📉 Rendering Linux-style scrollbar");
    }
}
