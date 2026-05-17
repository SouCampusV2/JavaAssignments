public class Main {

    public static void main(String[] args) {
        System.out.println("=== Task 02: Challenge 2 (Methods) ===");
        System.out.println();

        demo1_examGrade();
        System.out.println();

        demo2_byteConverter();
        System.out.println();

        demo3_barkingDog();
        System.out.println();

        demo4_unitConverter();
        System.out.println();

        demo5_secondsAndMinutes();
        System.out.println();

        demo6_caesarCipher();
        System.out.println();

        System.out.println("=== End ===");
    }

    // 1) An exam grade
    private static void demo1_examGrade() {
        System.out.println("1) An exam grade");

        int[] testScores = { 100, 95, 89, 70, 61, 50, 49, 0, -5, 105 };
        for (int score : testScores) {
            char grade = getExamGrade(score);
            System.out.println("score=" + score + " -> grade=" + grade);
        }

        System.out.println("Debug: Я выбрал простые пороги 90/80/70/60/50 (это допущение).");
    }

    // Простая шкала (как студент бы сделал):
    // 90-100 A, 80-89 B, 70-79 C, 60-69 D, 50-59 E, 0-49 F
    // Если вне диапазона 0..100 -> F (можно было бы вернуть '?', но так проще)
    public static char getExamGrade(int score) {
        if (score < 0 || score > 100) {
            return 'F';
        }
        if (score >= 90) return 'A';
        if (score >= 80) return 'B';
        if (score >= 70) return 'C';
        if (score >= 60) return 'D';
        if (score >= 50) return 'E';
        return 'F';
    }

    // 2) A byte converter
    private static void demo2_byteConverter() {
        System.out.println("2) A byte converter");

        long[] tests = {
                0L,
                500L,
                1024L,
                1536L,
                5_000_000L,
                3_000_000_000L,
                7_000_000_000_000L
        };

        for (long bytes : tests) {
            System.out.println();
            printBytesHumanReadable(bytes);
        }
    }

    public static void printBytesHumanReadable(long bytes) {
        if (bytes < 0) {
            System.out.println("bytes=" + bytes + " -> invalid (negative)");
            return;
        }

        // Я использую двоичные единицы (1 KB = 1024 B), так понятнее в программировании.
        double b = bytes;
        double kb = 1024.0;
        double mb = kb * 1024.0;
        double gb = mb * 1024.0;
        double tb = gb * 1024.0;

        String result;
        if (b >= tb) {
            result = format2(b / tb) + " TB";
        } else if (b >= gb) {
            result = format2(b / gb) + " GB";
        } else if (b >= mb) {
            result = format2(b / mb) + " MB";
        } else if (b >= kb) {
            result = format2(b / kb) + " KB";
        } else {
            result = bytes + " B";
        }

        System.out.println("bytes=" + bytes + " -> " + result);
    }

    // тупенькое форматирование до 2 знаков после запятой (без DecimalFormat)
    private static String format2(double value) {
        long scaled = (long) (value * 100.0 + 0.5); // округление
        long intPart = scaled / 100;
        long fracPart = scaled % 100;
        String frac = (fracPart < 10) ? ("0" + fracPart) : ("" + fracPart);
        return intPart + "." + frac;
    }

    // 3) A barking dog
    private static void demo3_barkingDog() {
        System.out.println("3) A barking dog");

        boolean[] barkingTests = { true, true, true, true, true, false, true, true };
        int[] hourTests = { 1, 7, 8, 22, 23, 1, -1, 24 };

        for (int i = 0; i < hourTests.length; i++) {
            boolean barking = barkingTests[i];
            int hour = hourTests[i];
            boolean wakeUp = shouldWakeUp(barking, hour);
            System.out.println("barking=" + barking + ", hour=" + hour + " -> shouldWakeUp=" + wakeUp);
        }
    }

    public static boolean shouldWakeUp(boolean barking, int hourOfDay) {
        if (hourOfDay < 0 || hourOfDay > 23) {
            return false;
        }
        if (!barking) {
            return false;
        }
        return hourOfDay < 8 || hourOfDay > 22;
    }

    // 4) A unit converter
    private static void demo4_unitConverter() {
        System.out.println("4) A unit converter (inches/feet to cm)");

        int inchesOnly = 68; // 5'8" = 68 inches
        double cm1 = convertToCentimeters(inchesOnly);
        System.out.println(inchesOnly + " inches -> " + cm1 + " cm");

        int feet = 5;
        int inches = 8;
        double cm2 = convertToCentimeters(feet, inches);
        System.out.println(feet + " feet " + inches + " inches -> " + cm2 + " cm");
    }

    public static double convertToCentimeters(int inches) {
        if (inches < 0) {
            return -1.0;
        }
        return inches * 2.54;
    }

    public static double convertToCentimeters(int feet, int inches) {
        if (feet < 0 || inches < 0) {
            return -1.0;
        }
        int totalInches = feet * 12 + inches;
        // debug как студент:
        System.out.println("Debug: totalInches = feet*12 + inches = " + totalInches);
        return convertToCentimeters(totalInches);
    }

    // 5) Seconds and minutes
    private static void demo5_secondsAndMinutes() {
        System.out.println("5) Seconds and minutes");

        int[] secondsTests = { 65, 3600, 3661, -5, 59, 60, 86399 };
        for (int s : secondsTests) {
            String out = getDurationString(s);
            System.out.println("seconds=" + s + " -> " + out);
        }

        System.out.println();
        int[][] msTests = { { 1, 5 }, { 61, 1 }, { 0, 0 }, { -1, 5 }, { 1, -5 }, { 1, 65 } };
        for (int[] t : msTests) {
            int m = t[0];
            int s = t[1];
            String out = getDurationString(m, s);
            System.out.println("minutes=" + m + ", seconds=" + s + " -> " + out);
        }
    }

    public static String getDurationString(int seconds) {
        if (seconds < 0) {
            return "Invalid value";
        }
        int minutes = seconds / 60;
        int remainingSeconds = seconds % 60;
        // debug:
        System.out.println("Debug: seconds=" + seconds + " => minutes=" + minutes + ", remainingSeconds=" + remainingSeconds);
        return getDurationString(minutes, remainingSeconds);
    }

    public static String getDurationString(int minutes, int seconds) {
        if (minutes < 0 || seconds < 0 || seconds > 59) {
            return "Invalid value";
        }

        int hours = minutes / 60;
        int remainingMinutes = minutes % 60;

        String hh = twoDigits(hours);
        String mm = twoDigits(remainingMinutes);
        String ss = twoDigits(seconds);

        return hh + "h " + mm + "m " + ss + "s";
    }

    private static String twoDigits(int value) {
        if (value < 10) return "0" + value;
        return "" + value;
    }

    // 6) Caesar cipher
    private static void demo6_caesarCipher() {
        System.out.println("6) Caesar cipher");

        String msg = "Hello, World! Zebra zzz. Привет!";
        int shift = 3;

        String enc1 = caesarEncrypt(msg, shift);
        String enc2 = caesarEncrypt(msg); // default shift
        String dec1 = caesarEncrypt(enc1, -shift); // дешифровка тем же методом, но со сдвигом назад

        System.out.println("Original : " + msg);
        System.out.println("Encrypted (shift " + shift + "): " + enc1);
        System.out.println("Decrypted back        : " + dec1);
        System.out.println("Encrypted (default)   : " + enc2);

        System.out.println("Debug: шифрую только латинские буквы A-Z и a-z, остальное оставляю как есть.");
    }

    public static String caesarEncrypt(String message) {
        return caesarEncrypt(message, 3);
    }

    public static String caesarEncrypt(String message, int shift) {
        if (message == null) {
            return null;
        }

        // нормализуем shift, чтобы не было больших чисел
        int realShift = shift % 26;
        if (realShift < 0) realShift += 26;

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < message.length(); i++) {
            char c = message.charAt(i);
            char out = c;

            if (c >= 'A' && c <= 'Z') {
                int pos = c - 'A';
                int newPos = (pos + realShift) % 26;
                out = (char) ('A' + newPos);
            } else if (c >= 'a' && c <= 'z') {
                int pos = c - 'a';
                int newPos = (pos + realShift) % 26;
                out = (char) ('a' + newPos);
            }

            // debug иногда:
            if (i < 5) {
                System.out.println("Debug: i=" + i + " '" + c + "' -> '" + out + "'");
            }

            sb.append(out);
        }

        return sb.toString();
    }
}

