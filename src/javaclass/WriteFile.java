package javaclass;

import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {
    public static void main(String[] args) {

        try{
            FileWriter fw=new FileWriter("nameList.txt");
            fw.write("hello java \n");
            fw.write("hello java \n");
            fw.write("hello java \n");
            fw.write("hello java \n");
            fw.close();
        } catch (IOException e) {
            System.out.println("Exeption:"+e);
        }
    }
}
