import java.util.*;

public class conditional1 {
    public static void main(String arg[]){
        try(Scanner sc = new Scanner (System.in)){
            int a=sc.nextInt();

            if(a%2==0){
                System.out.println("even number");
            }
            else{
                System.out.println("odd number");
            }
        }
    }


}
