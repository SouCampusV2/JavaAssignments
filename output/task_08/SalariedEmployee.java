public class SalariedEmployee extends Employee {
    private double annualSalary;
    private boolean retired;

    public SalariedEmployee(String name, int birthYear, String employeeId, int hireYear, double annualSalary) {
        super(name, birthYear, employeeId, hireYear);
        this.annualSalary = annualSalary;
        this.retired = false;
    }

    public void retire() {
        this.retired = true;
    }

    public boolean isRetired() {
        return retired;
    }

    @Override
    public double collectPay() {
        double monthly = annualSalary / 12.0;
        if (retired) {
            monthly = monthly * 0.8;
        }
        System.out.println("Debug salaried collectPay: annual=" + annualSalary + ", retired=" + retired + ", monthly=" + monthly);
        return monthly;
    }
}

