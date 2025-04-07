/**
 * This program will run the choices and puzzles for the East front room
 */
import java.util.Scanner;
import java.util.ArrayList;

public class EFrontRoom {
    static Scanner input = new Scanner(System.in);
    static InventoryManager manager = new InventoryManager();
    private static boolean playedPaintings = false;
    private static boolean playedChair = false;

    public static void run() {
        System.out.printf("""
                You enter the East front room
                There is a chair in the corner, a door to the North, and a painting on each wall
                """);
    }
    public static void eastChoice() {
        System.out.printf("""
          ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
          Command?
          [A] Inspect chair
          [B] Inspect door
          [C] Inspect paintings
          [D] Go to foyer
          """);
        //This runs the method the user selects and converts input to lowercase
        String choice = input.nextLine().toLowerCase();
        switch (choice) {
            case "a" -> inspectChair();
            case "b" -> baseDoor();
            case "c" -> eastWindow();
            default -> Foyer.run();
        }
    }
    public static void inspectChair() {
        //If playedChair = true then this message will print and eastChoice() will play
        if(playedChair){
            System.out.println("You have already searched this area");
            eastChoice();
        }else {
            System.out.println("You search the desk and find a piece of paper with the letter O written on it");
            System.out.println("It is added to your inventory");
            manager.addItem("Paper", 1);
            System.out.println("Current Inventory: " + manager.getInventory());
            playedChair = true;
            eastChoice();
        }
    }
    public static void baseDoor() {
        System.out.printf("""
                The door is locked by a padlock with three dials
                There is a framed piece of paper on the front of the door
                """);
        System.out.println("************");
        System.out.println("*          *");
        System.out.println("*  🐦🌸🧍‍♂️  *");
        System.out.println("*          *");
        System.out.println("************");
        System.out.printf("""
          ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
          Command?
          [A] Try padlock
          [B] Continue searching room
          """);
        //This runs the method the user selects and converts input to lowercase
        String choice = input.nextLine().toLowerCase();
        switch (choice) {
            case "a" -> padlock();
            default -> eastChoice();
        }
    }
    public static void padlock() {
        System.out.println("Enter three numbers:");
        int code = input.nextInt();
    }
}