import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Task 14: Challenge 14 (Lists) ===");
        System.out.println("Demo with scripted input (so program doesn't hang).");
        System.out.println();

        String fakeInput = ""
                + "1\n"
                + "milk, bread, eggs\n"
                + "1\n"
                + "bread, apples, banana\n"
                + "2\n"
                + "eggs, fish\n"
                + "2\n"
                + "banana\n"
                + "0\n";

        runGroceryProgram(new Scanner(new ByteArrayInputStream(fakeInput.getBytes(StandardCharsets.UTF_8))));

        System.out.println();
        System.out.println("=== End ===");
    }

    public static void runGroceryProgramInteractive() {
        runGroceryProgram(new Scanner(System.in));
    }

    public static void runGroceryProgram(Scanner scanner) {
        List<String> groceryList = new ArrayList<>();
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "0":
                    running = false;
                    System.out.println("Shutdown.");
                    break;
                case "1":
                    System.out.println("Enter item(s), comma delimited:");
                    String addLine = scanner.nextLine();
                    addItems(groceryList, addLine);
                    printSortedList(groceryList);
                    break;
                case "2":
                    System.out.println("Enter item(s) to remove, comma delimited:");
                    String removeLine = scanner.nextLine();
                    removeItems(groceryList, removeLine);
                    printSortedList(groceryList);
                    break;
                default:
                    System.out.println("Invalid action: " + choice);
                    break;
            }
        }
    }

    private static void printMenu() {
        System.out.println("Available actions:");
        System.out.println("0 - to shutdown");
        System.out.println("1 - to add item(s) to list (comma delimited list)");
        System.out.println("2 - to remove any items (comma delimited list)");
        System.out.print("Enter a number for which action you want to do: ");
    }

    private static void addItems(List<String> list, String commaDelimited) {
        String[] parts = commaDelimited.split(",");
        for (String part : parts) {
            String item = normalizeItem(part);
            if (item.length() == 0) continue;

            if (!containsIgnoreCase(list, item)) {
                list.add(item);
                System.out.println("Debug add: added \"" + item + "\"");
            } else {
                System.out.println("Debug add: duplicate skipped \"" + item + "\"");
            }
        }
    }

    private static void removeItems(List<String> list, String commaDelimited) {
        String[] parts = commaDelimited.split(",");
        for (String part : parts) {
            String item = normalizeItem(part);
            if (item.length() == 0) continue;

            int idx = indexOfIgnoreCase(list, item);
            if (idx >= 0) {
                String removed = list.remove(idx);
                System.out.println("Debug remove: removed \"" + removed + "\"");
            } else {
                System.out.println("Debug remove: not found \"" + item + "\"");
            }
        }
    }

    private static void printSortedList(List<String> list) {
        List<String> copy = new ArrayList<>(list);
        Collections.sort(copy, String.CASE_INSENSITIVE_ORDER);
        System.out.println("Sorted grocery list: " + copy);
    }

    private static String normalizeItem(String s) {
        return s.trim().toLowerCase();
    }

    private static boolean containsIgnoreCase(List<String> list, String item) {
        return indexOfIgnoreCase(list, item) >= 0;
    }

    private static int indexOfIgnoreCase(List<String> list, String item) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equalsIgnoreCase(item)) {
                return i;
            }
        }
        return -1;
    }
}

