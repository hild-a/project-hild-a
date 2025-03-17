import java.util.ArrayList;

class InItem {
    String name;
    int quantity;

    public InItem(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public class InventoryManager {
        // Class-level inventory that can be accessed by multiple methods
        private ArrayList<InItem> inventory = new ArrayList<>();

        // Method to add an item to the inventory
        public void addItem(String name, int quantity) {
            inventory.add(new InItem(name, quantity));
        }
    }
}