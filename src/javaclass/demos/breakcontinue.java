package javaclass.demos;

public class breakcontinue {
    public static void main(String[] args) {
        String[] fruits={"banana","apple","mango"};

        for (String val:fruits) {
            if (val.equals("apple")) {
                break;
            }
            System.out.println(val);
        }
    }
}
