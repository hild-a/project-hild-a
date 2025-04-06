/**
 * This class decides how inventory items are represented in the arraylist
 */
public class InItem {
    private String name;
    private int quantity;

    public InItem(String name, int quantity) {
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

    /**
     * Creates a format for how items in the inventory will be held and printed
     * @override allows this method to override the default behavior from the object class meaning the
     * program will out put a string representation instead of the objects memory address
     */
    @Override
    public String toString() {
        return name + " (x" + quantity + ")";
    }
}
