/**
 * Enum representing the difficulty levels for the Number Guessing Game.
 * Each difficulty defines a display name, maximum range (1 to maxRange), and maximum attempts allowed.
 */
public enum Difficulty {
    EASY("Easy", 50, 10),
    MEDIUM("Medium", 100, 7),
    HARD("Hard", 200, 5);

    private final String displayName;
    private final int maxRange;
    private final int maxAttempts;

    /**
     * Constructor for Difficulty enum.
     *
     * @param displayName Human-readable name of the difficulty level
     * @param maxRange    The upper boundary of the random number range (inclusive)
     * @param maxAttempts The maximum attempts allowed for this difficulty level
     */
    Difficulty(String displayName, int maxRange, int maxAttempts) {
        this.displayName = displayName;
        this.maxRange = maxRange;
        this.maxAttempts = maxAttempts;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getMaxRange() {
        return maxRange;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }
}
