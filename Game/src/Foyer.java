import java.util.Scanner;
import java.util.ArrayList;

public class Foyer {
    static Scanner input = new Scanner(System.in);
    static InventoryManager manager = new InventoryManager();
    public static void main(String[] args) {

        System.out.printf("""
                You step into the foyer
                There is a door straight ahead, a door to the East and a door to the West
                """);
    }
}
