package javaclass.Week2;

import java.util.Scanner;

public class StudentsGrade {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter your received score:");

        int grade=sc.nextInt();

        if (grade>=90){
            System.out.println("You have secured A");
        } else if (grade>=80){
            System.out.println("You have secured B");
        } else if (grade>=70){
            System.out.println("You have secured C");
        } else if (grade>=60){
            System.out.println("You have secured D");
        }else {
            System.out.println("You have secured F");
        }
    }
}
