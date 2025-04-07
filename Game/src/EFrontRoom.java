/**
 * This program will run the choices and puzzles for the East front room
 */
import java.util.Scanner;
import java.util.ArrayList;

public class EFrontRoom {
    static Scanner input = new Scanner(System.in);
    static InventoryManager manager = new InventoryManager();

    public static void run() {

        System.out.printf("""
                You enter the East front room
                
                """);
    }
    public static void firstChoice() {
        System.out.printf("""
          ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
          Command?
          [A] Inspect Door
          [B] Inspect West Window
          [C] Inspect East Window
          [D] Look around
          """);
        //This runs the method the user selects and converts input to lowercase
        String choice = input.nextLine().toLowerCase();
        switch (choice) {
            case "a" -> inspectDoor();
            case "b" -> westWindow();
            case "c" -> eastWindow();
            default -> lookAround();
        }
    }
}