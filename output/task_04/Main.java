import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Task 04: Challenge 4 (Loops) ===");
        System.out.println();

        demo1_primesInRange();
        System.out.println();

        demo2_fibonacciCheck();
        System.out.println();

        demo3_digitSum();
        System.out.println();

        demo4_palindrome();
        System.out.println();

        demo5_passwordGenerator();
        System.out.println();

        System.out.println("=== End ===");
    }

    // 1) Prime numbers
    private static void demo1_primesInRange() {
        System.out.println("1) Prime numbers in range");

        int a = 1;
        int b = 30;
        int count = countPrimesInRange(a, b);
        System.out.println("Range [" + a + ", " + b + "] -> prime count = " + count);

        System.out.println("Debug: проверю ещё пару диапазонов");
        System.out.println("Range [10, 10] -> " + countPrimesInRange(10, 10));
        System.out.println("Range [30, 1] (swap expected) -> " + countPrimesInRange(30, 1));
        System.out.println("Range [-10, 10] -> " + countPrimesInRange(-10, 10));
    }

    public static int countPrimesInRange(int start, int end) {
        int from = start;
        int to = end;
        if (from > to) {
            // как студент: просто поменяю местами
            int tmp = from;
            from = to;
            to = tmp;
        }

        int count = 0;
        for (int n = from; n <= to; n++) {
            if (isPrime(n)) {
                count++;
            }
        }
        return count;
    }

    private static boolean isPrime(int n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;

        // тупой, но понятный перебор до sqrt
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    // 2) Fibonacci numbers
    private static void demo2_fibonacciCheck() {
        System.out.println("2) Fibonacci number check");

        int[] tests = { -1, 0, 1, 2, 3, 4, 5, 8, 13, 21, 22, 34, 35, 144, 145 };
        for (int x : tests) {
            boolean ok = isFibonacci(x);
            System.out.println("x=" + x + " -> isFibonacci=" + ok);
        }

        System.out.println("Debug: я делаю через генерацию последовательности, это не самое быстрое, но понятное.");
    }

    public static boolean isFibonacci(int number) {
        if (number < 0) return false;
        if (number == 0) return true;
        if (number == 1) return true;

        int a = 0;
        int b = 1;

        while (b < number) {
            int next = a + b;
            // debug (не для каждого числа, а только чуть-чуть)
            if (next < 50) {
                System.out.println("Debug fib: a=" + a + ", b=" + b + " -> next=" + next);
            }
            a = b;
            b = next;
        }

        return b == number;
    }

    // 3) Digit sum
    private static void demo3_digitSum() {
        System.out.println("3) Digit sum");

        int[] tests = { 125, 0, 9, 10, 100, 9999, -10 };
        for (int n : tests) {
            int sum = sumDigits(n);
            System.out.println("n=" + n + " -> sumDigits=" + sum);
        }
    }

    public static int sumDigits(int number) {
        if (number < 0) {
            return -1;
        }
        if (number < 10) {
            return number;
        }

        int sum = 0;
        int temp = number;
        while (temp > 0) {
            int digit = temp % 10;
            sum += digit;
            System.out.println("Debug digits: temp=" + temp + ", digit=" + digit + ", sumNow=" + sum);
            temp = temp / 10;
        }
        return sum;
    }

    // 4) Palindromic Numbers
    private static void demo4_palindrome() {
        System.out.println("4) Palindromic numbers");

        int[] tests = { 707, 1221, 11212, 121, 1001, 10, -121, 0, 5 };
        for (int n : tests) {
            boolean ok = isPalindrome(n);
            System.out.println("n=" + n + " -> isPalindrome=" + ok);
        }
    }

    public static boolean isPalindrome(int number) {
        // Я решил: отрицательные тоже можно считать палиндромом по цифрам (как в некоторых задачах),
        // поэтому беру модуль. Это допущение, но оно простое.
        int original = number;
        int n = (number < 0) ? -number : number;

        int reversed = 0;
        int temp = n;
        while (temp > 0) {
            int digit = temp % 10;
            reversed = reversed * 10 + digit;
            System.out.println("Debug pal: temp=" + temp + ", digit=" + digit + ", reversedNow=" + reversed);
            temp = temp / 10;
        }

        boolean result = (reversed == n);
        System.out.println("Debug pal: original=" + original + ", abs=" + n + ", reversed=" + reversed + ", result=" + result);
        return result;
    }

    // 5) Generate a password
    private static void demo5_passwordGenerator() {
        System.out.println("5) Generate a password");

        int[] lengths = { 8, 10, 12, 7 };
        for (int len : lengths) {
            String pwd = generatePassword(len);
            System.out.println("len=" + len + " -> password=" + pwd);
            if (pwd != null) {
                System.out.println("Debug check: " + checkPasswordRules(pwd));
            }
            System.out.println();
        }
    }

    public static String generatePassword(int length) {
        if (length < 8) {
            return null;
        }

        String digits = "0123456789";
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String special = "!@#$%^&*()-_+=?";

        List<Character> chars = new ArrayList<>();

        // гарантируем минимум по одному символу каждого типа
        chars.add(randomCharFrom(digits));
        chars.add(randomCharFrom(lower));
        chars.add(randomCharFrom(upper));
        chars.add(randomCharFrom(special));

        String all = digits + lower + upper + special;
        while (chars.size() < length) {
            chars.add(randomCharFrom(all));
        }

        // перемешаем, чтобы "обязательные" не всегда были в начале
        Collections.shuffle(chars);

        StringBuilder sb = new StringBuilder();
        for (char c : chars) {
            sb.append(c);
        }

        return sb.toString();
    }

    private static char randomCharFrom(String s) {
        int index = (int) (Math.random() * s.length());
        char c = s.charAt(index);
        System.out.println("Debug random: sourceLen=" + s.length() + ", index=" + index + ", char='" + c + "'");
        return c;
    }

    // небольшая “самопроверка” правил (не обязательно, но полезно)
    private static String checkPasswordRules(String pwd) {
        boolean hasDigit = false;
        boolean hasLower = false;
        boolean hasUpper = false;
        boolean hasSpecial = false;

        String special = "!@#$%^&*()-_+=?";

        for (int i = 0; i < pwd.length(); i++) {
            char c = pwd.charAt(i);
            if (c >= '0' && c <= '9') hasDigit = true;
            else if (c >= 'a' && c <= 'z') hasLower = true;
            else if (c >= 'A' && c <= 'Z') hasUpper = true;
            else if (special.indexOf(c) >= 0) hasSpecial = true;
        }

        return "hasDigit=" + hasDigit + ", hasLower=" + hasLower + ", hasUpper=" + hasUpper + ", hasSpecial=" + hasSpecial;
    }
}

