public class Employee extends Worker {
    private String employeeId;
    private int hireYear;

    public Employee(String name, int birthYear, String employeeId, int hireYear) {
        super(name, birthYear);
        this.employeeId = employeeId;
        this.hireYear = hireYear;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public int getHireYear() {
        return hireYear;
    }

    @Override
    public String toString() {
        return "Employee{id='" + employeeId + "', name='" + getName() + "', hireYear=" + hireYear + "}";
    }
}

