import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int numberToGuess = rand.nextInt(100) + 1;
        int userGuess;
        int maxAttempts = 3;
        int attempts = 0;

        System.out.println("🎮 Welcome to Number Guessing Game!");
        System.out.println("Guess a number between 1 and 100");
        System.out.println("You have only 3 chances!");
      //System.out.println("[DEBUG] Number to guess: " + numberToGuess); // For debugging

        while (attempts < maxAttempts) {
            System.out.print("Enter your guess: ");
            userGuess = sc.nextInt();
            attempts++;

            if (userGuess < numberToGuess) {
                System.out.println("Too low! 📉");
            } else if (userGuess > numberToGuess) {
                System.out.println("Too high! 📈");
            } else {
                System.out.println("🎉 Correct! You guessed it in " + attempts + " attempts.");
                sc.close();
                return;
            }
        }

        System.out.println("❌ Sorry! You've used all your chances.");
        System.out.println("The correct number was: " + numberToGuess);
        sc.close();
    }
}
