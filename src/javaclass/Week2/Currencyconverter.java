package javaclass.Week2;

import java.util.Scanner;

public class Currencyconverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter USD amount you want to convert in INR");
        int dollarVal = sc.nextInt();

        int conversionRate = 83; // 1 USD = 83 INR
        int inrAmount = dollarVal * conversionRate;

        System.out.println(dollarVal + " USD is equal to " + inrAmount + " INR");
    }
}
