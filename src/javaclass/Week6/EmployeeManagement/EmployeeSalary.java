package javaclass.Week6.EmployeeManagement;

abstract class Employee{
    private String name;
    private int salary;

    public Employee(int salary, String name) {
        this.salary = salary;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
    public abstract void calculateSalary();
    public abstract void displayDetail();
}

class FullTimeEmployee extends Employee {
    public FullTimeEmployee(String name, int salary) {
        super(salary, name);
    }

    @Override
    public void calculateSalary() {
        System.out.println("salary=" + getSalary());
    }

    @Override
    public void displayDetail() {
        System.out.println("name=" + getName());
        System.out.println("salary=" + getSalary());
    }
}
    class PartTimeEmployee extends Employee{
        public PartTimeEmployee(String name, int salary) {
            super(salary, name);
        }

        @Override
        public void calculateSalary() {
            System.out.println("salary="+getSalary());
        }

        @Override
        public void displayDetail() {
            System.out.println("name="+getName());
            System.out.println("salary="+getSalary());
        }
    }

public class EmployeeSalary {
    public static void main(String[] args) {
        FullTimeEmployee fullTimeEmployee=new FullTimeEmployee("amar", 50000);
        fullTimeEmployee.calculateSalary();
        fullTimeEmployee.displayDetail();

        PartTimeEmployee partTimeEmployee=new PartTimeEmployee("ram", 80000);
        partTimeEmployee.calculateSalary();
        partTimeEmployee.displayDetail();

    }
}
