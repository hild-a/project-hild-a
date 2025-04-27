/***
 * This program plays choices for basement room
 */

import java.util.Scanner;
import java.util.ArrayList;

public class baseTwo {
    static Scanner input = new Scanner(System.in);
    static InventoryManager manager = new InventoryManager();
    private static boolean playedShelves = false;

    public static void run() {
        System.out.printf("""
                You enter the next room
                There are rows of shelves containing ancient looking artifacts and jars filled with various specimens
                At the other end of the room is a large metal door and to the right of it is a table with a balance scale 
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
                [A] Inspect shelves
                [B] Inspect scale
                
                """);
        //This runs the method the user selects and converts input to lowercase
        String choice = input.nextLine().toLowerCase();
        switch (choice) {
            case "a" -> shelves();
            case "b" -> scale();
            default -> basementChoice();
        }
    }
    /** */
    public static void shelves() {
        if (playedShelves) {
            System.out.println("You have already searched this area");
            basementChoice();
        } else {
            System.out.printf("""
                You walk along the shelf, inspecting each item
                You see a jar marked "Case 1" that holds a preserved octopus
                The animal has a piece of rolled paper in one of it's tentacles
                You open the jar and pry the note from its grasp
                You unroll it see it has the letter U written on it
                """);
            System.out.println("It is added to your inventory");
            manager.addItem("Paper", 1);
            System.out.println("Current Inventory: " + manager.getInventory());
            //Sets playedShelves boolean to true
            playedShelves = true;
            basementChoice();
        }
    }
    /** */
    public static void scale() {
        System.out.printf(""" 
                The scale had two trays
                The tray on the left held a weight labeled "17 lbs"
                The tray on the right was empty
                At the base of the pedestal there were three jars
                The jars were unlabeled, one held blue liquid, one held red liquid,
                And the last held green liquid
                You noticed only two jars could fit in the empty tray on the scale
                """);
        scaleChoice();
    }
    /** */
    public static void scaleChoice() {
        System.out.printf("""
                ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
                Command?
                [A] Place the blue and red jars on the scale
                [B] Place the blue and green jars on the scale
                [C] Place the red and green jars on the scale
                [D] Exit the scale
                
                """);
        //This assigns the choice user selects and converts input to lowercase
        String choice = input.nextLine().toLowerCase();
        if (choice.equals('a')) {
            System.out.printf("""
                        The left tray tips lower than the right
                        The scale reads "12 lbs"
                        Nothing happens
                        """);
            input.nextLine();
            scale();
        } else if (choice.equals('b')) {
            System.out.printf("""
                    The right tray tips lower than the left
                    The scale reads "25 lbs"
                    Nothing happens
                    """);
            input.nextLine();
            scale();
        } else if (choice.equals('c')) {
            System.out.printf("""
                    The scales trays line up
                    The door to the left unlocks and swings open
                    """);
        } else if (choice.equals('d')) {
            basementChoice();
        } else {
            scaleChoice();
        }
    }
}