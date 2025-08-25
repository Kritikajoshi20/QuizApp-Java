package javaclass.Week6;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

class OuterClass1{
    int x=7;
    class InnerClass{
        int y=6;
    }
}
public class InnerClassExample {
    public static void main(String[] args) {
        OuterClass1 outerClass=new OuterClass1();
        OuterClass1.InnerClass innerClass=outerClass.new InnerClass();
        System.out.println("x="+outerClass.x);
        System.out.println("y="+innerClass.y);

        //Date
        LocalDate currentDate=LocalDate.now();
        System.out.println("current date="+currentDate);
        LocalDateTime dateTime=LocalDateTime.now();
        System.out.println("date time="+dateTime);

        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String newData=dateTime.format(formatter);
        System.out.println("new date="+newData);
    }
}
