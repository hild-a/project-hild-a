import java.util.Scanner;
import java.util.ArrayList;

public class Start {
  static Scanner input = new Scanner(System.in);

  public static void main(String[] args) {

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
    front();
  }
public static void front() {
  System.out.printf("""
          It's night time, and the grounds are empty and quiet except for the winds and soft chirp of crickets in the
          distance. You stand in front of the mansion. Its face stretches to your right and left as far as the eye can see,
          each end disappearing into the darkness. You remember the tip you were given several weeks ago, slipped to you by
          a fellow parton in a local pub (for a fee of course). The letter said, "Wooden case Basement,"
          It was enough for you to take this risk to have a kind of wealth you've never experienced.
          Tonight is the last chance you have to collect your boon.
          
          You look up at your target.
          The front door is ahead of you. There is a window to your East and West.
          ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
          Command?
          [A] Inspect Door
          [B] Inspect West Window
          [C] Inspect East Window
          [D] Look around
          
          """);
  String choice = input.nextLine();
  switch (choice) {
    case "a" -> inspectDoor();
    case "b" -> westWindow();
    case "c" -> eastWindow();
    default -> lookAround();
  }
 }
public static void inspectDoor(){

 }
public static void westWindow(){

  }
public static void eastWindow(){

  }
public static void lookAround(){
    System.out.printf("""
                     You find a large rock in the garden
                     +1 rock added to inventory
                     """);
    manager.addItem("Rock", 1);
 }
}
