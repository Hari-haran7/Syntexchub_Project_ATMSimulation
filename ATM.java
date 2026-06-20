import java.util.Scanner;

public class ATM {
    private Account account;

    public ATM(Account account) {
        this.account = account;
    }

    public boolean verifyPin(int enteredPin) {
        return account.getPin() == enteredPin;
    }

    public void start() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.printf("Current Balance: Rs. %.2f%n",
                        account.getBalance());

            } else if (choice == 2) {
                System.out.print("Enter amount to deposit: ");
                double amount = sc.nextDouble();
                account.deposit(amount);

            } else if (choice == 3) {
                System.out.print("Enter amount to withdraw: ");
                double amount = sc.nextDouble();
                account.withdraw(amount);

            } else if (choice == 4) {
                System.out.println("Thank You!");
                break;

            } else {
                System.out.println("Invalid Choice!");
            }
        }
    }
}