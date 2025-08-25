package javaclass.Week6;

class User{
    private String name;
    private String email;

    public void validate(){
        System.out.println("User validation");
    }
}

class Admin extends User{
    @Override
    public void validate(){
        System.out.println("admin validation");
    }

    public void display() {
        System.out.println("detail");
    }
}

class SuperAdmin extends User{
    @Override
    public void validate() {
        System.out.println("superadmin validation");
    }

}

public class PolymorphismExample {

    //method overloading or compile time poly
    public int addition(int a, int b) {
        return a + b;
    }

    public int addition(int a, int b, int c) {
        return a + b + c;
    }

    public double addition(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
//        PolymorphismExample p = new PolymorphismExample();
//        p.addition(2, 3);
//        p.addition(2, 3, 4);
        Admin admin = new Admin();
        admin.validate();
        admin.display();
        //runtime
        User user1 = new Admin();
        user1.validate();
    }
}
