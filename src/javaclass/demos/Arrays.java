package javaclass.demos;

public class Arrays {
    public static void main(String[] args) {
        int[] numbers = {10, 23, 45, 60};
        System.out.println(numbers[1]);

        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }

        for (int num : numbers) {
            System.out.println(num);
        }
        int[][] arr = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println(arr[1][0]);

        for (int[] values : arr) {
            for (int val : values) {
                System.out.print(val + " ");
            }
            System.out.println("");
        }
        //2D array
    }
}

