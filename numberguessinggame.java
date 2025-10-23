import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int numberToGuess = random.nextInt(100) + 1; // random number between 1-100
        int userGuess = 0;
        int attempts = 0;

        System.out.println("===================================");
        System.out.println("     🎯 Welcome to Guess Game!     ");
        System.out.println("===================================");
        System.out.println("I'm thinking of a number between 1 and 100...");
        System.out.println("Can you guess it? Let's go!\n");

        // Game loop
        while (userGuess != numberToGuess) {
            System.out.print("Enter your guess: ");
            
            // Handle invalid input
            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number!");
                sc.next(); // clear invalid input
                continue;
            }

            userGuess = sc.nextInt();
            attempts++;

            if (userGuess < numberToGuess) {
                System.out.println("Too low! Try again.\n");
            } else if (userGuess > numberToGuess) {
                System.out.println("Too high! Try again.\n");
            } else {
                System.out.println("\n🎉 Congratulations! You guessed the number " + numberToGuess + " correctly!");
                System.out.println("It took you " + attempts + " attempts.");
            }
        }

        System.out.println("\nThanks for playing!");
        sc.close();
    }
}