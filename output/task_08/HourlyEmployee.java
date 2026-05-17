public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    public HourlyEmployee(String name, int birthYear, String employeeId, int hireYear, double hourlyRate) {
        super(name, birthYear, employeeId, hireYear);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = 0;
    }

    public void setHoursWorked(int hoursWorked) {
        if (hoursWorked < 0) hoursWorked = 0;
        this.hoursWorked = hoursWorked;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double collectPay() {
        double pay = hourlyRate * hoursWorked;
        System.out.println("Debug hourly collectPay: rate=" + hourlyRate + ", hours=" + hoursWorked + ", pay=" + pay);
        return pay;
    }

    public double getDoublePay() {
        int normalHours = Math.min(hoursWorked, 40);
        int overtime = Math.max(0, hoursWorked - 40);

        double pay = normalHours * hourlyRate + overtime * hourlyRate * 2.0;
        System.out.println("Debug hourly doublePay: normal=" + normalHours + ", overtime=" + overtime + ", pay=" + pay);
        return pay;
    }
}

