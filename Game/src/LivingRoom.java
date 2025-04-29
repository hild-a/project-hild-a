/***
 * This class is for the living room puzzles. Users will only get to play the door puzzle once
 */

import java.util.Scanner;
import java.util.ArrayList;

public class LivingRoom {
    static Scanner input = new Scanner(System.in);
    static InventoryManager manager = new InventoryManager();
    //Declaring booleans to keep track of whether these methods have been played
    private static boolean playedCouch = false; //used to track if user has played the couch method
    private static boolean playedThree = false;

    public static void run() {
        System.out.printf("""
                
                You enter the living room
                There is a couch on the wall to the West, to the East there are three doors
                """);
        choiceLiving();
    }

    /**
     * This method gives the user options of things to do in the living room
     */
    public static void choiceLiving() {
        System.out.printf("""
                ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
                Command?
                [A] Inspect the doors
                [B] Inspect the couch
                [C] Go to foyer
                """);
        //This runs the class/method the user selects and converts input to lowercase
        String choice = input.nextLine().toLowerCase();
        switch (choice) {
            case "a" -> doors();
            case "b" -> couch();
            default -> Foyer.run();
        }
    }

    /**
     * This method gives the user an item
     * if the user plays this method more than once then they receive a different message
     */
    public static void couch() {
        if(playedCouch) {
            System.out.println("You have already searched this area");
        } else {
            System.out.println("You search the couch and find a piece of paper with the letter N written on it");
            System.out.println("It is added to your inventory");
            manager.addItem("Paper", 1);
            System.out.println("Current Inventory: " + manager.getInventory());
            playedCouch = true;
            choiceLiving();
    }
}

    /**
     * This method runs the door game
     * Players get once chance to play this
     * correct answer to move ahead is 3
     * Other door methods give special optional items
     */
    public static void doors() {
        System.out.printf("""
                
                You turn toward the doors
                A sign above them says,
                "Only one door tells the truth"
                """);
        System.out.println(" ");
        System.out.println("     [1]            [2]            [3]");
        System.out.println("+-----------+  +-----------+  +-----------+");
        System.out.println("|    The    |  |    The    |  |    Door   |");
        System.out.println("| treasure  |  |  Treasure |  |     1     |");
        System.out.println("|    is     |  |   is not  |  |     is    |");
        System.out.println("|  behind   |  |   behind  |  |   lying   |");
        System.out.println("|  door 2   |  |   door 3  |  |           |");
        System.out.println("|           |  |           |  |           |");
        System.out.println("+-----------+  +-----------+  +-----------+");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.printf("""
                Command?
                [A] Door 1
                [B] Door 2
                [C] Door 3
                [D] Continue searching room
                """);
        String choice = input.nextLine().toLowerCase();
        switch (choice) {
            case "a" -> doorOne();
            case "b" -> doorTwo();
            case "c" -> doorThree();
            default -> choiceLiving();
        }
    }

    /**
     * This method will give the user an item when it is first selected
     * If the user has already selected a door then they will be sent back to choiceLiving()
     */
    public static void doorOne() {
        if (manager.hasItem("Lock pick") || manager.hasItem("Crowbar") || playedThree) {
            System.out.println("You try the handle, the door is now locked");
            choiceLiving();
        }else {
            System.out.println("You picked the wrong door but you receive +1 lock pick set for trying");
            manager.addItem("Lock pick", 1);
            System.out.println("Current Inventory: " + manager.getInventory());
            choiceLiving();
        }
    }
    /**
     * This method will give the user an item when it is first selected
     * If the user has already selected a door they will be sent back to choiceLiving()
     */
    public static void doorTwo() {
        if (manager.hasItem("Crowbar") || manager.hasItem("Lock pick") || playedThree) {
            System.out.println("You try the handle, the door is now locked");
            choiceLiving();
        } else {
            System.out.println("You picked the wrong door but you receive +1 rope for trying");
            manager.addItem("Crowbar", 1);
            System.out.println("Current Inventory: " + manager.getInventory());
            choiceLiving();
        }
    }

    /**
     * This method will always play the thirdDoor() method if door three is the users first choice
     * If the user has already selected a door and received one of the items then they will be sent back to
     * choiceLiving()
     */
    public static void doorThree() {
        if (manager.hasItem("Crowbar") || manager.hasItem("Lock pick")) {
            System.out.println("You try the handle, the door is now locked");
            choiceLiving();
        } else {
            System.out.printf("""
                    
                    You picked the correct door
                    It opens to a a hallway
                    There is another door straight ahead and a dark staircase to the left that descends into darkness
                    """);
            playedThree = true;
            thirdDoor();
        }
    }

    /**
     * This method plays if door three is your first choice
     */
    public static void thirdDoor() {
        System.out.printf(""" 
                ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
                Command?
                [A] Inspect door
                [B] Descend stairs
                [C] Return to living room
                """);
        String choice = input.nextLine().toLowerCase();
        switch (choice) {
            case "a" -> doorAhead();
            case "b" -> stairsDescend();
            default -> choiceLiving();
        }
    }

    /**
     * This method will always play the same print line
     * This door is to the office, and it can only be unlocked from the other side
     */
    public static void doorAhead() {
        System.out.println("The door is locked");
        thirdDoor();
    }
    /**
     * This method makes sure the user has necessary items before they go to the next room
     */
    public static void stairsDescend() {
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
                System.out.println("You are missing necessary items \nYou need 3 pieces of paper and a key");
                thirdDoor();
            }

        }
    }
}
