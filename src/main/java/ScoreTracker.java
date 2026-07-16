import java.util.ArrayList;
import java.util.List;

/**
 * Tracks the history and results of all rounds played during a game session.
 * Provides functionality to display a complete summary of the game history on exit.
 */
public class ScoreTracker {
    
    private final List<RoundResult> results = new ArrayList<>();

    /**
     * Records a round result.
     *
     * @param roundNumber The sequence number of the round
     * @param won         Whether the player won the round
     * @param attempts    The number of attempts taken
     */
    public void recordRound(int roundNumber, boolean won, int attempts) {
        results.add(new RoundResult(roundNumber, won, attempts));
    }

    /**
     * Prints the complete summary of all rounds played.
     */
    public void printSummary() {
        System.out.println();
        System.out.println("=========================================");
        System.out.println("              GAME SUMMARY               ");
        System.out.println("=========================================");
        
        if (results.isEmpty()) {
            System.out.println("No rounds played.");
        } else {
            int roundsWon = 0;
            int roundsLost = 0;
            for (RoundResult result : results) {
                if (result.isWon()) {
                    System.out.printf("Round %d — Won in %d attempts%n", result.getRoundNumber(), result.getAttempts());
                    roundsWon++;
                } else {
                    System.out.printf("Round %d — Lost%n", result.getRoundNumber());
                    roundsLost++;
                }
            }
            System.out.println("=========================================");
            System.out.printf("Total Rounds Played: %d%n", results.size());
            System.out.printf("Rounds Won:          %d%n", roundsWon);
            System.out.printf("Rounds Lost:         %d%n", roundsLost);
        }
        System.out.println("=========================================");
    }

    /**
     * Inner class representing the outcome of a single round.
     */
    private static class RoundResult {
        private final int roundNumber;
        private final boolean won;
        private final int attempts;

        public RoundResult(int roundNumber, boolean won, int attempts) {
            this.roundNumber = roundNumber;
            this.won = won;
            this.attempts = attempts;
        }

        public int getRoundNumber() {
            return roundNumber;
        }

        public boolean isWon() {
            return won;
        }

        public int getAttempts() {
            return attempts;
        }
    }
}
