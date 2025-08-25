package javaclass.Week2;

import java.util.Scanner;

public class Findperimeter {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter length of a rectangle in cm");
        double length=sc.nextDouble();

        System.out.println("Enter width of a rectangle in cm");
        double width=sc.nextDouble();

        double perimeter = 2*(length + width);
        System.out.printf("The perimeter of a rectangle is %.2f", perimeter);
    }
}
