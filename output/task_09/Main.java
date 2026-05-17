import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Task 09: Challenge 9 (Strings) ===");
        System.out.println();

        String badText = "   Hello  ,world !  This  is  a test  .  " +
                "Number  3 . 14  is wrong ,  but  2.  71 too. " +
                "Quote ? \"  Wow ! \"  And brackets !  )  " +
                "Commas , \"  like this\"  and dashes  -  between words  and  10  -  20  .   ";

        System.out.println("Original:");
        System.out.println(badText);

        System.out.println();
        String fixed = spaceInvestigator(badText);

        System.out.println();
        System.out.println("Fixed:");
        System.out.println(fixed);

        System.out.println();
        System.out.println("=== End ===");
    }

    // Главный метод: прогоняем шаги и печатаем отчёт
    public static String spaceInvestigator(String text) {
        if (text == null) {
            System.out.println("Input text is null");
            return null;
        }

        List<String> report = new ArrayList<>();
        String current = text;

        current = applyStep("1) Trim spaces at start/end", current, report, Main::ruleTrim);
        current = applyStep("2) Collapse multiple spaces", current, report, Main::ruleCollapseSpaces);
        current = applyStep("3) Remove spaces before punctuation", current, report, Main::ruleNoSpaceBeforePunctuation);
        current = applyStep("4) Ensure space after punctuation (.,;:!?), basic", current, report, Main::ruleSpaceAfterPunctuation);
        current = applyStep("5) Fix decimal periods between numerals", current, report, Main::ruleFixDecimalPeriod);
        current = applyStep("6) Fix spaces around quotes/brackets after ?/!", current, report, Main::ruleNoSpaceBeforeClosingAfterBangOrQuestion);
        current = applyStep("7) Fix comma before closing quote", current, report, Main::ruleCommaBeforeClosingQuote);
        current = applyStep("8) Fix spaces around hyphen/dash between words/numbers", current, report, Main::ruleHyphenBetweenTokens);

        System.out.println("Report:");
        for (String line : report) {
            System.out.println(line);
        }

        return current;
    }

    // ----- helper for reporting -----

    private interface TextRule {
        String apply(String s);
    }

    private static String applyStep(String title, String before, List<String> report, TextRule rule) {
        String after = rule.apply(before);
        boolean changed = !before.equals(after);
        report.add(title + " -> " + (changed ? "CHANGED" : "no change"));
        if (changed) {
            System.out.println();
            System.out.println(title);
            System.out.println("Before: [" + before + "]");
            System.out.println("After : [" + after + "]");
        }
        return after;
    }

    // ----- RULES (минимум 6) -----

    // Rule: no spaces before and after text
    private static String ruleTrim(String s) {
        return s.trim();
    }

    // Rule: no double spaces
    private static String ruleCollapseSpaces(String s) {
        // заменяем 2+ пробела на 1
        return s.replaceAll(" {2,}", " ");
    }

    // Rule: no space BEFORE punctuation like , . ; : ! ?
    private static String ruleNoSpaceBeforePunctuation(String s) {
        // "word ," -> "word,"
        return s.replaceAll(" \\s*([,.;:!?])", "$1");
    }

    // Rule: there must be a space AFTER punctuation in many cases
    private static String ruleSpaceAfterPunctuation(String s) {
        // Простейшее: если после знака препинания сразу буква/цифра, добавляем пробел.
        // Пример: "Hi,world" -> "Hi, world"
        // Исключения типа "..." не обрабатываю идеально, но это учебная версия.
        return s.replaceAll("([,.;:!?])([A-Za-z0-9])", "$1 $2");
    }

    // Rule: no space around decimal period between numerals: "3 . 14" -> "3.14"
    private static String ruleFixDecimalPeriod(String s) {
        // "digit . digit" with any spaces around dot
        return s.replaceAll("(\\d)\\s*\\.\\s*(\\d)", "$1.$2");
    }

    // Rule: no space before/after ? or ! when followed by closing quote/parenthesis/bracket
    // Example: "Wow ! \" " -> "Wow!\" "
    private static String ruleNoSpaceBeforeClosingAfterBangOrQuestion(String s) {
        // убираем пробел перед ! или ? если дальше закрывающая кавычка/скобка
        s = s.replaceAll("\\s*([!?])\\s*([\\\"\\)\\]\\}])", "$1$2");
        return s;
    }

    // Rule: no space before/after comma followed by closing quote
    private static String ruleCommaBeforeClosingQuote(String s) {
        // ", \"" or " ,\"" -> ",\""
        return s.replaceAll("\\s*,\\s*(\\\")", ",$1");
    }

    // Rule: no spaces around hyphen when inserted between tokens (word-word, 10-20)
    private static String ruleHyphenBetweenTokens(String s) {
        // "word - word" -> "word-word"
        // "10 - 20" -> "10-20"
        // Я ограничил на простой дефис '-', потому что так проще.
        return s.replaceAll("([A-Za-z0-9])\\s*-\\s*([A-Za-z0-9])", "$1-$2");
    }
}

