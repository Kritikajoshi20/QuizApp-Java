package javaclass.Week7.grocery;

import java.util.ArrayList;
import java.util.Scanner;

public class Grocerylist {
    ArrayList<String> groceryItems=new ArrayList<>();

    public void showOptions() {
        System.out.println("\n=== Grocery App: choose an option ===/n");
        System.out.println("1. Add item");
        System.out.println("2. Remove item");
        System.out.println("3: List all items");
        System.out.println("4: Exit");
    }

    public void addItem(Scanner sc){
        System.out.println("Enter an item:");
        String item=sc.nextLine();
        groceryItems.add(item);
        System.out.println("added items="+item);
    }

    public void removeItem(Scanner sc) {
        System.out.println("Enter an item");
        String item=sc.nextLine();

        if (groceryItems.contains(item)) {
            groceryItems.remove(item);
            System.out.println("removed item="+item);
        } else {
            System.out.println("Items doesn't exist");
        }

    }

    public void displayAll() {
        if (groceryItems.isEmpty()) {
            System.out.println("Empty");
        } else {
            for (String item : groceryItems) {
                System.out.println("item="+item);
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        Grocerylist groceryList=new Grocerylist();
        int choice = 0;

        while (choice !=4) {
            groceryList.showOptions();
            choice=scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> groceryList.addItem(scanner);
                case 2 -> groceryList.removeItem(scanner);
                case 3 -> groceryList.displayAll();
                case 4 -> System.out.println("Exiting......");
                default -> System.out.println("valid options.");
            }
        }

    }
}
