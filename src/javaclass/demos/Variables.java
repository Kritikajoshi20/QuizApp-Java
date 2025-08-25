package javaclass.demos;

public class Variables {
    public static void main(String[] args) {
        int number = 45;
        byte b = 12;
        float f = 20.3f;
        long l = 2345678987654L;
        char c = 'd';
        String s = "name";
        boolean bool = true;

        //type casting
        int price = 100;
        double vat = 13.5;
        int result = (int) (price + vat); //explicit typecasting
        System.out.println(result);

        byte b1 = 120;
        byte b3 = 120;
        int res = b1 + b3; //implicit typecasting
        System.out.println(res);
    }

}