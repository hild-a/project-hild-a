/***
 * This program plays choices for the last room and the game end
 */

import java.util.Scanner;
import java.util.ArrayList;
public class lastRoom {
    static Scanner input = new Scanner(System.in);
    static InventoryManager manager = new InventoryManager();

    public static void run() {
        System.out.printf("""
                You enter the last room
                To your left there is a window at the top of the wall
                It is depressed about 2 feet into the ground
                You can see sunlight from the rising sun shinning through
                To your right there is a small staircase that goes up to a pair of cellar doors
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
     * the correct guess in UNLOCK
     */
    public static void chestLock() {
        System.out.println("Type in a word and press enter to guess:");
        String guess = input.nextLine().toLowerCase();
        char[] userGuess = guess.toCharArray();
        String correctGuess = "unlock";
        //Checks if the guess is valid
        if (isValidWord(guess)) {
            //Plays if the guess is correct
            if (guess.equals(correctGuess)) {
                treasure();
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
            System.out.println(" \n");
            chestLock();
        }
    }
    /**This method checks the length of word and if it only contains letters */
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
    /**
     * This method plays after the user opens the chest
     * Then it plays a different ending depending on what item the user collected in the living room
     */
    public static void treasure() {
        System.out.printf("""
                        
                        The lock clicks and the lid of the chest opens
                        Inside is velvet bag that weighs a few ounces
                        
                        Before you can open the bag you hear a car pull into the driveway
                        You quickly put the bag into your pocket 
                        """);
        if (manager.hasItem("Lock pick")){
            System.out.printf("""
                    
                    You remember the lock pick you found earlier,
                    and go to the cellar doors then start working on the lock
                    It unlocks, the doors swing open, and as soon as your eyes adjust to the sunlight 
                    you realize you are face to face with a pair of police officers
                    
                    You are going to take a break from treasure hunting for a long time...
                    """);
        }else if (manager.hasItem("Crowbar")){
            System.out.printf("""
                    
                    You remember the crowbar you picked up earlier,
                    and run to the window to your left
                    You pry the window up and pull yourself up and out of the basement
                    You book it into the woods and within several hours you waiting in an airport terminal
                    You finally pull the bag out of your pocket and open it
                    Inside is a key and a folded letter
                    Written on the inside is another home address...
                    """);
        }else {
            System.out.printf("""
                    
                    You cannot escape through the window or cellar doors 
                    so you turn around and retrace your way through the house and leave the way you came in
                    You book it into the woods and within several hours you waiting in an airport terminal
                    You finally pull the bag out of your pocket and open it
                    Inside is a key and a folded letter
                    Written on the inside is another home address...
                    """);
        }
    }
}
