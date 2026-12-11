import java.util.*;

public class question2 {
    public static void main(String arg[]){
        try(Scanner sc = new Scanner (System.in)){
            int n=sc.nextInt();
            int sum=0;
            for(int i=0;i<=n;i++){
                sum+=i;
            }
            System.out.println("the sum is : "+sum);
        
        }
    }
}
