// Base Class
class BankAccount {
    // Encapsulation (private variables)
    private String accountNumber;
    private double balance;

    // Constructor 1
    public BankAccount(String accountNumber) {
        this.accountNumber = accountNumber;
        this.balance = 0;
    }

    // Constructor 2 (Overloaded)
    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Deposit Method
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    // Withdraw Method (will be overridden)
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    // Getter Method
    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}

// SavingsAccount Class (Inheritance)
class SavingsAccount extends BankAccount {

    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    // Polymorphism (Method Overriding)
    @Override
    public void withdraw(double amount) {
        if (amount <= getBalance()) {
            super.withdraw(amount);
            System.out.println("Withdrawal from Savings Account successful.");
        } else {
            System.out.println("Cannot withdraw. Not enough balance in Savings Account.");
        }
    }
}

// CurrentAccount Class (Inheritance)
class CurrentAccount extends BankAccount {

    private double overdraftLimit = 1000;

    public CurrentAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    // Polymorphism (Method Overriding)
    @Override
    public void withdraw(double amount) {
        if (amount <= getBalance() + overdraftLimit) {
            double newBalance = getBalance() - amount;
            System.out.println("Withdrawn from Current Account: " + amount);
        } else {
            System.out.println("Overdraft limit exceeded!");
        }
    }
}

// Main Class
public class Bank {
    public static void main(String[] args) {

        // Constructor Overloading
        BankAccount acc1 = new BankAccount("BA101");
        BankAccount acc2 = new BankAccount("BA102", 5000);

        acc1.deposit(2000);
        acc1.withdraw(500);
        System.out.println("Balance: " + acc1.getBalance());

        System.out.println("------------------");

        // Savings Account
        SavingsAccount sa = new SavingsAccount("SA101", 3000);
        sa.withdraw(1000);
        System.out.println("Savings Balance: " + sa.getBalance());

        System.out.println("------------------");

        // Current Account
        CurrentAccount ca = new CurrentAccount("CA101", 2000);
        ca.withdraw(2500);  // Uses overdraft
        System.out.println("Current Balance: " + ca.getBalance());
    }
}
