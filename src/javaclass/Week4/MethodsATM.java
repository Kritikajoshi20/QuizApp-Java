package javaclass.Week4;

import java.util.Scanner;

public class MethodsATM {
    static int balance = 5000;

    public static void withdrawAmount(double amount) {
        if (balance < amount) {
            System.out.println("insufficient balance");
        } else {
            balance -= amount;
            System.out.println("remaining balance=" + balance);
        }
    }

    public static void depositAmount(int amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
        } else {
            balance += amount;
            checkBalance();
        }
    }

    public static void checkBalance() {
        System.out.println("balance=" + balance);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter amount");
        int amount = sc.nextInt();
        withdrawAmount(amount);
    }
}
