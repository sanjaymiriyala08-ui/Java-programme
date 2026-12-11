import java.util.*;

public class question3 {
    public static void main(String arg[]){
        try(Scanner sc = new Scanner (System.in)){
            System.out.print("enter the value of n:");
            int n=sc.nextInt();
            System.out.println("the multiplication table of "+n+" is : ");

            for(int i=1;i<=10;i++){
                System.out.println(n*i);

            }

        }
    }
}
