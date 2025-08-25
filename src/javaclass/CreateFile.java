package javaclass;

import java.io.File;
import java.io.IOException;

public class CreateFile {
    public static void main(String[] args) {
        File file=new File("nameList.txt");
        try{
            if (file.createNewFile()) {
                System.out.println("created file:"+file.getName());
            } else {
                System.out.println("file already exist");
            }
        }  catch (IOException e) {
            System.out.println("Exception:"+e);
        }
    }
}
