package javaclass.demos;

public class Variablescope {
    int age=23;  //instance variable
    static int rollno=34;

    public void printAge() {
        System.out.println(age);
        System.out.println(rollno);

        if (age<18) {
            String msg="Not eligible"; //block scope or local variable
            System.out.println(msg);
        }
    }
    public static void printInfo() {
        String name="hari"; //local variable
    }
    public static void main(String[] args) {
        //System.out.println(age);
        System.out.println(rollno);
    }
}
