import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Task 06: Challenge 6 (Classes) ===");
        System.out.println();

        demo1_bankAccount();
        System.out.println();

        demo2_calculator();
        System.out.println();

        demo3_customer();
        System.out.println();

        demo4_ghibliFilms();
        System.out.println();

        System.out.println("=== End ===");
    }

    // --------- 1) Bank account ----------

    private static void demo1_bankAccount() {
        System.out.println("1) Bank account");

        Account acc = new Account();
        acc.setAccountNumber("EE123");
        acc.setCustomerName("Ivan Studentov");
        acc.setEmail("ivan@example.com");
        acc.setPhoneNumber("+3725012345");
        acc.setBalance(100.0);

        System.out.println("Created account: " + acc.getAccountNumber() + ", name=" + acc.getCustomerName());
        System.out.println("Balance at start: " + acc.getBalance());

        acc.deposit(50.0);
        System.out.println("After deposit 50 -> balance=" + acc.getBalance());

        acc.withdraw(30.0);
        System.out.println("After withdraw 30 -> balance=" + acc.getBalance());

        acc.withdraw(1000.0); // should be denied
        System.out.println("After withdraw 1000 -> balance=" + acc.getBalance());

        acc.deposit(-10); // invalid
        System.out.println("After deposit -10 -> balance=" + acc.getBalance());
    }

    // --------- 2) Calculator ----------

    private static void demo2_calculator() {
        System.out.println("2) Calculator");

        Calculator calculator = new Calculator();
        calculator.setFirstNumber(5.0);
        calculator.setSecondNumber(4);
        System.out.println("add= " + calculator.getAdditionResult());
        System.out.println("subtract= " + calculator.getSubtractionResult());
        calculator.setFirstNumber(5.25);
        calculator.setSecondNumber(0);
        System.out.println("multiply= " + calculator.getMultiplicationResult());
        System.out.println("divide= " + calculator.getDivisionResult());
    }

    // --------- 3) Customer ----------

    private static void demo3_customer() {
        System.out.println("3) Customer constructors");

        Customer c1 = new Customer("Alice", 1000.0, "alice@example.com");
        Customer c2 = new Customer();
        Customer c3 = new Customer("Bob", "bob@example.com");

        printCustomer("c1", c1);
        printCustomer("c2", c2);
        printCustomer("c3", c3);
    }

    private static void printCustomer(String label, Customer c) {
        System.out.println(label + ": name=" + c.getName() +
                ", creditLimit=" + c.getCreditLimit() +
                ", email=" + c.getEmailAddress());
    }

    // --------- 4) Studio Ghibli films ----------

    private static void demo4_ghibliFilms() {
        System.out.println("4) Studio Ghibli films (read from file + simple UI)");

        String path = "output/task_06/films.txt";
        List<Film> films = readFilmsFromFile(path);

        if (films.size() == 0) {
            System.out.println("No films loaded. Check file: " + path);
            return;
        }

        // Чтобы не зависнуть при автозапуске, делаю демо-ввод.
        // Реальная интерактивная версия ниже тоже есть.
        String fakeInput = ""
                + "list\n"
                + "1\n"
                + "3\n"
                + "q\n";
        Scanner scanner = new Scanner(fakeInput);
        runFilmsUi(films, scanner);

        System.out.println();
        System.out.println("Debug: If you want interactive mode, call runFilmsUiInteractive(films).");
    }

    public static void runFilmsUiInteractive(List<Film> films) {
        Scanner scanner = new Scanner(System.in);
        runFilmsUi(films, scanner);
    }

    private static void runFilmsUi(List<Film> films, Scanner scanner) {
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("== Films menu ==");
            System.out.println("Type:");
            System.out.println("- list  (show all)");
            System.out.println("- number (1.." + films.size() + ") to show details");
            System.out.println("- q to quit");
            System.out.print("Input: ");

            if (!scanner.hasNextLine()) {
                break;
            }
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("q")) {
                running = false;
            } else if (input.equalsIgnoreCase("list")) {
                for (int i = 0; i < films.size(); i++) {
                    System.out.println((i + 1) + ") " + films.get(i).getTitle() + " (" + films.get(i).getReleaseDate() + ")");
                }
            } else if (isInteger(input)) {
                int idx = Integer.parseInt(input);
                if (idx >= 1 && idx <= films.size()) {
                    Film f = films.get(idx - 1);
                    System.out.println("--- Film details ---");
                    System.out.println("Title: " + f.getTitle());
                    System.out.println("Director: " + f.getDirector());
                    System.out.println("Producer: " + f.getProducer());
                    System.out.println("Release date: " + f.getReleaseDate());
                    System.out.println("Running time: " + f.getRunningTimeMinutes() + " min");
                    if (f.getDescription() != null && f.getDescription().length() > 0) {
                        System.out.println("Description: " + f.getDescription());
                    }
                } else {
                    System.out.println("Invalid number. Use 1.." + films.size());
                }
            } else {
                System.out.println("Ignored input: \"" + input + "\"");
            }
        }
    }

    private static boolean isInteger(String s) {
        if (s == null || s.length() == 0) return false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') return false;
        }
        return true;
    }

    // Формат файла films.txt (очень простой, чтобы Scanner легко парсил):
    // title|director|producer|releaseDate|runningTimeMinutes|description
    private static List<Film> readFilmsFromFile(String path) {
        List<Film> result = new ArrayList<>();

        File file = new File(path);
        try (Scanner scanner = new Scanner(file, "UTF-8")) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.length() == 0) continue;
                if (line.startsWith("#")) continue;

                String[] parts = line.split("\\|", -1);
                if (parts.length < 5) {
                    System.out.println("Debug: bad line (not enough parts): " + line);
                    continue;
                }

                String title = parts[0];
                String director = parts[1];
                String producer = parts[2];
                String releaseDate = parts[3];
                int runningTime = safeParseInt(parts[4]);
                String description = (parts.length >= 6) ? parts[5] : "";

                Film film = new Film(title, director, producer, releaseDate, runningTime, description);
                result.add(film);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Debug: file not found: " + path);
        }

        System.out.println("Debug: loaded films count = " + result.size());
        return result;
    }

    private static int safeParseInt(String s) {
        try {
            return Integer.parseInt(s.trim());
        } catch (Exception ex) {
            return 0;
        }
    }
}
