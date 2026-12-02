public class UselessExample {
    private static final int MINUTES_BEFORE_BREAK = 45;
    private static final int TABS_BEFORE_BREAK = 12;

    public static void main(String[] args) {
        System.out.println("Welcome to the Very Important Break Committee");
        System.out.println();

        printAssessment(12, 3);
        printAssessment(48, 5);
        printAssessment(20, 14);
        printAssessment(52, 19);
    }

    private static void printAssessment(int minutesSinceBreak, int openTabs) {
        String decision = shouldTakeBreak(minutesSinceBreak, openTabs)
                ? "BREAK APPROVED"
                : "BREAK DENIED";

        System.out.printf(
                "Minutes since break: %d | Open tabs: %d | %s%n",
                minutesSinceBreak,
                openTabs,
                decision);
        System.out.println("  Committee's reasoning: "
                + getReason(minutesSinceBreak, openTabs));
    }

    private static boolean shouldTakeBreak(int minutesSinceBreak, int openTabs) {
        return minutesSinceBreak >= MINUTES_BEFORE_BREAK
                || openTabs >= TABS_BEFORE_BREAK;
    }

    private static String getReason(int minutesSinceBreak, int openTabs) {
        if (minutesSinceBreak >= MINUTES_BEFORE_BREAK
                && openTabs >= TABS_BEFORE_BREAK) {
            return "Your browser has become a small, unlicensed library.";
        }
        if (minutesSinceBreak >= MINUTES_BEFORE_BREAK) {
            return "Your coffee has filed a missing-person report.";
        }
        if (openTabs >= TABS_BEFORE_BREAK) {
            return "One of those tabs is probably playing music.";
        }
        return "You seem productive. The committee finds this suspicious.";
    }
}