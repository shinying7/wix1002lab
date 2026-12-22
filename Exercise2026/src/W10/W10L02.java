package W10;

class BankAccount {
    private String name;
    private String icOrPassport;
    private double balance;

    public BankAccount(String name, String icOrPassport, double depositAmount) {
        this.name = name;
        this.icOrPassport = icOrPassport;
        if (depositAmount > 0) {
            balance = depositAmount;
        } else {
            balance = 0;
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.printf("Deposit RM%.2f successful\n", amount);
        } else {
            System.out.println("Deposit amount must be more than 0");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdraw amount must be more than 0");
        } else if (amount > balance) {
            System.out.printf("Withdraw RM%.2f failed: not enough balance\n", amount);
        } else {
            balance -= amount;
            System.out.printf("Withdraw RM%.2f successful\n", amount);
        }
    }

    public double getBalance() {
        return balance;
    }

    public void displayBalance() {
        System.out.println("Name           : " + name);
        System.out.println("IC/Passport No : " + icOrPassport);
        System.out.printf("Current balance: RM%.2f\n", balance);
    }
}

// Tester class
public class W10L02 {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("Lee Shin Ying", "050101-14-1234", 500.00);
        acc.displayBalance();
        System.out.println();

        acc.deposit(250.50);
        acc.withdraw(100.00);
        acc.withdraw(1000.00);
        System.out.println();
        acc.displayBalance();
    }
}
