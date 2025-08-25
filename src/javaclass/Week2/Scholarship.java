package javaclass.Week2;

import java.util.Scanner;

public class Scholarship {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your GPA:");

        double GPA = sc.nextDouble();

        if (GPA >= 3.5) {
            System.out.println("Eligible for Full Scholarship");
        } else if (GPA >= 3.0 && GPA <= 3.49) {
            System.out.println("Eligible for partial Scholarship");
        } else {
            System.out.println("Not eligible for scholarship");
        }
    }
}