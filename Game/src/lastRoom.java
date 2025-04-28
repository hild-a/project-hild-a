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
     * This method prints a message and then plays chestLock()
     */
    public static void chest() {
        String[] unlock = {"u", "n", "l", "o", "c", "k"};
        System.out.printf("""
                You kneel in front of the chest and examine the lock
                There are six dials that only use letters
                Only one letter is filled in:
                
                * * * * C * 
                
                You remember the notes you collected 
                and the letters written on them:
                [L] [K] [U] [O] [N] 
                
                """);
        chestLock();
    }
    /**
     * This method allows the user to guess a word and then checks if it is correct
     * the correct guess in UNLOCk
     */
    public static void chestLock() {
        System.out.println("Type in a word and press enter to guess:");
        String guess = scanner.nextLine().toLowerCase();
        char[] userGuess = guess.toCharArray();
        String correctGuess = "unlock";
        //Checks if the guess is valid
        if (isValidWord(guess)) {
            //Plays if the guess is correct
            if (guess.equals(correctGuess)) {

            } else {
                System.out.printf("""
                        
                        The lock doesn't open
                        Try again
                        
                        """);
                chestLock();
            }
        //This plays if the guess does not pass isValidWord()
        } else {
            System.out.println("This lock only accepts 6 letters");
            chestLock();
        }
    }
    /** */
    private static boolean isValidWord(String str) {
        //Checks for null and word length
        if (str == null || str.length() != 6) {
            //If the guess is empty or longer or shorter than 6 letters then return false
            return false;
        }
        //If any character is not a letter, it's not a valid word
        for (char c : str.toCharArray()) {
            if (!Character.isLetter(c)) {
                return false;
            }
        }
        //returns if all characters are letters and length is 6
        return true;
    }

}
