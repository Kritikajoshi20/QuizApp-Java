package javaclass.Week2;

import java.util.Scanner;

public class Numberchecking {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");

        int inputVal=sc.nextInt();

        if (inputVal<0) {
            System.out.println("The given number is negative");
        } else if (inputVal>0) {
            System.out.println("The given number is positive)");
        } else {
            System.out.println("The given number is zero)");
        }
    }
}
