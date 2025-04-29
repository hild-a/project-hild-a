/**
 * This program will run the choices and puzzles for the East front room
 */
import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class EFrontRoom {
    static Scanner input = new Scanner(System.in);
    static InventoryManager manager = new InventoryManager();
    //Declaring booleans to keep track of whether these methods have been played
    private static boolean playedChair = false;

    public static void run() {
        System.out.printf("""
                
                You enter the East front room
                There is a chair in the corner, a door to the North, and a painting on each wall
                """);
        eastChoice();
    }

    /**
     * This method prints options and runs a switch case statement
     */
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

    /**
     * This method gives the player a piece of paper the first time they play it
     * if the method is played again it prints a message and sends them back to eastChoice() method
     */
    public static void inspectChair() {
        //If playedChair = true then this message will print and eastChoice() will play
        if (playedChair) {
            System.out.println("You have already searched this area");
            eastChoice();
        } else {
            System.out.println("You search the desk and find a piece of paper with the letter O written on it");
            System.out.println("It is added to your inventory");
            manager.addItem("Paper", 1);
            System.out.println("Current Inventory: " + manager.getInventory());
            playedChair = true;
            eastChoice();
        }
    }

    /**
     * This method prints a message and a picture to the player
     */
    public static void baseDoor() {
        System.out.printf("""
                
                The door is locked by a padlock with three dials
                There is a framed piece of paper on the front of the door
                """);
        System.out.println("************");
        System.out.println("*          *");
        System.out.println("*  🐦🌸🧍‍♂️ *");
        System.out.println("*          *");
        System.out.println("************");
        doorChoice();
    }

    /**
     * This method gives the user a choice of what to do with the door
     */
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

    /**
     * This method allows the user to try different codes on the padlock
     * The only accepted code is 368 in that order
     */
    public static void padlock() {
        System.out.printf("""
                
                This padlock accepts three digits from one to ten
                Enter a code by typing one digit and pressing enter
                Repeat three times:
                """);
        //try, catch, InputMismatchException is to catch user input that is not an integer
        try {
            int digit1 = input.nextInt();
            int digit2 = input.nextInt();
            int digit3 = input.nextInt();
            //Clears input
            input.nextLine();
            //This if, else statement checks that each digit is between 1 and 10
            if (digit1 < 1 || digit2 < 1 || digit3 < 1) {
                System.out.println("Invalid entry! This padlock uses numbers 1-10");
                doorChoice();
            } else if (digit1 > 10 || digit2 > 10 || digit3 > 10) {
                System.out.println("Invalid entry! This padlock uses numbers 1-10");
                doorChoice();
            } else if (digit1 == 3 && digit2 == 6 && digit3 == 8) {
                System.out.printf("""
                        
                        This code is correct!
                        The door unlocks and you enter a hallway
                        There is a door straight ahead and a dark staircase to the right that descends into darkness
                        """);
                correctCode();
            } else {
                System.out.println("This code is incorrect");
                doorChoice();
            }
        } catch (InputMismatchException e) {
            //Catches non-integer input
            System.out.println("Invalid entry! This padlock uses numbers");
            doorChoice();
        }
    }

    /**
     * This method prints a message and then sends the user back to eastChoice()
     */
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

    /**
     * This method plays if your code is correct
     */
    public static void correctCode() {
        System.out.printf(""" 
                ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
                Command?
                [A] Inspect door
                [B] Descend stairs
                [C] Return to East front room
                """);
        String decision = input.nextLine().toLowerCase();
        switch (decision) {
            case "a" -> aheadDoor();
            case "b" -> descendStairs();
            default -> eastChoice();
        }
    }

    /**
     * This method makes sure the user has necessary items before they go to the next room
     */
    public static void descendStairs() {
        //This if, else statement checks if the user has 3 pieces of paper and a key
        if (manager.hasItem("Paper") && manager.hasItem("Key")) {
            int paperCount = 0;
            //Loops through every item in the inventory
            for (InItem item : InventoryManager.getInventory()) {
                if (item.getName().equals("Paper")) {
                    paperCount = item.getQuantity();
                }
            }
            //Checks quantity of paper
            if (paperCount >= 3) {
                Basement.run();
            } else {
                //Not enough papers
                System.out.println("You are missing necessary items \nYou need 3 pieces of paper and a key");
                correctCode();
            }
        }else{
            //No key or no key and not enough papers
            System.out.println("You are missing necessary items \nYou need 3 pieces of paper and a key");
            correctCode();
        }
    }
    /**
     * This method will always play the same print line
     * This door is to the living room, and it can only be unlocked from the other side
     */
    public static void aheadDoor() {
        System.out.println("The door is locked");
        correctCode();
    }
}
