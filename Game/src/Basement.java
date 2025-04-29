/***
 * This program plays choices for basement room
 */

import java.util.Scanner;
import java.util.ArrayList;

public class Basement {
    static Scanner input = new Scanner(System.in);
    static InventoryManager manager = new InventoryManager();
    //Declaring booleans to keep track of whether these methods have been played
    private static boolean playedBarrel = false;
    private static boolean playedDesk = false;

    public static void run() {
        System.out.printf("""
                
                You make your way down the staircase into a wine cellar
                There is a shelf of wine barrels on the walls to your left and right
                In the corner is a desk and a barrel that is not stacked with the others
                And there is a door straight a head
                """);
        basementChoice();
    }

    /**
     * This method prints options and runs a switch case statement
     */
    public static void basementChoice() {
        System.out.printf("""
                ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
                Command?
                [A] Inspect desk
                [B] Inspect barrel
                [C] Inspect door
                
                """);
        //This runs the method the user selects and converts input to lowercase
        String choice = input.nextLine().toLowerCase();
        switch (choice) {
            case "a" -> desk();
            case "b" -> inspectBarrel();
            case "c" -> door();
            default -> basementChoice();
        }
    }

    /**
     * This method plays two different messages depending on if the user has played this method before
     */
    public static void desk() {
        if (playedDesk) {
            System.out.printf("""
                    
                    You pick up the letter again
                    It said this:
                    
                    No more than two in a row, X equals zero
                    
                    """);
            basementChoice();
        } else {
            System.out.printf("""
                    
                    You inspect the desk
                    There is a drawer on the front with a bolt that accepts a key
                    You take the key you found from your pocket and unlock it
                    Inside is a letter that says this:
                    
                    No more than two in a row, X count equals zero
                    
                    """);
            //Sets playedDesk boolean to true
            playedDesk = true;
            manager.removeItem("Key", 1);
            basementChoice();
        }
    }
        /**This method give the player another note and prints a message if the user plays it more than once */
        public static void inspectBarrel() {
            if (playedBarrel) {
                System.out.println("You have already searched this area");
                basementChoice();
            } else {
                System.out.printf("""
                        
                        You remove the top of the barrel
                        It is empty except for a piece of paper with the letter L written on it
                        """);
                System.out.println("It is added to your inventory");
                manager.addItem("Paper", 1);
                System.out.println("Current Inventory: " + manager.getInventory());
                //Sets playedBarrel boolean to true
                playedBarrel = true;
                basementChoice();
            }
        }
        /**This method prompts a puzzle, the answer is X */
        public static void door() {
            System.out.printf("""
                    
                    You look at the door
                    There is a a screen displaying a grid that is filled in with Xs and Os
                    The top left square is empty
                    Under the screen is a pair of buttons
                    
                    """);
            System.out.printf("""
                    +-----+-----+-----+-----+-----+-----+
                    |     |  O  |  X  |  O  |  X  |  O  |
                    +-----+-----+-----+-----+-----+-----+
                    |  O  |  X  |  x  |  O  |  X  |  O  |
                    +-----+-----+-----+-----+-----+-----+
                    |  X  |  O  |  O  |  X  |  O  |  X  |
                    +-----+-----+-----+-----+-----+-----+
                    |  x  |  O  |  O  |  X  |  X  |  O  |
                    +-----+-----+-----+-----+-----+-----+
                    |  O  |  X  |  X  |  O  |  O  |  X  |
                    +-----+-----+-----+-----+-----+-----+
                    |  O  |  X  |  O  |  X  |  O  |  X  |
                    +-----+-----+-----+-----+-----+-----+
                    
                                   [X]  [O]
                    
                    """);
            doorPuzzle();
        }
        /**This method prompts a choice of the door puzzle */
        public static void doorPuzzle() {
            System.out.printf("""
                    ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
                    Command?
                    [X] Press X button 
                    [O] Press O button
                    [C] Exit puzzle 
                    
                    """);
            doorGuess();

        }
        /**This method decides if the users guess is correct */
        public static void doorGuess() {
            //This assigns the choice user selects and converts input to lowercase
            String choice = input.nextLine().toLowerCase();
            switch (choice) {
                case "x":
                    if (playedBarrel) {
                        System.out.printf("""
                                
                                You press the button and the door swings open
                                """);
                        baseTwo.run();
                        break;
                    }else {
                        System.out.printf("""
                                
                                The door unlocks, but you are missing something
                                Search the room again
                                """);
                        basementChoice();
                        break;
                    }
                case "o":
                System.out.printf("""
                        
                        You push the button
                        Nothing happens
                        """);
                doorPuzzle();
                case "c":
                basementChoice();
                default:
                    doorPuzzle();
            }
        }
    }


