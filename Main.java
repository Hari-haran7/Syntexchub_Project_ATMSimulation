import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account account = new Account("Harihara", 1234, 5000);
        ATM atm = new ATM(account);

        int attempts = 3;
        boolean loginSuccess = false;

        while (attempts > 0) {
            System.out.print("Enter ATM PIN: ");
            int enteredPin = sc.nextInt();

            if (atm.verifyPin(enteredPin)) {
                System.out.println("Login Successful!");
                loginSuccess = true;
                break;
            } else {
                attempts--;
                if (attempts > 0) {
                    System.out.println("Wrong PIN! Attempts left: " + attempts);
                }
            }
        }

        if (!loginSuccess) {
            System.out.println("Card Blocked!");
        } else {
            atm.start();
        }

        sc.close();
    }
}