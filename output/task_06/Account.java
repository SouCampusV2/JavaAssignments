public class Account {
    private String accountNumber;
    private double balance;
    private String customerName;
    private String email;
    private String phoneNumber;

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void deposit(double amount) {
        System.out.println("Debug deposit: amount=" + amount);
        if (amount <= 0) {
            System.out.println("Deposit rejected (amount must be positive)");
            return;
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        System.out.println("Debug withdraw: amount=" + amount + ", balanceBefore=" + balance);
        if (amount <= 0) {
            System.out.println("Withdraw rejected (amount must be positive)");
            return;
        }
        if (balance - amount < 0) {
            System.out.println("Withdraw denied (not enough funds)");
            return;
        }
        balance -= amount;
    }
}

