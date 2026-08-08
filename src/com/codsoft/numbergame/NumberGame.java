package com.codsoft.numbergame;

import java.util.Random;
import java.util.Scanner;

// Number Guessing Game
// User has 7 attempts to guess a random number between 1 and 100.
public class NumberGame {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("       NUMBER GUESSING GAME");
        System.out.println("=================================");
        System.out.println("Guess a number between 1 and 100.");
        System.out.println("You have 7 attempts.");
        // Scanner is used to take input from the user
        // Random is used to generate the secret number
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        // Controls whether the user wants to play another round
        // Stores the score accumulated across all rounds
        String playAgain = "y";
        int totalScore = 0;

        while (playAgain.equalsIgnoreCase("y")) {

            // Variables for the current round
            int score = 0;
            int secretNumber = random.nextInt(100) + 1;
            boolean guessedCorrectly = false;
            int attempts = 0;

            // Allow the user a maximum of 7 valid attempts
            while (!guessedCorrectly && attempts < 7) {

                System.out.println("Attempt " + (attempts + 1) + "/7");
                System.out.print("Enter any guess: ");

                // Check whether the user entered a valid integer
                if (!sc.hasNextInt()) {
                    System.out.println("Invalid input! Please enter a number.");
                    sc.next();
                    continue;
                }

                int guess = sc.nextInt();

                // Check whether the number is within the allowed range
                if (guess < 1 || guess > 100) {
                    System.out.println("Please enter a number between 1 and 100.");
                    continue;
                }

                attempts++;

                if (guess == secretNumber) {
                    System.out.println("Congratulations! You guessed the correct number.");
                    guessedCorrectly = true;

                    // Calculate score based on the number of attempts
                    score = 110 - (attempts * 10);

                    System.out.println("You guessed it in " + attempts + " attempts!");
                    System.out.println("Your score: " + score);

                    totalScore += score;
                }
                else if (guess > secretNumber) {
                    System.out.println("Too High!");
                }
                else {
                    System.out.println("Too Low!");
                }
            }
            if (!guessedCorrectly) {
                System.out.println("Game Over!");
                System.out.println("The correct number was: " + secretNumber);
            }
            System.out.print("Do you want to play again? (y/n): ");
            playAgain = sc.next();
        }
        System.out.println("Final Total Score: " + totalScore);
    }
}