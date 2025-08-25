package javaclass.demos;

public class SwitchDemo {
    public static void main(String[] args) {
        String day="sunday";
        switch(day) {
            case "sunday","monday":
                System.out.println("6 AM");
                break;
            case "tuesday":
                System.out.println("8AM");
            default:
                System.out.println("8 AM");

        }
    }
}
