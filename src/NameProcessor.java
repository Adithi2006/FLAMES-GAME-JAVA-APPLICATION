import java.util.Arrays;

/** Provides reusable name normalization, validation, and character conversion. */
public final class NameProcessor {
    private NameProcessor() {
    }

    /** Removes surrounding and internal whitespace, then converts letters to lowercase. */
    public static String normalizeName(String name) {
        if (name == null) {
            return "";
        }
        return name.strip().replaceAll("\\s+", "").toLowerCase();
    }

    /**
     * Returns an error message when the normalized name is invalid, or null
     * when it contains at least one alphabetic character and nothing else.
     */
    public static String validateName(String normalizedName) {
        if (normalizedName == null || normalizedName.isEmpty()) {
            return "the name cannot be empty or contain only spaces.";
        }

        for (int offset = 0; offset < normalizedName.length();) {
            int codePoint = normalizedName.codePointAt(offset);
            if (!Character.isLetter(codePoint)) {
                return "use alphabetic characters only; numbers and special characters are not allowed.";
            }
            offset += Character.charCount(codePoint);
        }
        return null;
    }

    /** Converts a validated, normalized name into its character array. */
    public static char[] toCharacterArray(String normalizedName) {
        if (validateName(normalizedName) != null) {
            throw new IllegalArgumentException("Name must be validated before character conversion.");
        }
        return normalizedName.toCharArray();
    }

    /** Cancels matching character occurrences one at a time and preserves unmatched order. */
    public static MatchResult matchCharacters(char[] firstCharacters, char[] secondCharacters) {
        boolean[] firstMatched = new boolean[firstCharacters.length];
        boolean[] secondMatched = new boolean[secondCharacters.length];
        char[] matchedCharacters = new char[Math.min(firstCharacters.length, secondCharacters.length)];
        int matchCount = 0;

        for (int firstIndex = 0; firstIndex < firstCharacters.length; firstIndex++) {
            for (int secondIndex = 0; secondIndex < secondCharacters.length; secondIndex++) {
                if (!secondMatched[secondIndex]
                        && firstCharacters[firstIndex] == secondCharacters[secondIndex]) {
                    firstMatched[firstIndex] = true;
                    secondMatched[secondIndex] = true;
                    matchedCharacters[matchCount] = firstCharacters[firstIndex];
                    matchCount++;
                    break;
                }
            }
        }

        char[] firstRemaining = collectUnmatched(firstCharacters, firstMatched);
        char[] secondRemaining = collectUnmatched(secondCharacters, secondMatched);
        return new MatchResult(Arrays.copyOf(matchedCharacters, matchCount), firstRemaining, secondRemaining);
    }

    /** Copies characters whose matching flag is false, keeping their original order. */
    private static char[] collectUnmatched(char[] characters, boolean[] matched) {
        char[] remaining = new char[characters.length];
        int remainingCount = 0;
        for (int index = 0; index < characters.length; index++) {
            if (!matched[index]) {
                remaining[remainingCount] = characters[index];
                remainingCount++;
            }
        }
        return Arrays.copyOf(remaining, remainingCount);
    }

    /** Stores matched and remaining characters from both names. */
    public static final class MatchResult {
        private final char[] matchedCharacters;
        private final char[] firstRemaining;
        private final char[] secondRemaining;

        private MatchResult(char[] matchedCharacters, char[] firstRemaining, char[] secondRemaining) {
            this.matchedCharacters = matchedCharacters;
            this.firstRemaining = firstRemaining;
            this.secondRemaining = secondRemaining;
        }

        public char[] getMatchedCharacters() {
            return Arrays.copyOf(matchedCharacters, matchedCharacters.length);
        }

        public char[] getFirstRemaining() {
            return Arrays.copyOf(firstRemaining, firstRemaining.length);
        }

        public char[] getSecondRemaining() {
            return Arrays.copyOf(secondRemaining, secondRemaining.length);
        }
    }
}
