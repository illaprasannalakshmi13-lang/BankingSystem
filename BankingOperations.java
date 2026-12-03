
public class BankingOperations {

    // Search account by account number
    public static Account findAccount(
            Account[] accounts, int count, int accNo) {

        for (int i = 0; i < count; i++) {

            if (accounts[i].accountNumber == accNo) {
                return accounts[i];
            }
        }

        return null;
    }

    // Deposit money
    public static void deposit(
            Account[] accounts, int count,
            int accNo, double amount) {

        Account account = findAccount(accounts, count, accNo);

        if (account != null) {
            account.deposit(amount);
            account.checkBalance();
        } else {
            System.out.println("Account not found!");
        }
    }

    // Withdraw money
    public static void withdraw(
            Account[] accounts, int count,
            int accNo, double amount) {

        Account account = findAccount(accounts, count, accNo);

        if (account != null) {
            account.withdraw(amount);
            account.checkBalance();
        } else {
            System.out.println("Account not found!");
        }
    }

    // Display account details
    public static void display(
            Account[] accounts, int count, int accNo) {

        Account account = findAccount(accounts, count, accNo);

        if (account != null) {
            account.displayDetails();
        } else {
            System.out.println("Account not found!");
        }
    }
}
