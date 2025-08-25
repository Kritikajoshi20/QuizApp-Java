package javaclass.Week3;

public class javaForloop {
    public static void main(String[] args) {
        for (int i=1; i<=10; i++) {
            System.out.println(i*5);
        }

        //
        String text="Java Program";
        String reverse="";
         for (int i =text.length() - 1; i>=0; i--) {
             reverse += text.charAt(i);
         }
        System.out.println("reverse=" + reverse );
    }
}
