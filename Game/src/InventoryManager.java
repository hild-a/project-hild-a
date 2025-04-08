/**
 * This program now creates an object list using the InItem class instead of a string list.
 * This program changes item quantities, checks if the inventory contains a specific item, and
 * prints the inventory for debugging purposes
 */
import java.util.ArrayList;

public class InventoryManager {
    // Class-level inventory list of InItem objects
    private static ArrayList<InItem> inventory = new ArrayList<>();

    /**
     * This method adds an item to the inventory
     */
    public void addItem(String name, int quantity) {
        for (InItem item : inventory) {
            if (item.getName().equals(name)) {
                // If the inventory contains the item this line increases it's quantity
                item.increaseQuantity(quantity);
                return;
            }
        }
        // This line adds a new item if it doesn't already exist in the inventory
        inventory.add(new InItem(name, quantity));
    }

    /**
     * This method checks if the inventory contains the item
     * If the item is in the inventory this method returns true
     * if not returns false
     */
    public boolean hasItem(String name) {
        for (InItem item : inventory) {
            if (item.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    /**
     * This method reduces an items quantity in the inventory or removes it
     */
    public void removeItem(String name, int quantity) {
        for (InItem item : inventory) {
            if (item.getName().equals(name)) {
                if (item.getQuantity() > quantity) {
                    item.decreaseQuantity(quantity);
                } else {
                    inventory.remove(item);
                }
                return;
            }
        }
    }

    /**
     * This method makes the inventory a list of InItem objects
     */
    public static ArrayList<InItem> getInventory() {
        return new ArrayList<>(inventory);
    }

    /**
     * Method to print inventory (for debugging)
     * The word "item" in the for loop acts as a placeholder for each element being accessed
     * System.out.println("Current Inventory: " + manager.getInventory());
     */
    public void displayInventory() {
        System.out.println("Current Inventory:");
        for (InItem item : inventory) {
            System.out.println(item);
        }
    }
}


