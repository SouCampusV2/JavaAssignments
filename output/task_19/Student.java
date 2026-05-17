import java.util.Comparator;

public class Student implements Comparable<Student>, QueryItem {
    private int studentId;
    private String name;
    private String course;
    private int year;

    public static final Comparator<Student> BY_COURSE =
            Comparator.comparing(Student::getCourse)
                    .thenComparing(Student::getStudentId);

    public static final Comparator<Student> BY_YEAR_THEN_COURSE =
            Comparator.comparingInt(Student::getYear)
                    .thenComparing(Student::getCourse)
                    .thenComparingInt(Student::getStudentId);

    public Student(int studentId, String name, String course, int year) {
        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.year = year;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public int getYear() {
        return year;
    }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.studentId, other.studentId);
    }

    @Override
    public boolean matchFieldValue(String fieldName, Object value) {
        if ("studentId".equalsIgnoreCase(fieldName) && value instanceof Number) {
            return studentId == ((Number) value).intValue();
        }
        if ("name".equalsIgnoreCase(fieldName) && value instanceof String) {
            return name.equalsIgnoreCase((String) value);
        }
        if ("course".equalsIgnoreCase(fieldName) && value instanceof String) {
            return course.equalsIgnoreCase((String) value);
        }
        if ("year".equalsIgnoreCase(fieldName) && value instanceof Number) {
            return year == ((Number) value).intValue();
        }
        return false;
    }

    @Override
    public String toString() {
        return "Student{id=" + studentId + ", name='" + name + '\'' +
                ", course='" + course + '\'' + ", year=" + year + "}";
    }
}

