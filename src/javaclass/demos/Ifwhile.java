package javaclass.demos;

public class Ifwhile {
    public static void main(String[] args) {
         int dice=1;

         while (dice<=6) {
             if (dice<6) {
                 System.out.println("NO Yatzy");
             } else {
                 System.out.println("Yatzy!");
             } dice=dice+1;
         }
    }
}
