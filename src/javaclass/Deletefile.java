package javaclass;

import java.io.File;

public class Deletefile {
    public static void main(String[] args) {
        File file=new File("nameList.txt");
        if (file.delete()) {
            System.out.println("Deleted file:"+file.getName());
        } else {
            System.out.println("unable to delete file");
        }
    }
}
