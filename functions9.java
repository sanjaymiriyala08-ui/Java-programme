import java.util.*;
public class functions9 {
    public static boolean elgibility(int age){
        if(age>=18){
            return true;
        }else{
            return false;
        }
    }
    public static void main(String arg[]){
        try(Scanner sc=new Scanner (System.in)){
            int age=sc.nextInt();
            if(age<0){
                System.out.print("Invalid input");
            }
            else if(elgibility(age)){
                System.out.print("The person is eligible");
            }else{
                System.out.print("The person is not eligible");
            }
        }
    }
}
