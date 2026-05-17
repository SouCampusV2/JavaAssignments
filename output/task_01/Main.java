import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Task 01: Challenge 1 ===");
        System.out.println();

        part1_operatorsAndCalculations();
        System.out.println();

        part2_leapYearDemo();
        System.out.println();

        part3_estonianIdDemo();
        System.out.println();

        System.out.println("=== End ===");
    }

    private static void part1_operatorsAndCalculations() {
        System.out.println("Part 1) Operator precedence and operators");

        double first = 20.00;
        double second = 80.00;

        System.out.println("Step 1: first = " + first);
        System.out.println("Step 2: second = " + second);

        double resultStep3 = (first + second) * 100.00;
        System.out.println("Step 3: (first + second) * 100.00 = " + resultStep3);

        double remainder = resultStep3 % 40.00;
        System.out.println("Step 4: remainder = resultStep3 % 40.00 = " + remainder);

        boolean isNoRemainder = (remainder == 0.00);
        System.out.println("Step 5-6: isNoRemainder = (remainder == 0.00) => " + isNoRemainder);

        if (!isNoRemainder) {
            System.out.println("Step 7: got some remainder");
        } else {
            System.out.println("Step 7: no remainder (so message not printed in original task)");
        }
    }

    private static void part2_leapYearDemo() {
        System.out.println("Part 2) A leap year");

        int[] yearsToTest = { 1999, 2000, 1900, 2004, 2100, 2400 };
        for (int year : yearsToTest) {
            boolean leap = isLeapYear(year);
            System.out.println("Year " + year + " -> leap? " + leap);
        }

        System.out.println();
        System.out.println("Debug idea: leap year rules:");
        System.out.println("- divisible by 4 => leap (usually)");
        System.out.println("- BUT divisible by 100 => NOT leap");
        System.out.println("- BUT divisible by 400 => leap again");
    }

    // Простая понятная проверка, по Википедии
    public static boolean isLeapYear(int year) {
        if (year < 1) {
            // просто защитимся, хотя обычно год положительный
            return false;
        }

        if (year % 400 == 0) {
            return true;
        }
        if (year % 100 == 0) {
            return false;
        }
        return year % 4 == 0;
    }

    private static void part3_estonianIdDemo() {
        System.out.println("Part 3) Estonian ID code (Isikukood) checksum validation");

        // Я специально делаю список тестов, как студент: пару похожих, пару заведомо неверных.
        List<String> testIds = new ArrayList<>();
        testIds.add("37605030299"); // часто встречающийся пример в задачах (может быть корректным)
        testIds.add("37605030298"); // почти то же, но контрольная цифра другая
        testIds.add("123");         // слишком короткий
        testIds.add("3760503029A"); // не цифра

        for (String id : testIds) {
            System.out.println();
            System.out.println("Checking ID: " + id);
            boolean ok = isValidEstonianId(id, true);
            System.out.println("Result: " + ok);
        }

        System.out.println();
        System.out.println("Note: Тут проверяется только контрольная цифра + формат (11 цифр).");
    }

    public static boolean isValidEstonianId(String idCode, boolean debug) {
        if (idCode == null) {
            if (debug) System.out.println("Debug: idCode is null");
            return false;
        }

        if (idCode.length() != 11) {
            if (debug) System.out.println("Debug: length is not 11, it is " + idCode.length());
            return false;
        }

        // Проверим, что все символы - цифры
        for (int i = 0; i < idCode.length(); i++) {
            char c = idCode.charAt(i);
            if (c < '0' || c > '9') {
                if (debug) System.out.println("Debug: not a digit at position " + i + ": '" + c + "'");
                return false;
            }
        }

        int controlDigitGiven = idCode.charAt(10) - '0';

        int calculated = calculateEstonianIdControlDigit(idCode, debug);
        if (debug) {
            System.out.println("Debug: controlDigitGiven=" + controlDigitGiven + ", calculated=" + calculated);
        }

        return controlDigitGiven == calculated;
    }

    // Алгоритм "Kontrollnumber" (две серии весов, потом 0)
    private static int calculateEstonianIdControlDigit(String idCode, boolean debug) {
        int[] digits = new int[11];
        for (int i = 0; i < 11; i++) {
            digits[i] = idCode.charAt(i) - '0';
        }

        // Веса 1..9,1 (на первые 10 цифр)
        int[] weights1 = { 1,2,3,4,5,6,7,8,9,1 };
        int mod1 = weightedSumMod(digits, weights1, debug, "phase1");
        if (mod1 != 10) {
            return mod1;
        }

        // Веса 3..9,1,2,3 (на первые 10 цифр)
        int[] weights2 = { 3,4,5,6,7,8,9,1,2,3 };
        int mod2 = weightedSumMod(digits, weights2, debug, "phase2");
        if (mod2 != 10) {
            return mod2;
        }

        // Если снова 10, контрольная цифра 0
        if (debug) {
            System.out.println("Debug: phase2 mod was 10 => control digit = 0");
        }
        return 0;
    }

    private static int weightedSumMod(int[] digits, int[] weights, boolean debug, String label) {
        int sum = 0;
        // Берём только первые 10 цифр (последняя - контрольная)
        for (int i = 0; i < 10; i++) {
            int add = digits[i] * weights[i];
            sum += add;
            if (debug) {
                System.out.println("Debug " + label + ": i=" + i + " digit=" + digits[i] +
                        " weight=" + weights[i] + " add=" + add + " sumNow=" + sum);
            }
        }
        int mod = sum % 11;
        if (debug) {
            System.out.println("Debug " + label + ": sum=" + sum + " mod11=" + mod);
        }
        return mod;
    }
}

