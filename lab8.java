/*
 * CS 325  Lab 8  Guessing Game Binary Search
 *  Dylan Neese
 *  October 29, 2025
 * Description- AI CHatbot number guesser using binary search
 */

 import java.util.Scanner;

 public class lab8 {
 
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("CS325 AI Bot Guessing Game …");
         System.out.println();
 
         // Get the largest number 
         System.out.print("Enter the largest number: ");
         int max = input.nextInt();
 
         // Set starting limit
         int low = 1;
         int high = max;
         int guessCount = 0;
         boolean found = false;
 
         // (log2(n))
         int maxGuesses = (int) Math.ceil(Math.log(max) / Math.log(2));
         System.out.println("\nPick a number between 1 and " + max + " but don’t tell me.");
         System.out.println("I can guess your number in " + maxGuesses + " guesses.\n");
 
         // guessing loop
         while (!found && low <= high) {
             int guess = (low + high) / 2;
             guessCount++;
 
             System.out.print("Guess #" + guessCount + ": Is your number " + guess + "? (y/n): ");
             String response = input.next().toLowerCase();
 
             if (response.equals("y")) {
                 found = true;
                 System.out.println("\nI was able to guess your number in " + guessCount + " guesses!");
                 break;
             } else if (response.equals("n")) {
                 System.out.print("Is your number higher or lower than " + guess + "? (h/l): ");
                 String direction = input.next().toLowerCase();
 
                 if (direction.equals("h")) {
                     low = guess + 1;
                 } else if (direction.equals("l")) {
                     high = guess - 1;
                 } else {
                     System.out.println("Invalid response. Please enter 'h' or 'l'.");
                 }
 
                 // Detect inconsistent responses
                 if (low > high) {
                     System.out.println("\nInconsistent answers detected!");
                     System.out.println("It’s impossible based on previous responses.");
                     break;
                 }
 
             } else {
                 System.out.println("Invalid response. Please enter 'y' or 'n'.");
             }
         }
 
         if (!found && low <= high) {
             System.out.println("\nI couldn’t find your number, maybe you made a mistake?");
         }
 
         input.close();
     }
 }
 