package javaclass.Week2;
import java.util.Scanner;
public class userlogin {
    public static void main(String[] args) {
        String correctUsername = "admin";
        String correctPassword = "password123";
        Scanner sc = new Scanner(System.in);
        int attempts = 3;
        System.out.println("Login System (3 attempts)");
        while (attempts > 0) {
            System.out.print("Username: ");
            String username = sc.nextLine();
            System.out.print("Password: ");
            String password = sc.nextLine();
            if (username.equals(correctUsername)) {
                if (password.equals(correctPassword)) {
                    System.out.println("Login successful!");
                    sc.close();
                    return;
                } else {
                    System.out.println("Incorrect password!");
                }
            } else {
                System.out.println("Username not found!");
            }
            attempts--;
        }
        System.out.println("Too many failed attempts. Access denied.");
        sc.close();
    }
}
