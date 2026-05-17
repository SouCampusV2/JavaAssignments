import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Task 05: Challenge 5 (Exceptions) ===");
        System.out.println("This program demonstrates Scanner input validation (with fake input so it doesn't hang).");
        System.out.println();

        demo1_invalidNumbers();
        System.out.println();

        demo2_minMaxNumbers();
        System.out.println();

        demo3_calculator();
        System.out.println();

        demo4_textAdventure();
        System.out.println();

        System.out.println("=== End ===");
    }

    // ---------- 1) Invalid numbers ----------

    private static void demo1_invalidNumbers() {
        System.out.println("1) Invalid numbers (read 5 valid ints, sum them)");

        String fakeInput = ""
                + "10\n"
                + "abc\n"   // invalid
                + "20\n"
                + "30\n"
                + "4.5\n"   // invalid for int
                + "-5\n"
                + "100\n";

        Scanner scanner = scannerFromString(fakeInput);
        int sum = readFiveValidIntsAndSum(scanner);
        System.out.println("SUM(5 valid numbers) = " + sum);
    }

    public static int readFiveValidIntsAndSum(Scanner scanner) {
        int countValid = 0;
        int sum = 0;

        while (countValid < 5) {
            int numberIndex = countValid + 1;
            System.out.println("Enter number #" + numberIndex + ":");

            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                sum += value;
                countValid++;
                System.out.println("Debug: accepted value=" + value + ", sumNow=" + sum + ", countValid=" + countValid);
            } else {
                String bad = scanner.next(); // съедаем то, что не число
                System.out.println("Invalid number");
                System.out.println("Debug: rejected token=\"" + bad + "\"");
            }
        }

        return sum;
    }

    // ---------- 2) Minimum and maximum numbers ----------

    private static void demo2_minMaxNumbers() {
        System.out.println("2) Minimum and maximum numbers (endless loop until non-number)");

        String fakeInput = ""
                + "10\n"
                + "-5\n"
                + "3\n"
                + "100\n"
                + "q\n";

        Scanner scanner = scannerFromString(fakeInput);
        readNumbersUntilQuitAndPrintMinMax(scanner);
    }

    public static void readNumbersUntilQuitAndPrintMinMax(Scanner scanner) {
        Double min = null;
        Double max = null;

        while (true) {
            System.out.println("Enter a number (or any character to quit):");

            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                System.out.println("Debug: read value=" + value);

                if (min == null || value < min) min = value;
                if (max == null || value > max) max = value;
            } else {
                String quitToken = scanner.next();
                System.out.println("Debug: quit token=\"" + quitToken + "\"");
                break;
            }
        }

        if (min != null && max != null) {
            System.out.println("MIN = " + min);
            System.out.println("MAX = " + max);
        } else {
            System.out.println("No numbers were entered.");
        }
    }

    // ---------- 3) Calculator (SUM and AVG) ----------

    private static void demo3_calculator() {
        System.out.println("3) Calculator (read ints until non-int, print SUM and AVG)");

        String fakeInput = ""
                + "1\n"
                + "2\n"
                + "3\n"
                + "x\n";

        Scanner scanner = scannerFromString(fakeInput);
        calculatorSumAndAvg(scanner);
    }

    // В условии: void, без параметров. Но я делаю внутреннюю версию с Scanner,
    // чтобы можно было тестировать и не зависнуть.
    public static void calculatorSumAndAvgInteractive() {
        Scanner scanner = new Scanner(System.in);
        calculatorSumAndAvg(scanner);
    }

    public static void calculatorSumAndAvg(Scanner scanner) {
        long sum = 0;
        int count = 0;

        while (true) {
            System.out.println("Enter an int number (or any letter to stop):");

            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                sum += value;
                count++;
                System.out.println("Debug: value=" + value + ", sumNow=" + sum + ", countNow=" + count);
            } else {
                String stopToken = scanner.next();
                System.out.println("Debug: stopping token=\"" + stopToken + "\"");
                break;
            }
        }

        if (count == 0) {
            System.out.println("SUM = 0 AVG = 0");
            return;
        }

        double avg = (double) sum / (double) count;
        System.out.println("SUM = " + sum + " AVG = " + avg);
    }

    // ---------- 4) Text-based adventure (2 levels) ----------

    private static void demo4_textAdventure() {
        System.out.println("4) Text-based adventure (two menu levels)");

        String fakeInput = ""
                + "9\n"   // ignored
                + "1\n"   // go to menu 2 (level)
                + "hello\n" // ignored in level 2
                + "q\n"   // back
                + "5\n"   // another option
                + "Q\n"   // back again (also exits level 2 if there)
                + "0\n";  // exit

        Scanner scanner = scannerFromString(fakeInput);
        runAdventure(scanner);
    }

    public static void runAdventureInteractive() {
        Scanner scanner = new Scanner(System.in);
        runAdventure(scanner);
    }

    public static void runAdventure(Scanner scanner) {
        String title = "== MINI ADVENTURE ==";
        boolean running = true;

        while (running) {
            printMainMenu(title);

            String token = scanner.nextLine().trim();
            if (token.length() == 0) {
                continue;
            }

            // Ignore everything except digits (0-5)
            if (isSingleDigit(token)) {
                int choice = Integer.parseInt(token);
                if (choice == 0) {
                    System.out.println("Exiting game...");
                    running = false;
                } else if (choice >= 1 && choice <= 5) {
                    runSecondMenu(scanner, choice);
                } else {
                    // number is not a valid menu option, ignore it
                    System.out.println("Debug: invalid menu number ignored: " + choice);
                }
            } else {
                // ignore garbage
                System.out.println("Debug: ignored token=\"" + token + "\"");
            }
        }
    }

    private static void printMainMenu(String title) {
        System.out.println(title);
        System.out.println("Main menu:");
        System.out.println("1) Start journey");
        System.out.println("2) Load game");
        System.out.println("3) Settings");
        System.out.println("4) Credits");
        System.out.println("5) Secret option");
        System.out.println("0) Exit");
        System.out.print("Your choice: ");
    }

    private static void runSecondMenu(Scanner scanner, int choiceFromMain) {
        boolean inSecond = true;
        while (inSecond) {
            System.out.println();
            System.out.println("== Level 2 menu (choice " + choiceFromMain + ") ==");
            System.out.println("Some story text here... You selected option " + choiceFromMain + ".");
            System.out.println("Press Q to go back to main menu.");
            System.out.print("Input: ");

            String token = scanner.nextLine().trim();
            if (token.equalsIgnoreCase("q")) {
                System.out.println("Going back...");
                inSecond = false;
            } else if (isSingleDigit(token)) {
                // цифры на втором уровне я решил просто игнорить (как “arbitrary texts”)
                System.out.println("Debug: number ignored on level2: " + token);
            } else {
                System.out.println("Debug: ignored token on level2: \"" + token + "\"");
            }
        }
        System.out.println();
    }

    private static boolean isSingleDigit(String s) {
        if (s.length() != 1) return false;
        char c = s.charAt(0);
        return c >= '0' && c <= '9';
    }

    // ---------- helper ----------

    private static Scanner scannerFromString(String data) {
        ByteArrayInputStream in = new ByteArrayInputStream(data.getBytes(StandardCharsets.UTF_8));
        return new Scanner(in);
    }
}

