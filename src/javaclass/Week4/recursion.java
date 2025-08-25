package javaclass.Week4;

public class recursion {

    // Recursive method to calculate factorial
    public static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;  // Base case
        } else {
            return n * factorial(n - 1);  // Recursive call
        }
    }

    public static void main(String[] args) {
        int number = 5;
        int result = factorial(number);  // 5! = 5*4*3*2*1 = 120
        System.out.println("Factorial of " + number + " is " + result);  // Output: 120
    }
}
