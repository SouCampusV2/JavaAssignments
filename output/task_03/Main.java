import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Task 03: Challenge 3 (Switch) ===");
        System.out.println();

        demo1_phoneticAlphabet();
        System.out.println();

        demo2_dayOfWeek();
        System.out.println();

        demo3_phoneNumbers();
        System.out.println();

        demo4_zodiacSigns();
        System.out.println();

        demo5_currencyRates();
        System.out.println();

        System.out.println("=== End ===");
    }

    // 1) Phonetic alphabet (traditional switch)
    private static void demo1_phoneticAlphabet() {
        System.out.println("1) Phonetic alphabet (traditional switch)");

        char[] tests = { 'A', 'C', 'R', 'Z', 'b', '1', '?' };
        for (char ch : tests) {
            printNatoWord(ch);
        }
    }

    public static void printNatoWord(char letter) {
        char upper = Character.toUpperCase(letter);

        switch (upper) {
            case 'A':
                System.out.println(letter + " -> Alfa");
                break;
            case 'B':
                System.out.println(letter + " -> Bravo");
                break;
            case 'C':
                System.out.println(letter + " -> Charlie");
                break;
            case 'D':
                System.out.println(letter + " -> Delta");
                break;
            case 'E':
                System.out.println(letter + " -> Echo");
                break;
            case 'F':
                System.out.println(letter + " -> Foxtrot");
                break;
            case 'G':
                System.out.println(letter + " -> Golf");
                break;
            case 'H':
                System.out.println(letter + " -> Hotel");
                break;
            case 'I':
                System.out.println(letter + " -> India");
                break;
            case 'J':
                System.out.println(letter + " -> Juliett");
                break;
            case 'K':
                System.out.println(letter + " -> Kilo");
                break;
            case 'L':
                System.out.println(letter + " -> Lima");
                break;
            case 'M':
                System.out.println(letter + " -> Mike");
                break;
            case 'N':
                System.out.println(letter + " -> November");
                break;
            case 'O':
                System.out.println(letter + " -> Oscar");
                break;
            case 'P':
                System.out.println(letter + " -> Papa");
                break;
            case 'Q':
                System.out.println(letter + " -> Quebec");
                break;
            case 'R':
                System.out.println(letter + " -> Romeo");
                break;
            case 'S':
                System.out.println(letter + " -> Sierra");
                break;
            case 'T':
                System.out.println(letter + " -> Tango");
                break;
            case 'U':
                System.out.println(letter + " -> Uniform");
                break;
            case 'V':
                System.out.println(letter + " -> Victor");
                break;
            case 'W':
                System.out.println(letter + " -> Whiskey");
                break;
            case 'X':
                System.out.println(letter + " -> X-ray");
                break;
            case 'Y':
                System.out.println(letter + " -> Yankee");
                break;
            case 'Z':
                System.out.println(letter + " -> Zulu");
                break;
            default:
                System.out.println(letter + " -> not found in NATO alphabet");
                break;
        }
    }

    // 2) Day of the week
    private static void demo2_dayOfWeek() {
        System.out.println("2) Day of the week");

        for (int day = 0; day <= 7; day++) {
            printDayOfWeek(day);
        }
    }

    // В задании просят "enhanced switch expression", но на Java 8 его нет.
    // Я сделал максимально похожее: обычный switch, который присваивает String.
    public static void printDayOfWeek(int day) {
        String dayOfTheWeek;
        switch (day) {
            case 1:
                dayOfTheWeek = "Monday";
                break;
            case 2:
                dayOfTheWeek = "Tuesday";
                break;
            case 3:
                dayOfTheWeek = "Wednesday";
                break;
            case 4:
                dayOfTheWeek = "Thursday";
                break;
            case 5:
                dayOfTheWeek = "Friday";
                break;
            case 6:
                dayOfTheWeek = "Saturday";
                break;
            case 7:
                dayOfTheWeek = "Sunday";
                break;
            default:
                dayOfTheWeek = "Invalid day";
                break;
        }

        System.out.println("day=" + day + ", dayOfTheWeek=" + dayOfTheWeek);
    }

    // 3) Phone numbers -> country
    private static void demo3_phoneNumbers() {
        System.out.println("3) Phone numbers -> country name");

        String[] tests = {
                "+3725012345",   // Estonia
                "+37120123456",  // Latvia
                "+37061234567",  // Lithuania
                "+358401234567", // Finland
                "+46 70 123 45 67", // Sweden (with spaces)
                "+7 999 1234567",   // Russia (пример)
                "003724001122",  // Estonia but with 00 prefix
                "12345"
        };

        for (String phone : tests) {
            String country = countryFromPhone(phone);
            System.out.println("phone=\"" + phone + "\" -> " + country);
        }

        System.out.println();
        long phoneLong = 3725012345L;
        System.out.println("phoneLong=" + phoneLong + " -> " + countryFromPhone(phoneLong));
    }

    public static String countryFromPhone(String phone) {
        if (phone == null) {
            return "Unknown";
        }

        // убираю пробелы/дефисы/скобки, и превращаю 00... в +...
        String cleaned = phone.trim()
                .replace(" ", "")
                .replace("-", "")
                .replace("(", "")
                .replace(")", "");

        if (cleaned.startsWith("00")) {
            cleaned = "+" + cleaned.substring(2);
        }

        if (!cleaned.startsWith("+")) {
            return "Unknown";
        }

        // debug
        System.out.println("Debug: cleaned phone = " + cleaned);

        String code;
        if (cleaned.startsWith("+372")) code = "372";
        else if (cleaned.startsWith("+371")) code = "371";
        else if (cleaned.startsWith("+370")) code = "370";
        else if (cleaned.startsWith("+358")) code = "358";
        else if (cleaned.startsWith("+46")) code = "46";
        else if (cleaned.startsWith("+47")) code = "47";
        else if (cleaned.startsWith("+45")) code = "45";
        else if (cleaned.startsWith("+48")) code = "48";
        else if (cleaned.startsWith("+49")) code = "49";
        else if (cleaned.startsWith("+7")) code = "7";
        else code = "unknown";

        // В Java 8 нет switch-expression, поэтому обычный switch.
        String country;
        switch (code) {
            case "372":
                country = "Estonia";
                break;
            case "371":
                country = "Latvia";
                break;
            case "370":
                country = "Lithuania";
                break;
            case "358":
                country = "Finland";
                break;
            case "46":
                country = "Sweden";
                break;
            case "47":
                country = "Norway";
                break;
            case "45":
                country = "Denmark";
                break;
            case "48":
                country = "Poland";
                break;
            case "49":
                country = "Germany";
                break;
            case "7":
                country = "Russia";
                break;
            default:
                country = "Unknown";
                break;
        }

        return country;
    }

    public static String countryFromPhone(long phone) {
        // просто считаем, что long задан как "372...." без плюса
        String asString = "+" + phone;
        return countryFromPhone(asString);
    }

    // 4) Zodiac signs
    private static void demo4_zodiacSigns() {
        System.out.println("4) Zodiac signs");

        System.out.println("By day/month (21.03) -> " + zodiacSign(21, 3));
        System.out.println("By string (\"2000-12-31\") -> " + zodiacSign("2000-12-31"));
        System.out.println("By LocalDate (2026-05-06) -> " + zodiacSign(LocalDate.of(2026, 5, 6)));
        System.out.println("Invalid date (31 Feb) -> " + zodiacSign(31, 2));
    }

    public static String zodiacSign(int day, int month) {
        // базовая валидация (очень простая)
        if (month < 1 || month > 12 || day < 1 || day > 31) {
            return "Invalid date";
        }

        // Супер-простая проверка дней в месяце (без високосности, для простоты)
        int maxDay = daysInMonthSimple(month);
        if (day > maxDay) {
            return "Invalid date";
        }

        // Я делаю switch по месяцу, а внутри if по "границе" знака.
        String sign;
        switch (month) {
            case 1:
                sign = (day <= 19) ? "Capricorn" : "Aquarius";
                break;
            case 2:
                sign = (day <= 18) ? "Aquarius" : "Pisces";
                break;
            case 3:
                sign = (day <= 20) ? "Pisces" : "Aries";
                break;
            case 4:
                sign = (day <= 19) ? "Aries" : "Taurus";
                break;
            case 5:
                sign = (day <= 20) ? "Taurus" : "Gemini";
                break;
            case 6:
                sign = (day <= 20) ? "Gemini" : "Cancer";
                break;
            case 7:
                sign = (day <= 22) ? "Cancer" : "Leo";
                break;
            case 8:
                sign = (day <= 22) ? "Leo" : "Virgo";
                break;
            case 9:
                sign = (day <= 22) ? "Virgo" : "Libra";
                break;
            case 10:
                sign = (day <= 22) ? "Libra" : "Scorpio";
                break;
            case 11:
                sign = (day <= 21) ? "Scorpio" : "Sagittarius";
                break;
            case 12:
                sign = (day <= 21) ? "Sagittarius" : "Capricorn";
                break;
            default:
                sign = "Invalid date";
                break;
        }

        // debug
        System.out.println("Debug: month=" + month + ", day=" + day + " => sign=" + sign);
        return sign;
    }

    public static String zodiacSign(String yyyyMmDd) {
        if (yyyyMmDd == null) return "Invalid date";
        try {
            LocalDate d = LocalDate.parse(yyyyMmDd);
            return zodiacSign(d);
        } catch (Exception ex) {
            return "Invalid date";
        }
    }

    public static String zodiacSign(LocalDate date) {
        if (date == null) return "Invalid date";
        return zodiacSign(date.getDayOfMonth(), date.getMonthValue());
    }

    private static int daysInMonthSimple(int month) {
        switch (month) {
            case 2:
                return 29; // специально допускаю 29, чтобы не усложнять
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
            default:
                return 31;
        }
    }

    // 5) Currency rates
    private static void demo5_currencyRates() {
        System.out.println("5) Currency rates (very simplified)");

        double eur = 10.0;
        String[] currencies = { "SEK", "PLN", "CZK", "HUF", "DKK", "NOK", "RON", "BGN", "CHF", "GBP", "XXX" };

        for (String c : currencies) {
            Double out = convertEurToCurrency(eur, c);
            System.out.println("EUR " + eur + " -> " + c + " = " + out);
        }

        System.out.println();

        double amount = 100.0;
        for (String c : currencies) {
            Double back = convertCurrencyToEur(amount, c);
            System.out.println(c + " " + amount + " -> EUR = " + back);
        }
    }

    // конвертация EUR -> валюта
    public static Double convertEurToCurrency(Double amountEur, String currency) {
        if (amountEur == null || currency == null) return null;
        if (amountEur < 0) return null;

        double rate = getRateEurToCurrency(currency);
        if (rate <= 0) return null;

        double result = amountEur * rate;
        System.out.println("Debug: EUR->" + currency + " rate=" + rate + ", result=" + result);
        return result;
    }

    // конвертация валюта -> EUR
    public static Double convertCurrencyToEur(Double amount, String currency) {
        if (amount == null || currency == null) return null;
        if (amount < 0) return null;

        double rate = getRateEurToCurrency(currency);
        if (rate <= 0) return null;

        double result = amount / rate;
        System.out.println("Debug: " + currency + "->EUR rate=" + rate + ", result=" + result);
        return result;
    }

    // Очень упрощённые rates (не реальные, просто пример).
    private static double getRateEurToCurrency(String currency) {
        String cur = currency.trim().toUpperCase();

        double rate;
        switch (cur) {
            case "SEK":
                rate = 11.0;
                break;
            case "PLN":
                rate = 4.3;
                break;
            case "CZK":
                rate = 25.0;
                break;
            case "HUF":
                rate = 390.0;
                break;
            case "DKK":
                rate = 7.45;
                break;
            case "NOK":
                rate = 11.5;
                break;
            case "RON":
                rate = 5.0;
                break;
            case "BGN":
                rate = 1.95;
                break;
            case "CHF":
                rate = 0.98;
                break;
            case "GBP":
                rate = 0.86;
                break;
            default:
                rate = -1.0;
                break;
        }
        return rate;
    }
}

