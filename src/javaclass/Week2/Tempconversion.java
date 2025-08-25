package javaclass.Week2;

import java.util.Scanner;

public class Tempconversion {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the temperature in Celsius");
        double celsiusTemp=sc.nextDouble();
        double fahrenheit=(celsiusTemp * 9/5) + 32;
        System.out.printf("Your temperature in Fahrenheit is %.2f", fahrenheit);
    }
}
