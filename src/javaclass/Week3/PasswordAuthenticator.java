package javaclass.Week3;
import java.util.Scanner;

public class PasswordAuthenticator {
    public static void main(String[] args) {
        final String CORRECT_PASSWORD = "admin123";  // You can change this to any password
        final int MAX_ATTEMPTS = 3;

        Scanner scanner = new Scanner(System.in);
        int attempts = 0;
        boolean accessGranted = false;

        while (attempts < MAX_ATTEMPTS) {
            System.out.print("Enter your password: ");
            String enteredPassword = scanner.nextLine();

            if (enteredPassword.equals(CORRECT_PASSWORD)) {
                System.out.println("Access Granted");
                accessGranted = true;
                break;
            } else {
                attempts++;
                System.out.println("Incorrect password. Attempts left: " + (MAX_ATTEMPTS - attempts));
            }
        }
        if (!accessGranted) {
            System.out.println("Account Locked");
        }
        scanner.close();
    }
}
