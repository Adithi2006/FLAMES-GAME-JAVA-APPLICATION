/** Central ANSI colour palette and terminal capability detection. */
public final class TerminalStyle {
    private static final boolean ANSI_ENABLED = detectAnsiSupport();
    private static final boolean UNICODE_ENABLED = detectUnicodeSupport();

    public static final String RESET = code("0");
    public static final String BOLD = code("1");
    public static final String PINK = code("38;5;205");
    public static final String PURPLE = code("38;5;135");
    public static final String MAGENTA = code("35");
    public static final String CYAN = code("36");
    public static final String YELLOW = code("93");
    public static final String GREEN = code("92");
    public static final String RED = code("91");
    public static final String WHITE = code("97");

    private TerminalStyle() {
    }

    /** Applies a colour when ANSI output is enabled. */
    public static String paint(String text, String colour) {
        String displayText = UNICODE_ENABLED ? text : asciiFallback(text);
        if (!ANSI_ENABLED) {
            return displayText;
        }
        return colour + displayText + RESET;
    }

    /** Reports whether the current process should emit ANSI escape sequences. */
    public static boolean isAnsiEnabled() {
        return ANSI_ENABLED;
    }

    private static boolean detectUnicodeSupport() {
        String override = System.getProperty("flames.unicode");
        if (override != null) {
            return Boolean.parseBoolean(override);
        }
        return System.console() != null;
    }

    /** Replaces decorative glyphs when output is redirected or the console is not Unicode-capable. */
    private static String asciiFallback(String text) {
        return text.replace("♥", "<3")
                .replace("✦", "*")
                .replace("·", ".")
                .replace("╔", "+").replace("╗", "+")
                .replace("╚", "+").replace("╝", "+")
                .replace("╠", "+").replace("╣", "+")
                .replace("╭", "+").replace("╮", "+")
                .replace("╰", "+").replace("╯", "+")
                .replace("┏", "+").replace("┓", "+")
                .replace("┗", "+").replace("┛", "+")
                .replace("┌", "+").replace("┐", "+")
                .replace("└", "+").replace("┘", "+")
                .replace("║", "|").replace("┃", "|").replace("│", "|")
                .replace("═", "=").replace("━", "=").replace("─", "-")
                .replace("█", "#");
    }

    private static String code(String value) {
        return ANSI_ENABLED ? "\u001B[" + value + "m" : "";
    }

    private static boolean detectAnsiSupport() {
        String override = System.getProperty("flames.ansi");
        if (override != null) {
            return Boolean.parseBoolean(override);
        }

        String terminal = System.getenv("TERM");
        return System.console() != null && terminal != null && !terminal.equalsIgnoreCase("dumb");
    }
}
