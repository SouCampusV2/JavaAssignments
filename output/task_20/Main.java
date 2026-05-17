import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Task 20: Challenge 20 (Nested classes) ===");
        System.out.println();

        demoMealWithInnerBurger();
        System.out.println();

        demoLocalAndAnonymousClasses();
        System.out.println();

        System.out.println("=== End ===");
    }

    private static void demoMealWithInnerBurger() {
        System.out.println("1) Inner classes: Meal + inner Burger");

        Meal meal = new Meal("Regular meal");
        meal.addBurgerToppings("Cheese", "Tomato", "Bacon", "Onion", "Lettuce");
        System.out.println(meal);

        Meal meal2 = new Meal("Kids meal");
        meal2.addBurgerToppings("Tomato", "Lettuce");
        System.out.println(meal2);
    }

    private static void demoLocalAndAnonymousClasses() {
        System.out.println("2) Local and anonymous classes");

        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Hanno", "Kalda", LocalDate.of(2014, 3, 1)));
        employees.add(new Employee("Jenni", "Jarv", LocalDate.of(2012, 5, 15)));
        employees.add(new Employee("Kaarel", "Mets", LocalDate.of(2016, 9, 10)));
        employees.add(new Employee("Lembe", "Laht", LocalDate.of(2012, 11, 20)));
        employees.add(new Employee("Liisi", "Rand", LocalDate.of(2021, 2, 2)));
        employees.add(new Employee("Pille", "Jogi", LocalDate.of(2001, 6, 30)));

        printSortedByYearsWorked(employees);
    }

    private static void printSortedByYearsWorked(List<Employee> employees) {
        // Local class
        class DecoratedEmployee {
            private Employee employee;
            private String fullName;
            private int yearsWorked;

            public DecoratedEmployee(Employee employee) {
                this.employee = employee;
                this.fullName = employee.firstName() + " " + employee.lastName();
                int currentYear = LocalDate.now().getYear();
                this.yearsWorked = currentYear - employee.hireDate().getYear();
            }

            public String getFullName() {
                return fullName;
            }

            public int getYearsWorked() {
                return yearsWorked;
            }

            @Override
            public String toString() {
                return fullName + " has been an employee for " + yearsWorked + " years";
            }
        }

        List<DecoratedEmployee> decorated = new ArrayList<>();
        for (Employee e : employees) {
            decorated.add(new DecoratedEmployee(e));
        }

        System.out.println("Original order:");
        for (DecoratedEmployee de : decorated) {
            System.out.println(de);
        }

        // Anonymous class Comparator: sort by years worked, then full name
        decorated.sort(new Comparator<DecoratedEmployee>() {
            @Override
            public int compare(DecoratedEmployee a, DecoratedEmployee b) {
                int cmp = Integer.compare(a.getYearsWorked(), b.getYearsWorked());
                if (cmp != 0) return cmp;
                return a.getFullName().compareToIgnoreCase(b.getFullName());
            }
        });

        System.out.println();
        System.out.println("Sorted order:");
        for (DecoratedEmployee de : decorated) {
            System.out.println(de);
        }
    }
}
