package javaclass.Week6;

enum Levels {
    LOW,
    MEDIUM,
    HIGH
}

public class MainRun {
    public static void main(String[] args) {

        Levels inputVal=Levels.LOW;
        switch(inputVal){

            case LOW -> System.out.println("Level low");
            case MEDIUM -> System.out.println("Level medium");
            case HIGH -> System.out.println("Level high");
        }
    }
}
