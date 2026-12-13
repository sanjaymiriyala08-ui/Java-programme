import java.util.*;

public class functions1 {
    public static void printMyName(String name){
        System.out.println("My name is: " + name);
        return;
    }
    public static void main(String arg[]){
        try(Scanner sc= new Scanner(System.in)){
            System.out.print("enter your name:");
            String name =sc.nextLine();
            printMyName(name);// we called the function here
            

        }
    }


}

