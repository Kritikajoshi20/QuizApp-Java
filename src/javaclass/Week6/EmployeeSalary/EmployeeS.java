package javaclass.Week6.EmployeeSalary;

class Employee{
    private String name;
    private int salary;

    public Employee(String name, int salary) {
        this.name=name;
        this.salary=salary;
    }
    public int calculatesalary() {
        return salary;

    }
}
class Manager extends Employee{
    private int bonus;
    Manager(String name,int salary, int bonus) {
        super(name, salary);
        this.bonus=bonus;
    }
    public int calculatesalary() {
        return super.calculatesalary() +bonus;
    }
}
class Developer extends Employee {
    private int noOfProject;

    public Developer(String name, int salary, int noOfProject) {
        super(name, salary);
        this.noOfProject = noOfProject;
    }

    public int calculatesalary() {
        return super.calculatesalary() + (noOfProject * 500);
    }
}
public class EmployeeS {
    public static void main(String[] args) {
        Employee manager=new Manager("Bob", 50000, 50000);
        System.out.println("manager salary=" + manager.calculatesalary());

        Developer developer=new Developer("amar", 70000, 5);
        System.out.println("developer salary="+developer.calculatesalary());
    }
}