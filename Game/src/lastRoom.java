/***
 * This program plays choices for the last room and the game end
 */

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
public class lastRoom {
    static Scanner input = new Scanner(System.in);
    static InventoryManager manager = new InventoryManager();

    public static void run() {
        System.out.printf("""
                You enter the last room
                There is a window at the top of the wall, it is depressed about 2 feet into the ground
                You can see sunlight from the rising sun shinning through
                There is a small staircase that goes up to a pair of cellar doors
                There is a latch on the door that is shut and locked with a padlock
                Straight ahead is a small chest with a combination lock
                """);
        chest();
    }
    /**
     * This method prints options and runs a switch case statement
     */
    public static void chest() {
        String[] unlock = {"u", "n", "l", "o", "c", "k"};
        List<Character> userGuesses = new ArrayList<>();
        while (true) {
            for (int i = 0; i < unlock.length)
        }
        }
}
