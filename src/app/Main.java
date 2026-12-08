package app;
import model.*;

public class Main {
    
    public static void main(String[] args) {
        //System.out.println("Quiz App setup works!");

        McqQuestion mcq = new McqQuestion("Which keyword is used for inheritance in Java?", Difficulty.EASY,1, new String[]{"inherits","implements","extends","super"},2 );
        System.out.println(mcq);


    }
}