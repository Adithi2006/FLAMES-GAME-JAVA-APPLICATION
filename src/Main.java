import java.util.Arrays;
import java.util.Scanner;

/** Runs the complete interactive FLAMES application with a romantic neon console theme. */
public class Main {
    private static boolean animationsEnabled = Boolean.parseBoolean(
            System.getProperty("flames.animations", "true"));

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            printWelcome();

            boolean playAgain = true;
            while (playAgain) {
                if (!playRound(scanner)) {
                    break;
                }
                playAgain = askToPlayAgain(scanner);
            }

            printGoodbye();
        }
    }

    private static void printWelcome() {
        String pink = TerminalStyle.PINK;
        String purple = TerminalStyle.PURPLE;
        String cyan = TerminalStyle.CYAN;
        System.out.println();
        System.out.println(TerminalStyle.paint("╔══════════════════════════════════════════════════════════╗", pink));
        System.out.println(TerminalStyle.paint("║                 ♥  WELCOME TO  ♥                         ║", purple));
        System.out.println(TerminalStyle.paint("║   ███████╗██╗      █████╗ ███╗   ███╗███████╗███████╗     ║", cyan));
        System.out.println(TerminalStyle.paint("║   ██╔════╝██║     ██╔══██╗████╗ ████║██╔════╝██╔════╝     ║", pink));
        System.out.println(TerminalStyle.paint("║   █████╗  ██║     ███████║██╔████╔██║█████╗  ███████╗     ║", purple));
        System.out.println(TerminalStyle.paint("║   ██╔══╝  ██║     ██╔══██║██║╚██╔╝██║██╔══╝  ╚════██║     ║", cyan));
        System.out.println(TerminalStyle.paint("║   ██║     ███████╗██║  ██║██║ ╚═╝ ██║███████╗███████║     ║", pink));
        System.out.println(TerminalStyle.paint("║   ╚═╝     ╚══════╝╚═╝  ╚═╝╚═╝     ╚═╝╚══════╝╚══════╝     ║", purple));
        System.out.println(TerminalStyle.paint("╚══════════════════════════════════════════════════════════╝", cyan));
        typeLine("             ✦  A little spark, a little destiny.  ✦", TerminalStyle.YELLOW);
        showLoading();
    }

    private static void showLoading() {
        if (!animationsEnabled) {
            System.out.println(TerminalStyle.paint("  READY ♥", TerminalStyle.GREEN));
            return;
        }

        System.out.print("  " + TerminalStyle.paint("Warming up the heart sparks ", TerminalStyle.CYAN));
        for (int dot = 0; dot < 3; dot++) {
            System.out.print(TerminalStyle.paint("✦ ", dot == 1 ? TerminalStyle.PINK : TerminalStyle.PURPLE));
            System.out.flush();
            pause(90);
        }
        System.out.println(TerminalStyle.paint(" READY ♥", TerminalStyle.GREEN));
    }

    /** Runs one complete name-matching and FLAMES result round. */
    private static boolean playRound(Scanner scanner) {
        System.out.println();
        System.out.println(TerminalStyle.paint("┏━━━━━━━━━━━━━━━━━━━━  NEW ROUND  ━━━━━━━━━━━━━━━━━━━━┓", TerminalStyle.PURPLE));
        String firstName = readValidName(scanner, "first");
        if (firstName == null) {
            return false;
        }
        String secondName = readValidName(scanner, "second");
        if (secondName == null) {
            return false;
        }

        char[] firstNameCharacters = NameProcessor.toCharacterArray(firstName);
        char[] secondNameCharacters = NameProcessor.toCharacterArray(secondName);
        NameProcessor.MatchResult matchResult = NameProcessor.matchCharacters(
                firstNameCharacters, secondNameCharacters);

        animateMatching();
        System.out.println();
        System.out.println(TerminalStyle.paint("  ✦ MATCHING RESULTS ✦", TerminalStyle.PINK + TerminalStyle.BOLD));
        System.out.println("  First normalized name:  " + TerminalStyle.paint(firstName, TerminalStyle.WHITE));
        System.out.println("  Second normalized name: " + TerminalStyle.paint(secondName, TerminalStyle.WHITE));
        System.out.println("  Matched characters: " + TerminalStyle.paint(
                Arrays.toString(matchResult.getMatchedCharacters()), TerminalStyle.GREEN));
        char[] firstRemaining = matchResult.getFirstRemaining();
        char[] secondRemaining = matchResult.getSecondRemaining();
        System.out.println("  First remaining:  " + TerminalStyle.paint(Arrays.toString(firstRemaining), TerminalStyle.YELLOW));
        System.out.println("  Second remaining: " + TerminalStyle.paint(Arrays.toString(secondRemaining), TerminalStyle.YELLOW));

        int totalCount = FlamesCalculator.countRemainingCharacters(matchResult);
        printCountBox(firstRemaining.length, secondRemaining.length, totalCount);
        if (totalCount == 0) {
            System.out.println(TerminalStyle.paint(
                    "  No FLAMES result can be calculated because no characters remain.", TerminalStyle.YELLOW));
            return true;
        }

        FlamesCalculator.EliminationResult result = FlamesCalculator.eliminate(totalCount);
        animateElimination(result.getEliminationOrder());
        showFinalResult(result);
        return true;
    }

    private static void printCountBox(int firstCount, int secondCount, int totalCount) {
        System.out.println(TerminalStyle.paint("  ┌────────────────────────────────────────┐", TerminalStyle.CYAN));
        System.out.println(TerminalStyle.paint("  │ First remaining count:  " + firstCount + "                 │", TerminalStyle.WHITE));
        System.out.println(TerminalStyle.paint("  │ Second remaining count: " + secondCount + "                 │", TerminalStyle.WHITE));
        System.out.println(TerminalStyle.paint("  │ Combined remaining count: " + totalCount + "                │", TerminalStyle.PINK + TerminalStyle.BOLD));
        System.out.println(TerminalStyle.paint("  └────────────────────────────────────────┘", TerminalStyle.CYAN));
    }

    private static void animateMatching() {
        if (!animationsEnabled) {
            System.out.println(TerminalStyle.paint("\n  Comparing character arrays...", TerminalStyle.CYAN));
            return;
        }
        System.out.print("\n  " + TerminalStyle.paint("Comparing character arrays", TerminalStyle.CYAN));
        for (int step = 0; step < 3; step++) {
            System.out.print(TerminalStyle.paint(" ·", TerminalStyle.PINK));
            System.out.flush();
            pause(80);
        }
        System.out.println();
    }

    /** Replays the returned elimination order for display; the calculator remains the source of the result. */
    private static void animateElimination(char[] eliminationOrder) {
        char[] visibleLetters = {'F', 'L', 'A', 'M', 'E', 'S'};
        int activeLength = visibleLetters.length;
        System.out.println();
        System.out.println(TerminalStyle.paint("  ✦ FLAMES CIRCLE ✦", TerminalStyle.PURPLE + TerminalStyle.BOLD));
        System.out.println("  Starting letters: " + renderLetters(visibleLetters, activeLength, '\0'));

        for (char eliminated : eliminationOrder) {
            System.out.println("  Eliminating " + TerminalStyle.paint("[ " + eliminated + " ]", TerminalStyle.RED + TerminalStyle.BOLD));
            pause(100);
            int eliminatedIndex = 0;
            while (eliminatedIndex < activeLength && visibleLetters[eliminatedIndex] != eliminated) {
                eliminatedIndex++;
            }
            if (eliminatedIndex < activeLength) {
                for (int index = eliminatedIndex; index < activeLength - 1; index++) {
                    visibleLetters[index] = visibleLetters[index + 1];
                }
                activeLength--;
            }
            System.out.println("  Remaining: " + renderLetters(visibleLetters, activeLength, '\0'));
        }
    }

    private static String renderLetters(char[] letters, int length, char highlighted) {
        StringBuilder display = new StringBuilder();
        for (int index = 0; index < length; index++) {
            if (index > 0) {
                display.append("  ");
            }
            String letter = "[ " + letters[index] + " ]";
            display.append(TerminalStyle.paint(letter,
                    letters[index] == highlighted ? TerminalStyle.RED + TerminalStyle.BOLD : TerminalStyle.CYAN));
        }
        return display.toString();
    }

    private static void showFinalResult(FlamesCalculator.EliminationResult result) {
        pause(140);
        String category = result.getCategory();
        String colour = resultColour(result.getFinalCharacter());
        System.out.println();
        System.out.println(TerminalStyle.paint("╔════════════════════════════════════════════╗", colour));
        for (String line : largeLetter(result.getFinalCharacter())) {
            System.out.println(TerminalStyle.paint("║             " + line + "             ║", colour + TerminalStyle.BOLD));
        }
        System.out.println(TerminalStyle.paint("╠════════════════════════════════════════════╣", colour));
        System.out.println(TerminalStyle.paint("║       " + result.getFinalCharacter() + "  -  " + category + "                       ║", TerminalStyle.WHITE + TerminalStyle.BOLD));
        System.out.println(TerminalStyle.paint("╚════════════════════════════════════════════╝", colour));
        System.out.println("  Elimination order: " + TerminalStyle.paint(
                Arrays.toString(result.getEliminationOrder()), TerminalStyle.YELLOW));
        System.out.println(TerminalStyle.paint("  ✦ Your FLAMES connection is " + category + ". ♥", colour));
    }

    private static String[] largeLetter(char letter) {
        return switch (letter) {
            case 'F' -> new String[] {"█████", "█    ", "████ ", "█    ", "█    "};
            case 'L' -> new String[] {"█    ", "█    ", "█    ", "█    ", "█████"};
            case 'A' -> new String[] {" ███ ", "█   █", "█████", "█   █", "█   █"};
            case 'M' -> new String[] {"█   █", "██ ██", "█ █ █", "█   █", "█   █"};
            case 'E' -> new String[] {"█████", "█    ", "████ ", "█    ", "█████"};
            case 'S' -> new String[] {" ████", "█    ", " ███ ", "    █", "████ "};
            default -> new String[] {String.valueOf(letter)};
        };
    }

    private static String resultColour(char letter) {
        return switch (letter) {
            case 'F' -> TerminalStyle.GREEN;
            case 'L' -> TerminalStyle.PINK;
            case 'A' -> TerminalStyle.MAGENTA;
            case 'M' -> TerminalStyle.YELLOW;
            case 'E' -> TerminalStyle.RED;
            case 'S' -> TerminalStyle.CYAN;
            default -> TerminalStyle.WHITE;
        };
    }

    /** Prompts until a valid normalized name is entered, or input reaches EOF. */
    private static String readValidName(Scanner scanner, String nameLabel) {
        while (true) {
            String label = nameLabel.equals("first") ? "FIRST NAME" : "SECOND NAME";
            System.out.println(TerminalStyle.paint("  ── " + label + " ─────────────────────────", TerminalStyle.PURPLE));
            System.out.print(TerminalStyle.paint("  ♥ Enter the " + nameLabel + " name: ", TerminalStyle.PINK + TerminalStyle.BOLD));
            if (!scanner.hasNextLine()) {
                return null;
            }
            String normalizedName = NameProcessor.normalizeName(scanner.nextLine());
            String error = NameProcessor.validateName(normalizedName);

            if (error == null) {
                return normalizedName;
            }
            System.out.println(TerminalStyle.paint(
                    "  ! Invalid " + nameLabel + " name: " + error + " Please try again.", TerminalStyle.RED));
        }
    }

    /** Accepts Y/y or N/n and keeps prompting for any other choice. */
    private static boolean askToPlayAgain(Scanner scanner) {
        while (true) {
            System.out.println();
            System.out.print(TerminalStyle.paint("  ✦ Play another round? (Y/N): ", TerminalStyle.CYAN + TerminalStyle.BOLD));
            if (!scanner.hasNextLine()) {
                return false;
            }
            String choice = scanner.nextLine().strip();
            if (choice.equalsIgnoreCase("y")) {
                return true;
            }
            if (choice.equalsIgnoreCase("n")) {
                return false;
            }
            System.out.println(TerminalStyle.paint("  Please enter Y for yes or N for no.", TerminalStyle.YELLOW));
        }
    }

    private static void printGoodbye() {
        System.out.println();
        typeLine("  Sending one last sparkle your way... ♥", TerminalStyle.PINK);
        System.out.println(TerminalStyle.paint("  ✦ Thanks for playing FLAMES. Goodbye! ✦", TerminalStyle.PURPLE + TerminalStyle.BOLD));
    }

    private static void typeLine(String text, String colour) {
        if (!animationsEnabled) {
            System.out.println(TerminalStyle.paint(text, colour));
            return;
        }
        for (int index = 0; index < text.length(); index++) {
            System.out.print(TerminalStyle.paint(String.valueOf(text.charAt(index)), colour));
            System.out.flush();
            pause(12);
        }
        System.out.println();
    }

    private static void pause(long milliseconds) {
        if (!animationsEnabled) {
            return;
        }
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException exception) {
            animationsEnabled = false;
            Thread.currentThread().interrupt();
        }
    }
}
