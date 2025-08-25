package javaclass.Week4;

public class Arrayoccurences {
    public static void main(String[] args) {

        int[] num={1,2,3,2,4,2,5};
        int Target=2;
        int count=0;

        for (int value:num) {
            if (Target==value) {
                count++;
            }
        }
        System.out.println(count);
    }
}
