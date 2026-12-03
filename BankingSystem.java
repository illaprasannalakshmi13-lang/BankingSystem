
import java.util.Scanner;

public class BankingSystem {

    static Account[] accounts = new Account[100];
    static int count = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Display Account Details");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    createAccount(sc);
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    int depositAcc = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    double depositAmount = sc.nextDouble();

                    BankingOperations.deposit(
                        accounts, count, depositAcc, depositAmount
                    );
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    int withdrawAcc = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    double withdrawAmount = sc.nextDouble();

                    BankingOperations.withdraw(
                        accounts, count, withdrawAcc, withdrawAmount
                    );
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    int balanceAcc = sc.nextInt();

                    Account account = BankingOperations.findAccount(
                        accounts, count, balanceAcc
                    );

                    if (account != null) {
                        account.checkBalance();
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    int displayAcc = sc.nextInt();

                    BankingOperations.display(
                        accounts, count, displayAcc
                    );
                    break;

                case 6:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void createAccount(Scanner sc) {

        if (count >= accounts.length) {
            System.out.println("Account limit reached!");
            return;
        }

        System.out.print("Enter Customer Name: ");
        String name = sc.next();

        int accountNumber = 1001 + count;

        accounts[count] = new Account(
            accountNumber, name, 0.0
        );

        count++;

        System.out.println("Account created successfully!");
        System.out.println("Account Number: " + accountNumber);
    }
}
