package javaclass.demos;

public class Recursion {
    //factorial calculation
    public static int factorial(int number) {
        if (number==1 || number==0) {
            return 1;
        } else {
            return number * factorial(number-1);
        }
    }

    //sum 5 = 5+4+3+2+1
    public static int sum(int number) {
        if (number==0) {
            return 0;
        } else {
            return number + sum(number-1); //5+4+3+2 + sum(2)
        }
    }

    public static void main(String[] args) {
        System.out.println(factorial(5));
        System.out.println(sum(3));
    }
}
