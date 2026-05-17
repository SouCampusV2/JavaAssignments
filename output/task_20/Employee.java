import java.time.LocalDate;

public class Employee {
    private String firstName;
    private String lastName;
    private LocalDate hireDate;

    public Employee(String firstName, String lastName, LocalDate hireDate) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.hireDate = hireDate;
    }

    public String firstName() {
        return firstName;
    }

    public String lastName() {
        return lastName;
    }

    public LocalDate hireDate() {
        return hireDate;
    }
}

