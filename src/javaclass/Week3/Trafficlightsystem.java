package javaclass.Week3;
import java.util.Scanner;

public class Trafficlightsystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter traffic light signal (red, yellow, green): ");
        String signal = scanner.nextLine().toLowerCase(); // Convert input to lowercase

        switch (signal) {
            case "red":
                System.out.println("Stop");
                break;

            case "yellow":
                System.out.println("Slow down");
                break;

            case "green":
                System.out.println("Go");
                break;

            default:
                System.out.println("Invalid signal");
        }
        scanner.close();
    }
}
