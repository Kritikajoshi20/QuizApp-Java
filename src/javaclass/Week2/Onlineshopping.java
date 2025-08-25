package javaclass.Week2;

import java.util.Scanner;

public class Onlineshopping {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total purchase amount: $");
        double amount = sc.nextDouble();

        double discount = 0;

        if (amount > 500) {
            discount = 0.20; // 20% discount
        } else if (amount >= 200) {
            discount = 0.10; // 10% discount
        }

        double discountAmount = amount * discount;
        double finalAmount = amount - discountAmount;

        System.out.printf("\nOriginal amount: $%.2f", amount);
        System.out.printf("\nDiscount applied: %.0f%%", discount * 100);
        System.out.printf("\nDiscount amount: $%.2f", discountAmount);
        System.out.printf("\nFinal amount to pay: $%.2f", finalAmount);
    }
}



