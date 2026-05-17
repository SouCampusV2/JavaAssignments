import java.util.Comparator;

public class ScoredStudent extends Student {
    private double percentComplete;

    public static final Comparator<ScoredStudent> BY_PERCENT_COMPLETE =
            Comparator.comparingDouble(ScoredStudent::getPercentComplete)
                    .thenComparingInt(ScoredStudent::getStudentId);

    public ScoredStudent(int studentId, String name, String course, int year, double percentComplete) {
        super(studentId, name, course, year);
        this.percentComplete = percentComplete;
    }

    public double getPercentComplete() {
        return percentComplete;
    }

    @Override
    public boolean matchFieldValue(String fieldName, Object value) {
        if ("percentComplete".equalsIgnoreCase(fieldName) && value instanceof Number) {
            double threshold = ((Number) value).doubleValue();
            return percentComplete <= threshold;
        }
        return super.matchFieldValue(fieldName, value);
    }

    @Override
    public String toString() {
        return "ScoredStudent{id=" + getStudentId() +
                ", name='" + getName() + '\'' +
                ", course='" + getCourse() + '\'' +
                ", year=" + getYear() +
                ", percentComplete=" + percentComplete + "}";
    }
}

