import java.util.*;

public class conditional {
    public static void main(String arg[]){
        try(Scanner sc = new Scanner (System.in)){
            int a=sc.nextInt();

            if(a>=18){
                System.out.println("I am adult");

            }
            else{
                System.out.println("I am not an adult");
            }
        }
    }
}
