/***
 * This program plays choices for the second basement room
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
        twoChoice();
    }
    /**
     * This method prints options and runs a switch case statement
     */
    public static void twoChoice() {
        System.out.printf("""
                ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
                Command?
                [A] Inspect shelves
                [B] Inspect Door
                [C] Inspect scale
                
                """);
        //This runs the method the user selects and converts input to lowercase
        String choice = input.nextLine().toLowerCase();
        switch (choice) {
            case "a" -> shelves();
            case "b" -> door();
            case "c" -> scale();
            default -> twoChoice();
        }
    }
    /**This method plays if the user selects shelves */
    public static void shelves() {
        //Plays if the user has already played this method
        if (playedShelves) {
            System.out.println("You have already searched this area");
            twoChoice();
        //Plays if this is the users first time playing this method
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
            twoChoice();
        }
    }
    /**This method prints if the user selects inspect door*/
    public static void door() {
        System.out.printf("""
                
                You try the handle
                The door is locked
                """);
        twoChoice();
    }
    /**This method plays if the user selects inspect scale */
    public static void scale() {
        System.out.printf("""
                 
                The scale had two trays
                The tray on the left holds a weight labeled "15 lbs"
                The tray on the right is empty
                At the base of the pedestal there are four jars
                The jars are unlabeled, one holds a blue liquid, one holds a red liquid,
                one holds a green liquid, and one holds a yellow liquid
                Only the yellow jar has a weight labeled on it: "5 lbs"
                You notice only two jars can fit in the empty tray on the scale
                """);
        scaleChoice();
    }
    /**This method plays after the scale method. Correct choice is c*/
    public static void scaleChoice() {
        System.out.printf("""
                ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
                Select which combination of jars to put on the scale
                [A] Blue and red
                [B] Blue and green
                [C] Blue and yellow
                [D] Red and green
                [E] Red adn yellow
                [F] Green and yellow
                [G] Exit the scale
                
                """);
        //This assigns the choice user selects and converts input to lowercase
        String choice = input.nextLine().toLowerCase();
        //This if else statement plays different messages and methods depending on the users choice
        switch (choice) {
            case "a":
            System.out.printf("""
                        
                        The left tray tips lower than the right
                        The scale reads "12 lbs"
                        Nothing happens
                        """);
            scaleChoice();
            break;
            case "b":
            System.out.printf("""
                    
                    The right tray tips lower than the left
                    The scale reads "17 lbs"
                    Nothing happens
                    """);
            scaleChoice();
            break;
            case "c":
                if (playedShelves) {
                    System.out.printf("""
                            
                            The scales trays line up
                            The door to the left unlocks and swings open
                            """);
                    lastRoom.run();
                    break;
                }else {
                    System.out.println("""
                            
                            The scales trays line up
                            The door unlocks, but you are missing something
                            Search the room again
                            """);
                    twoChoice();
                    break;
                }
            case "d":
                System.out.printf("""
                        
                        The left tray tips lower than the right
                        The scale reads "9 lbs"
                        Nothing happens
                        """);
                scaleChoice();
                break;
            case "e":
                System.out.printf("""
                        
                        The left tray tips lower than the right
                        The scale reads "7 lbs"
                        Nothing happens
                        """);
                scaleChoice();
                break;
            case "f":
                System.out.printf("""
                        
                        The left tray tips lower than the right
                        The scale reads "12 lbs"
                        Nothing happens
                        """);
                scaleChoice();
                break;
            case "g":
            twoChoice();
            break;
            default:
            scaleChoice();
            break;
        }
    }
}