package javaclass.Week4;

public class arrayexample {
    public static void main(String[] args) {

        int[] newArr={5,12,3,19,8,2};
        int max=9;
        int min=5;

        for (int val:newArr) {
            if (val>max) {
                max=val;
            }
            if (val<min) {
                min=val;
            }
        }
        System.out.println("max=" +max);
        System.out.println("min=" + min);
    }
}
