// Abstract Products
interface Button {
    void paint();
}
interface Checkbox {
    void paint();
}

// Windows Products
class WinButton implements Button {
    public void paint() {
        System.out.println("Windows Button");
    }
}
class WinCheckbox implements Checkbox {
    public void paint() {
        System.out.println("Windows Checkbox");
    }
}

// Mac Products
class MacButton implements Button {
    public void paint() {
        System.out.println("Mac Button");
    }
}
class MacCheckbox implements Checkbox {
    public void paint() {
        System.out.println("Mac Checkbox");
    }
}

