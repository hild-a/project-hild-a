/**
 * This program holds several methods that manage the inventory and has an optional method to print the inventory.
 * method displayInventory() may or may not be used in final game.
 */
import java.util.ArrayList;

public class InventoryManager {
    // Class-level inventory list
    private ArrayList<InItem> inventory = new ArrayList<>();

    // Method to add an item to the inventory
    public void addItem(String name, int quantity) {
        inventory.add(new InItem(name, quantity));
    }

    // Method to display the inventory (optional)
    public void displayInventory() {
        System.out.println("Inventory:");
        for (InItem item : inventory) {
            System.out.println("- " + item);
        }
    }
}

