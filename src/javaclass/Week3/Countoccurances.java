package javaclass.Week3;

public class Countoccurances {
    public static void main(String[] args) {
        // Input array and target value
        int[] array = {1, 2, 3, 2, 4, 2, 5};
        int target = 2;
        int count = countOccurrences(array, target);

        System.out.println("Count: " + count);
    }

    public static int countOccurrences(int[] array, int target) {
        int count = 0;
        for (int num : array) {
            if (num == target) {
                count++;
            }
        }
        return count;
    }
}
