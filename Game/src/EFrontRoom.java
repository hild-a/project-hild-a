/**
 * This program will run the choices and puzzles for the East front room
 */
import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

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
            case "c" -> inspectPaintings();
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
        doorChoice();
    }

    public static void doorChoice() {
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
        System.out.printf("""
                This padlock accepts three digits from one to ten
                Enter a code by typing one digit and pressing enter
                Repeat three times:
                """);
        int digit1 = 0;
        int digit2 = 0;
        int digit3 = 0;

try {
    int digit1 = input.nextInt();
    int digit2 = input.nextInt();
    int digit3 = input.nextInt();

    if (digit1 < 1 || digit2 < 1 || digit3 < 1) {
        System.out.println("Invalid entry! This padlock uses numbers 1-10");
        doorChoice();
    } else if (digit1 > 10 || digit2 > 10 || digit3 > 10) {
        System.out.println("Invalid entry! This padlock uses numbers 1-10");
        doorChoice();
    } else if (digit1 == 3 && digit2 == 6 && digit3 == 8) {
        System.out.println("This code is correct");
    } else {
        System.out.println("This code is incorrect");
        doorChoice();
    }
}catch (InputMismatchException e) {
        //Catches non-integer input
        System.out.println("Invalid entry! Please enter numbers only.");
        doorChoice();
    }
}
    public static void inspectPaintings() {
    System.out.printf("""
            You look around the room at each painting
            The first is a portrait of an old man with a macaw on his shoulder
            The second is a smaller still life of a vase containing five carnations
            The third is a scene of two sparrows flying, one of them is holding a milkweed in its beak
            The last is a scene of a dinner party with seven people sitting around a fireplace
            """);
    eastChoice();
    }
}