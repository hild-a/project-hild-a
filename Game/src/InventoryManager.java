/**
 * This program holds several methods that manage the inventory and has an optional method to print the inventory.
 * Method displayInventory() may or may not be used in final game.
 */
import java.util.ArrayList;

public class InventoryManager {
    // Class-level inventory list
    private ArrayList<String> inventory = new ArrayList<>();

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
     * This method reduces an items quantity in the inventory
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
    // Returns a formatted inventory list
    public ArrayList<InItem> getInventory() {
        return new ArrayList<>(inventory);
    }

    /**
     * Method to print inventory (for debugging)
     * System.out.println("Current Inventory: " + manager.getInventory());
     */
    public ArrayList<String> getInventory() {
        return new ArrayList<>(inventory);
        }
    }
}

/**
 * This method decides how inventory items are represented. In this game it allows  inventory items to have quantities.
 */
public class InItem {
    private String name;
    private int quantity;

    public InItem(String name, int quantity){
        this.name = name;
        this.quantity = quantity;
    }
    // Gets name
    public String getName() {
        return name;
    }
    // Gets quantity
    public int getQuantity() {
        return quantity;
    }
    // Increases quantity
    public void increaseQuantity(int amount) {
        this.quantity += amount;
    }
    // Decreases quantity
    public void decreaseQuantity(int amount) {
        this.quantity -= amount;
    }
    // Format for printing
    public String toString() {
        return name + " (x" + quantity + ")";
    }
}

