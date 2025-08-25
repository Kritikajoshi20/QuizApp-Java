package javaclass.Week2;

import java.util.Scanner;

public class Simpleinterset {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter principle amount:");
        double principleAmount = sc.nextDouble();

        System.out.println("Enter time:");
        double timeYears = sc.nextDouble();

        System.out.println("Enter interest rate R%:");
        double interestRate = sc.nextDouble();

        double simpleInterest = (principleAmount * timeYears * interestRate) / 100;

        System.out.printf("Simple Interest = %.2f", simpleInterest);
    }
}
