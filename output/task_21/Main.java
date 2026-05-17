import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Task 21: Challenge 21 (Lambdas) ===");
        System.out.println();

        String[] names = {"aNna", "maX", "liiSI", "kaarel", "boB", "Marta", "otto"};

        System.out.println("Original array:");
        Arrays.stream(names).forEach(n -> System.out.println("- " + n));
        System.out.println();

        // 1) uppercase
        Arrays.setAll(names, i -> names[i].toUpperCase());
        System.out.println("After uppercase:");
        Arrays.stream(names).forEach(n -> System.out.println("- " + n));
        System.out.println();

        // 2) add random middle initial with period
        Random rnd = new Random(21);
        Arrays.setAll(names, i -> {
            char middle = (char) ('A' + rnd.nextInt(26));
            return names[i] + " " + middle + ".";
        });
        System.out.println("After adding random middle initial:");
        Arrays.stream(names).forEach(n -> System.out.println("- " + n));
        System.out.println();

        // 3) add last name as reverse of first name
        Arrays.setAll(names, i -> {
            String[] parts = names[i].split(" ");
            String first = parts[0];
            String middle = parts[1];
            String last = new StringBuilder(first).reverse().toString();
            return first + " " + middle + " " + last;
        });
        System.out.println("After adding reversed last name:");
        Arrays.stream(names).forEach(n -> System.out.println("- " + n));
        System.out.println();

        // 4) create modifiable ArrayList and remove palindromic full names
        List<String> list = new ArrayList<>(Arrays.asList(names));

        // remove where last name equals first name
        list.removeIf(fullName -> {
            String[] p = fullName.split(" ");
            String first = p[0];
            String last = p[2];
            boolean remove = first.equals(last);
            if (remove) {
                System.out.println("Debug removeIf: removing palindrome name -> " + fullName);
            }
            return remove;
        });

        System.out.println("Final modifiable list (after removeIf):");
        list.forEach(n -> System.out.println("- " + n));

        System.out.println();
        System.out.println("=== End ===");
    }
}

