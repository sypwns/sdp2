public class Main {
    public static void main(String[] args) {

        // ==== Factory Method Demo ====
        System.out.println("=== Factory Method ===");
        Logistics road = new RoadLogistics();
        road.planDelivery();

        Logistics sea = new SeaLogistics();
        sea.planDelivery();

        // ==== Abstract Factory Demo ====
        System.out.println("\n=== Abstract Factory ===");
        GUIFactory factory = new WinFactory();
        Button button = factory.createButton();
        Checkbox checkbox = factory.createCheckbox();

        button.paint();
        checkbox.paint();


        System.out.println("\n=== Logistics ===");

        Logistics logistics = new SeaLogistics();
        logistics.planDelivery();


    }
}
