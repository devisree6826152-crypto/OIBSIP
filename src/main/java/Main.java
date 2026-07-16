import java.util.Scanner;

/**
 * Entry point for the Number Guessing Game console application.
 * Manages the main game loop, shared Scanner instance, round counter, and ScoreTracker.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("      WELCOME TO THE NUMBER GUESSING GAME");
        System.out.println("=========================================");
        
        Scanner scanner = new Scanner(System.in);
        ScoreTracker tracker = new ScoreTracker();
        Game game = new Game();
        int roundCounter = 1;

        try {
            boolean playAgain = true;
            while (playAgain) {
                game.playRound(scanner, tracker, roundCounter);
                roundCounter++;
                
                playAgain = InputHelper.readPlayAgain(scanner);
            }
        } finally {
            // Close Scanner before program termination to prevent resource leaks
            scanner.close();
            // Display final score summary on exit
            tracker.printSummary();
            System.out.println("Thank you for playing! Goodbye.");
        }
    }
}
