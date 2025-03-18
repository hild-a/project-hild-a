import java.util.Scanner;
import java.util.ArrayList;

public class Foyer {
    static Scanner input = new Scanner(System.in);
    static InventoryManager manager = new InventoryManager();
    public static void main(String[] args) {

        System.out.printf("""
                You step into the foyer
                There is a door to the North, a door to the East, and a door to the West
                """);
        choiceFoyer();
    }
    public static void choiceFoyer() {
        System.out.printf("""
          ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
          Command?
          [A] Door to the North
          [B] Door to the East
          [C] Door to the West
          """);
        //This runs the method the user selects and converts input to lowercase
        String choice = input.nextLine().toLowerCase();
        switch (choice) {
            case "a" -> northDoor();
            case "b" -> eastDoor();
            default -> westDoor();
        }
    }
}
