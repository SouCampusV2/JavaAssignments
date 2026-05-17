import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Task 19: Challenge 19 (Comparators) ===");
        System.out.println();

        QueryList<ScoredStudent> students = new QueryList<>();
        seedRandomStudents(students, 25);

        System.out.println("All random students:");
        for (ScoredStudent s : students) {
            System.out.println(s);
        }

        System.out.println();
        System.out.println("Students with percentComplete <= 50:");
        List<ScoredStudent> filtered = students.getMatches("percentComplete", 50.0);
        for (ScoredStudent s : filtered) {
            System.out.println(s);
        }

        System.out.println();
        System.out.println("Sorted by natural order (studentId):");
        filtered.sort(Comparator.naturalOrder());
        for (ScoredStudent s : filtered) {
            System.out.println(s);
        }

        System.out.println();
        System.out.println("Sorted by year, then course, then id:");
        filtered.sort(Student.BY_YEAR_THEN_COURSE);
        for (ScoredStudent s : filtered) {
            System.out.println(s);
        }

        System.out.println();
        System.out.println("=== End ===");
    }

    private static void seedRandomStudents(QueryList<ScoredStudent> students, int count) {
        String[] courses = {"Java", "Python", "C#", "SQL", "Web"};
        Random rnd = new Random(17);

        for (int i = 1; i <= count; i++) {
            int id = 1000 + i;
            int year = 1 + rnd.nextInt(4);
            String course = courses[rnd.nextInt(courses.length)];
            double percent = rnd.nextInt(101); // 0..100
            students.add(new ScoredStudent(id, "Student" + i, course, year, percent));
        }
    }
}
