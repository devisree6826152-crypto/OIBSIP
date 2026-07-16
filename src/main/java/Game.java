import java.util.Random;
import java.util.Scanner;

/**
 * Class representing a single round of the Number Guessing Game.
 * Handles the game flow, secret number generation, attempt counting, guess processing, and results.
 */
public class Game {

    /**
     * Orchestrates a single round of the game.
     *
     * @param scanner     The shared single Scanner instance
     * @param tracker     The ScoreTracker instance to log the round result
     * @param roundNumber The current round sequence number
     */
    public void playRound(Scanner scanner, ScoreTracker tracker, int roundNumber) {
        System.out.println("\n--- Starting Round " + roundNumber + " ---");
        
        Difficulty difficulty = selectDifficulty(scanner);
        int secretNumber = generateSecretNumber(difficulty);
        int maxAttempts = difficulty.getMaxAttempts();
        boolean won = false;
        int attemptsTaken = 0;

        System.out.printf("Difficulty selected: %s. Guess a number between 1 and %d. You have %d attempts.%n", 
                difficulty.getDisplayName(), difficulty.getMaxRange(), maxAttempts);
        System.out.println();

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            attemptsTaken = attempt;
            // Display: Attempt X of Y
            System.out.printf("Attempt %d of %d%n", attempt, maxAttempts);
            
            int guess = InputHelper.readGuess(scanner, difficulty.getMaxRange());
            won = processGuess(guess, secretNumber);
            
            if (won) {
                break;
            }
            System.out.println(); // Add blank line for readability after each guess
        }

        // Show round ending details
        showResult(won, attemptsTaken, secretNumber);

        // Record the round outcome in ScoreTracker
        tracker.recordRound(roundNumber, won, attemptsTaken);
    }

    /**
     * Prompts the player to select difficulty.
     *
     * @param scanner The shared single Scanner instance
     * @return The chosen Difficulty
     */
    public Difficulty selectDifficulty(Scanner scanner) {
        return InputHelper.readDifficulty(scanner);
    }

    /**
     * Generates a secret random number between 1 and maxRange (inclusive) for the specified difficulty.
     *
     * @param difficulty The chosen Difficulty level
     * @return The secret random number
     */
    public int generateSecretNumber(Difficulty difficulty) {
        Random random = new Random();
        return random.nextInt(difficulty.getMaxRange()) + 1;
    }

    /**
     * Processes a single guess, compares it to the secret number, prints feedback,
     * and returns whether the guess was correct.
     *
     * @param guess        The player's guess
     * @param secretNumber The secret random number to match
     * @return true if the guess is correct, false otherwise
     */
    public boolean processGuess(int guess, int secretNumber) {
        if (guess == secretNumber) {
            System.out.println("Correct!");
            return true;
        } else if (guess > secretNumber) {
            System.out.println("Too High!");
            return false;
        } else {
            System.out.println("Too Low!");
            return false;
        }
    }

    /**
     * Displays the round final outcome messages.
     *
     * @param won          Whether the round was won
     * @param attempts     The number of attempts taken
     * @param secretNumber The secret number (to show if the player lost)
     */
    public void showResult(boolean won, int attempts, int secretNumber) {
        System.out.println();
        if (won) {
            System.out.println("Congratulations!");
            System.out.printf("You guessed the number in %d attempts.%n", attempts);
        } else {
            System.out.println("You Lost!");
            System.out.printf("The correct number was %d%n", secretNumber);
        }
        System.out.println();
    }
}
