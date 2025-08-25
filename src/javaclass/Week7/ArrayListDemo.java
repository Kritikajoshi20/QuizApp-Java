package javaclass.Week7;

import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();    //<String> is generic
        ArrayList<Integer> numbers = new ArrayList<>();  //10 SIZED
        fruits.add("apple");
        fruits.add("banana");
        fruits.add(0,"fruits1");
        fruits.remove("apple");
        System.out.println(fruits);
        System.out.println(fruits.get(1));
        System.out.println(fruits.size());
        System.out.println(fruits.isEmpty());
        System.out.println(fruits.contains("apple"));

        for (int i=1;i<=10;i++) {
            numbers.add(i);
        }
        System.out.println(numbers);
    }
}
