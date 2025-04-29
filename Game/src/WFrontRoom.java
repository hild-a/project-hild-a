/**
 * This program will run the choices for the West front room
 */

import java.util.Scanner;
import java.util.ArrayList;

public class WFrontRoom {
    static Scanner input = new Scanner(System.in);
    static InventoryManager manager = new InventoryManager();
    //Declaring booleans to keep track of whether these methods have been played
    private static boolean playedDresser = false;
    private static boolean playedDesk = false;

    public static void run() {
        System.out.printf("""
                
                you enter the west front room
                There is a door to the East, a dresser in the corner, and
                a desk stands against the West wall
                """);
        westChoice();
    }
    /**
     * This method prints options and runs a switch case statement
     */
    public static void westChoice() {
        System.out.printf("""
          ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
          Command?
          [A] Inspect desk
          [B] Inspect dresser
          [C] Go to foyer
          """);
        //This runs the method the user selects and converts input to lowercase
        String choice = input.nextLine().toLowerCase();
        switch (choice) {
            case "a" -> inspectDesk();
            case "b" -> inspectDresser();
            default -> Foyer.run();
        }
    }

    /**
     * This method gives the player a key the first time they play it
     * if the method is played again it prints a message and sends them back to westChoice() method
     */
    public static void inspectDresser() {
        //If playedDresser = true then this message will print and westChoice() will play
        if(playedDresser){
            System.out.println("You have already searched this area");
            westChoice();
        }else {
            System.out.println("You search the dresser and find a key");
            System.out.println("It is added to your inventory");
            manager.addItem("Key", 1);
            System.out.println("Current Inventory: " + manager.getInventory());
            playedDresser = true;
            westChoice();
        }
    }
    /**
     * This method gives the player a paper with the letter K on it the first time they play it
     * if the method is played again it prints a message and sends them back to westChoice() method
     */
    public static void inspectDesk() {
        //If playedDesk = true then this message will print and westChoice() will play
        if(playedDesk){
            System.out.println("You have already searched this area");
            westChoice();
        }else {
            System.out.println("You search the desk and find a piece of paper with the letter K written on it");
            System.out.println("It is added to your inventory");
            manager.addItem("Paper", 1);
            System.out.println("Current Inventory: " + manager.getInventory());
            playedDesk = true;
            westChoice();
        }
    }
}