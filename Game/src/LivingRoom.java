/***
 * This class is for the living room puzzles. Users will only get to play the door puzzle once
 */

import java.util.Scanner;
import java.util.ArrayList;

public class LivingRoom {
    static Scanner input = new Scanner(System.in);
    static InventoryManager manager = new InventoryManager();

    public static void run() {
        System.out.printf("""
                You enter the living room
                There is a couch on the wall to the West, to the East there are three doors
                """);
    }

    public static void choiceLiving() {
        System.out.printf("""
                ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
                Command?
                [A] Inspect the doors
                [B] Inspect the couch
                [C] Leave living room
                """);
        //This runs the class/method the user selects and converts input to lowercase
        String choice = input.nextLine().toLowerCase();
        switch (choice) {
            case "a" -> doors();
            case "b" -> EFrontRoom.run();
            default -> Foyer.run();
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
                [D] Quit
                """);
        String choice = input.nextLine().toLowerCase();
        switch (choice) {
            case "a" -> doorOne();
            case "b" -> doorTwo();
            case "c" -> Basement.run();
            default -> choiceLiving();
        }
    }
    public static void doorOne() {
        System.out.println("You picked the wrong door but you receive +1 lock pick set for trying");
        manager.addItem("Lock pick", 1);
        choiceLiving();
    }
    public static void doorTwo() {
        System.out.println("You picked the wrong door but you receive +1 rope for trying");
        manager.addItem("Rope", 1);
        choiceLiving();
    }
}