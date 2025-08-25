import java.util.Scanner;

public class Atmwithdrawl {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int balance = 5000;

        System.out.println("Welcome to the ATM Withdrawal System.");
        System.out.println("Your starting balance is: $" + balance);

        while (balance > 0) {
            System.out.print("\nEnter amount to withdraw: ");
            int withdrawAmount = scanner.nextInt();

            if (withdrawAmount <= 0) {
                System.out.println("Please enter an amount greater than 0.");
            } else if (withdrawAmount > balance) {
                System.out.println("Error: Insufficient balance. Your current balance is $" + balance);
            } else {
                balance -= withdrawAmount;
                System.out.println("Withdrawal successful. Remaining balance: $" + balance);
            }
        }

        System.out.println("\nYour balance is zero. No further withdrawals allowed.");
        scanner.close();
    }
}
