/**
 * This class decides how inventory items are represented in the arraylist
 */
public class InItem {
    private String name;
    private int quantity;

    public InItem(String name, int quantity) {
        // "This" keyword means the program is referring to one specific variable in each instance this program is used
        this.name = name;
        this.quantity = quantity;
    }

    // Returns name
    public String getName() {
        return name;
    }

    // Returns quantity
    public int getQuantity() {
        return quantity;
    }

    // Increases quantity
    public void increaseQuantity(int amount) {
        //Amount=the number you call: Ex. Letter.increaseQuantity(3);
        this.quantity += amount;
    }

    // Decreases quantity
    public void decreaseQuantity(int amount) {
        //Amount=the number you call: Ex. Letter.decreaseQuantity(3);
        this.quantity -= amount;
    }

    /**
     * Creates a format for how items in the inventory will be held and printed
     * Ex. InItem Letter = new InItem("Letter", 5); prints: Letter (x5)
     * @override allows this method to override the default behavior from the object class meaning the
     * program will out put a string representation instead of the objects memory address
     */
    @Override
    public String toString() {
        return name + " (x" + quantity + ")";
    }
}
