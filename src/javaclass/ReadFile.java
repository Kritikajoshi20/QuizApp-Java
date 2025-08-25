package javaclass;

import java.io.File;
import java.sql.SQLOutput;
import java.util.Scanner;

public class ReadFile {
    public static void main(String[] args) {
        File file=new File("nameList.txt");

        try {
            Scanner sc=new Scanner(file);
            while (sc.hasNextLine()) {
                String value =sc.nextLine();
                System.out.println(value);
            }

        } catch (Exception e) {
            System.out.println("Exception:"+e);
        }
    }
}
