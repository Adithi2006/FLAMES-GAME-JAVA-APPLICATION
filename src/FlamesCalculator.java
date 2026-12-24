import java.util.Arrays;

/** Provides Phase 4 counting and Phase 5 FLAMES elimination. */
public final class FlamesCalculator {
    private FlamesCalculator() {
    }

    /** Returns the combined number of unmatched characters from both names. */
    public static int countRemainingCharacters(NameProcessor.MatchResult result) {
        char[] firstRemaining = result.getFirstRemaining();
        char[] secondRemaining = result.getSecondRemaining();
        return firstRemaining.length + secondRemaining.length;
    }

    /** Eliminates FLAMES characters circularly and returns the order and final result. */
    public static EliminationResult eliminate(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("The remaining-character count must be greater than zero.");
        }

        char[] flames = {'F', 'L', 'A', 'M', 'E', 'S'};
        char[] eliminationOrder = new char[flames.length - 1];
        int activeLength = flames.length;
        int currentIndex = 0;
        int eliminationCount = 0;

        while (activeLength > 1) {
            int eliminatedIndex = (currentIndex + (count - 1) % activeLength) % activeLength;
            eliminationOrder[eliminationCount] = flames[eliminatedIndex];
            eliminationCount++;

            for (int index = eliminatedIndex; index < activeLength - 1; index++) {
                flames[index] = flames[index + 1];
            }
            activeLength--;

            // The next character shifted into eliminatedIndex; wrap if it was the last one.
            currentIndex = eliminatedIndex % activeLength;
        }

        return new EliminationResult(eliminationOrder, flames[0]);
    }

    /** Returns the category name for a final FLAMES character. */
    public static String getCategory(char flamesCharacter) {
        return switch (flamesCharacter) {
            case 'F' -> "Friends";
            case 'L' -> "Love";
            case 'A' -> "Affection";
            case 'M' -> "Marriage";
            case 'E' -> "Enemy";
            case 'S' -> "Siblings";
            default -> throw new IllegalArgumentException("Unknown FLAMES character: " + flamesCharacter);
        };
    }

    /** Stores the elimination order and the one character left at the end. */
    public static final class EliminationResult {
        private final char[] eliminationOrder;
        private final char finalCharacter;

        private EliminationResult(char[] eliminationOrder, char finalCharacter) {
            this.eliminationOrder = eliminationOrder;
            this.finalCharacter = finalCharacter;
        }

        public char[] getEliminationOrder() {
            return Arrays.copyOf(eliminationOrder, eliminationOrder.length);
        }

        public char getFinalCharacter() {
            return finalCharacter;
        }

        public String getCategory() {
            return FlamesCalculator.getCategory(finalCharacter);
        }
    }
}
