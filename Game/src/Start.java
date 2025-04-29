/**
 * This program starts the game, and gives players their first option.
 */

import java.util.Scanner;
import java.util.ArrayList;

public class Start {
  static Scanner input = new Scanner(System.in);
  static InventoryManager manager = new InventoryManager();
  public static void main(String[] args) {

    //Prints title
    System.out.println(
            "__  __                 _             \n" +
                    "|  \\/  | __ _ _ __  ___(_) ___  _ __  \n" +
                    "| |\\/| |/ _` | '_ \\/ __| |/ _ \\| '_ \\ \n" +
                    "| |  | | (_| | | | \\__ \\ | (_) | | | |\n" +
                    "|_|  |_|\\__,_|_| |_|___/_|\\___/|_| |_|\n" +
                    "        | | | |_   _ _ __ | |_        \n" +
                    "        | |_| | | | | '_ \\| __|       \n" +
                    "        |  _  | |_| | | | | |_        \n" +
                    "        |_| |_|\\__,_|_| |_|\\__|"
    );
    //Runs method introduction()
    introduction();
  }
public static void introduction() {
    System.out.printf("""
            It's night time, and the grounds are empty and quiet except for the winds and soft chirp of crickets in the
            distance. You stand in front of the mansion. Its face stretches to your right and left as far as the eye can see,
            each end disappearing into the darkness. You remember the tip you were given several weeks ago, slipped to you by
            a fellow parton in a local pub, a copy of a will that described something valuable left behind in the basement of a mansion.
            There wasn't much else information, but it was enough for you to take the risk and search for it.
            Tonight is your last chance to collect this treasure before the owner's next of kin does tomorrow morning.
            
            You look up at the mansion
            The front door is ahead of you 
            There is a window to your East and West
            """);
    firstChoice();
}

    /**
     * This method gives the user options to investigate or enter rooms
     */
    public static void firstChoice() {
    System.out.printf("""
          You need to enter the house
          Type a letter and press enter to select a command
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

    /**
     * This method plays if the user selects a. The user will need to have "Rock" in their inventory to proceed
     * If user proceeds they will be taken to foyer.
      */
public static void inspectDoor(){
    //If, else statement determines if the user has "Rock" in their inventory
    if(manager.hasItem("Rock")){
      System.out.println("You use the rock to smash the lock and the door swings open");
        manager.removeItem("Rock", 1);
        Foyer.run();
    }else {
        System.out.println("The door is locked");
        firstChoice();
    }
 }
    /**
     * This method plays if the user selects b. The user will need to have "Rock" in their inventory
     * to proceed. If user proceeds they will be taken to West front room
     */
    public static void westWindow(){
    //If, else statement determines if the user has "Rock" in their inventory
    if(manager.hasItem("Rock")){
        System.out.println("You smash the window with the rock and climb inside");
        manager.removeItem("Rock", 1);
        WFrontRoom.run();
    }else {
        System.out.printf("""
                    
                    The window is locked 
                    You look inside, the lights are off and you see a dresser and a desk 
                    There is one door on the East wall
                    """);
        firstChoice();
    }
  }
    /**
     * This method plays if the user selects c. The user will need to have "Rock" in their inventory
     * to proceed. If user proceeds they will be taken to East front room
      */
public static void eastWindow(){
    //If, else statement determines if the user has "Rock" in their inventory
    if(manager.hasItem("Rock")){
        System.out.println("You smash the window with the rock and climb inside");
        manager.removeItem("Rock", 1);
        EFrontRoom.run();
    }else {
        System.out.printf("""
                   
                   The window is locked 
                   You look inside, the lights are off and you see a large leather chair and several paintings hung on the walls
                   There are two doors inside, one to the North and one to the West
                   """);
        firstChoice();
    }
  }
/**This method plays if the user selects d. This prints a message and adds a rock to user inventory
The user cannot move forward without the rock. The user cannot pick up rock more than once.
 */
public static void lookAround(){
    //If, else statement determines if the user has "Rock" in their inventory
   if(manager.hasItem("Rock")) {
       System.out.println("Nothing more to see here");
       firstChoice();
   }else {
       System.out.printf("""
               
               You find a large rock in the garden
               +1 rock added to inventory
               """);
       //adds 1 "Rock" to inventory
       manager.addItem("Rock", 1);
       firstChoice();
   }
 }
}
