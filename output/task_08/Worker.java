public class Worker {
    private String name;
    private int birthYear;

    public Worker(String name, int birthYear) {
        this.name = name;
        this.birthYear = birthYear;
    }

    public int getAge() {
        int currentYear = 2026;
        return currentYear - birthYear;
    }

    public String getName() {
        return name;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public double collectPay() {
        return 0.0;
    }

    @Override
    public String toString() {
        return "Worker{name='" + name + "', birthYear=" + birthYear + "}";
    }
}

