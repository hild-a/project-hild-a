/**
 * This program decides how inventory items are represented. In this game it allows  inventory items to have quantities.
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
    //printing
    public String toString() {
        return name + " (x" + quantity + ")";
    }
}