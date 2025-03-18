/**
 * This program holds several methods that manage the inventory and has an optional method to print the inventory.
 * Method displayInventory() may or may not be used in final game.
 */
import java.util.ArrayList;

public class InventoryManager {
    // Class-level inventory list
    private ArrayList<String> inventory = new ArrayList<>();

    // Method to add an item to the inventory
    public void addItem(String name, int quantity) {
        for (int i = 0; i < quantity; i++) {
            inventory.add(name);
        }
    }

    //Checks if the inventory contains an item
    public boolean hasItem(String name) {
        return inventory.contains(name);
    }

    // Method to display the inventory (optional)
    //System.out.println("Current Inventory: " + manager.getInventory());
    public ArrayList<String> getInventory() {
        return new ArrayList<>(inventory);
    }
}

