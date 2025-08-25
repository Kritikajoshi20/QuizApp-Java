package javaclass.demos;

public class StringExample {
    public static void main(String[] args) {
        String s1="hello";
        String S2=new String( "hello");
        System.out.println(s1.length());
        System.out.println(s1.toLowerCase());
        System.out.println(s1.toUpperCase());
        System.out.println(s1.charAt(4));

        String fName="John";
        String lname="thapa";
        System.out.println(fName + " "+lname);


        String text="this is java class";
        System.out.println(text.substring(7));
        System.out.println(text.substring(7,12));
        System.out.println(text.substring(13));


        //compare
        //System.out.println(s1==s3);
        //System.out.println(s1==s2);
        //System.out.println(s1.equals(s2));  //for string comparison
        //System.out.println(s1.equalsIgnoreCase(s3));

    }
}
