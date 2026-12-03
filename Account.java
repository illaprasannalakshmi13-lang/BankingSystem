
public class Account {

    int accountNumber;
    String customerName;
    double balance;

    // Constructor
    Account(int accountNumber, String customerName,
            double balance) {

        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.balance = balance;
    }

    // Deposit Money
    void deposit(double amount) {

        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Money deposited successfully!");
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Withdraw Money
    void withdraw(double amount) {

        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful!");
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    // Check Balance
    void checkBalance() {

        System.out.println("Available Balance: Rs." + balance);
    }

    // Display Account Details
    void displayDetails() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Balance: Rs." + balance);
    }
}
