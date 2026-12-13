import java.util.*;
public class functions6 {
    public static int oddsum(int n){
        int sum=0;
        for(int i=0;i<=n;i++){
            if(i%2!=0){
                sum+=i;
            }
        }
        return sum;
    }
   public static void main(String arg[]){
    try(Scanner sc = new Scanner (System.in)){
        int n=sc.nextInt();
        System.out.print("the sum is : "+oddsum(n));
        
    }

   } 
}
