package javaclass.Week6;

// Abstract class Vehicle
abstract class Vehicle {
    protected String model;
    protected int manufactureYear;

    public Vehicle(String model, int manufactureYear) {
        this.model = model;
        this.manufactureYear = manufactureYear;
    }

    // Abstract method to calculate rent
    public abstract double calculateRent(int days);

    public void displayInfo() {
        System.out.println("Model: " + model);
        System.out.println("Manufacture Year: " + manufactureYear);
    }
}

// Car class
class Car extends Vehicle {
    private static final double RENT_PER_DAY = 100;

    public Car(String model, int manufactureYear) {
        super(model, manufactureYear);
    }

    @Override
    public double calculateRent(int days) {
        return RENT_PER_DAY * days;
    }
}

// Bike class
class Bike extends Vehicle {
    private static final double RENT_PER_DAY = 20;

    public Bike(String model, int manufactureYear) {
        super(model, manufactureYear);
    }

    @Override
    public double calculateRent(int days) {
        return RENT_PER_DAY * days;
    }
}

// Truck class
class Truck extends Vehicle {
    private static final double RENT_PER_DAY = 500;

    public Truck(String model, int manufactureYear) {
        super(model, manufactureYear);
    }

    @Override
    public double calculateRent(int days) {
        return RENT_PER_DAY * days;
    }
}

// Main class
public class VehicleManagement {
    public static void main(String[] args) {
        Vehicle car = new Car("Toyota Corolla", 2020);
        Vehicle bike = new Bike("Yamaha R15", 2021);
        Vehicle truck = new Truck("Volvo FH16", 2019);

        car.displayInfo();
        System.out.println("Car Rent for 5 days: $" + car.calculateRent(5));
        System.out.println();

        bike.displayInfo();
        System.out.println("Bike Rent for 3 days: $" + bike.calculateRent(3));
        System.out.println();

        truck.displayInfo();
        System.out.println("Truck Rent for 2 days: $" + truck.calculateRent(2));
    }
}

