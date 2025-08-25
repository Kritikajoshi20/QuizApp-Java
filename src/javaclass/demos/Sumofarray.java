package javaclass.demos;

public class Sumofarray {
    public static void main(String[] args) {
        int[] Array={10, 20, 30, 40, 50};

        int sum=0;
        for (int value:Array) {
            sum=sum+value;

        }
        System.out.println("sum" +": " + sum);
    }
}
