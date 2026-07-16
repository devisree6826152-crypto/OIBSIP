import java.util.Scanner;

/**
 * Utility helper class for managing and validating console user input.
 * Handles difficulty selection, guess range validation, and replay prompts.
 */
public class InputHelper {

    /**
     * Prompts the player to select a difficulty level and returns the chosen Difficulty.
     * Continues prompting on invalid input.
     *
     * @param scanner The single shared Scanner instance
     * @return The chosen Difficulty enum
     */
    public static Difficulty readDifficulty(Scanner scanner) {
        while (true) {
            System.out.println("Select Difficulty Level:");
            System.out.println("1. Easy   (Range: 1-50, Attempts: 10)");
            System.out.println("2. Medium (Range: 1-100, Attempts: 7)");
            System.out.println("3. Hard   (Range: 1-200, Attempts: 5)");
            System.out.print("Enter choice (1-3): ");

            String input = scanner.nextLine();
            if (input == null || input.trim().isEmpty()) {
                System.out.println("Error: Input cannot be empty. Please enter 1, 2, or 3.");
                System.out.println();
                continue;
            }

            try {
                int choice = Integer.parseInt(input.trim());
                switch (choice) {
                    case 1:
                        return Difficulty.EASY;
                    case 2:
                        return Difficulty.MEDIUM;
                    case 3:
                        return Difficulty.HARD;
                    default:
                        System.out.println("Error: Invalid choice. Please choose 1, 2, or 3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid numeric input. Please enter a valid number (1, 2, or 3).");
            }
            System.out.println();
        }
    }

    /**
     * Prompts the player for a guess within the range [1, maxRange] and returns it.
     * Rejects letters, blanks, empty, and out of range inputs.
     *
     * @param scanner  The single shared Scanner instance
     * @param maxRange The maximum boundary of the current range
     * @return A valid guess integer
     */
    public static int readGuess(Scanner scanner, int maxRange) {
        while (true) {
            System.out.printf("Enter your guess (1-%d): ", maxRange);
            String input = scanner.nextLine();
            
            if (input == null || input.trim().isEmpty()) {
                System.out.println("Error: Input cannot be empty. Please enter a number.");
                continue;
            }

            try {
                int guess = Integer.parseInt(input.trim());
                if (guess < 1 || guess > maxRange) {
                    System.out.printf("Error: Guess is out of range. Please enter a number between 1 and %d.%n", maxRange);
                } else {
                    return guess;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Non-numeric input. Please enter a valid integer.");
            }
        }
    }

    /**
     * Prompts the player if they wish to play again and returns a boolean value.
     * Rejects empty/invalid text input and continues prompting until a valid response is entered.
     *
     * @param scanner The single shared Scanner instance
     * @return true if the user wants to play again (Y/yes), false otherwise (N/no)
     */
    public static boolean readPlayAgain(Scanner scanner) {
        while (true) {
            System.out.print("Play Again? (Y/N): ");
            String input = scanner.nextLine();

            if (input == null || input.trim().isEmpty()) {
                System.out.println("Error: Input cannot be empty. Please enter Y or N.");
                continue;
            }

            String cleanedInput = input.trim().toLowerCase();
            if (cleanedInput.equals("y") || cleanedInput.equals("yes")) {
                return true;
            } else if (cleanedInput.equals("n") || cleanedInput.equals("no")) {
                return false;
            } else {
                System.out.println("Error: Invalid input. Please type 'Y' for Yes or 'N' for No.");
            }
        }
    }
}
