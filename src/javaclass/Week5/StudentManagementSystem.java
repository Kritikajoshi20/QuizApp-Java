package javaclass.Week5;

public class StudentManagementSystem {

    static class Student {
        // Attributes
        String name;
        int rollNumber;
        String grade;
        double marks;

        // Constructor
        Student(String name, int rollNumber, String grade, double marks) {
            this.name = name;
            this.rollNumber = rollNumber;
            this.grade = grade;
            this.marks = marks;
        }

        void displayDetails() {
            System.out.println("----- Student Details -----");
            System.out.println("Name       : " + name);
            System.out.println("Roll No.   : " + rollNumber);
            System.out.println("Grade      : " + grade);
            System.out.println("Marks      : " + marks + "%");
            System.out.println("----------------------------");
        }
    }

    // Main method
    public static void main(String[] args) {
        // Creating Student objects
        Student s1 = new Student("Kusum pant", 10, "A", 92.5);
        Student s2 = new Student("Avi jha", 12, "B+", 85.0);
        Student s3 = new Student("Muna Joshi", 15, "A-", 88.7);

        // Displaying student details
        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();
    }
}
