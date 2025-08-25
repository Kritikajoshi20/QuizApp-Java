/*package javaclass.Week4;

import java.util.Scanner;

public class Employeesalarycalculator {
    static int monthlySalary = 15000;
    static int monthlyWorkingHr = 230;
    static int bonusHrRate=2000;

    public static void calculateSalary(int workedHr) {
        if (workedHr ==monthlyWorkingHr) {
            System.out.println("Salary=" + monthlySalary);
        } else if (workedHr>monthlyWorkingHr) {
            int extraHr = workedHr - monthlyWorkingHr;
            double bonusAmount=calculateBonus(extraHr);
            double finalSalary = bonusAmount +monthlySalary;
            System.out.println("salary=" + finalSalary);
        } else {
            int lessHr = monthlyWorkingHr - workedHr;
            double rate = monthlySalary / monthlyWorkingHr;
            double lessAmount = lessHr * rate;
            double finalSalary = monthlySalary - lessAmount;
            System.out.println("salary="+salary);
        }
    }
}
*/
