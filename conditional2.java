import java.util.*;

public class conditional2 {
    public static void main(String arg[]){
        try(Scanner sc = new Scanner (System.in)){
            System.out.print("enter the first number:");
            int a=sc.nextInt();
            System.out.print("enter the second number:");
            int b=sc.nextInt();

            if(a==b){
                System.out.println("equal");
            }else if(a>b){
                System.out.println("a is largest");

            }else{
                System.out.println("b is largest");
            }
        }
    }
}
