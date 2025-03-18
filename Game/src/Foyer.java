/**
 * This program plays when the player is if the Foyer area.
 * The player will be given options to go to the living room or front rooms
 */

import java.util.Scanner;
import java.util.ArrayList;

public class Foyer {
    static Scanner input = new Scanner(System.in);
    static InventoryManager manager = new InventoryManager();
    public static void main(String[] args) {

        System.out.printf("""
                You step into the foyer
                There is a door to the North, a door to the East, and a door to the West
                """);
        choiceFoyer();
    }
    public static void choiceFoyer() {
        System.out.printf("""
          ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
          Command?
          [A] Door to the North
          [B] Door to the East
          [C] Door to the West
          """);
        //This runs the class the user selects and converts input to lowercase
        String choice = input.nextLine().toLowerCase();
        switch (choice) {
            case "a" -> {
                //livingroom
            }
            case "b" -> {
                EFrontRoom eFrontRoom = new EFrontRoom();
                eFrontRoom.enter();
            }
            default -> {
                WFrontRoom wFrontRoom = new WFrontRoom();
            wFrontRoom.enter();
            }
        }
    }
}
