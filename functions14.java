import java.util.*;
public class functions14 {
    public static int gcd(int a,int b){
        int gcdd=1;
        int start=Math.min(a,b);
        for(int i=start;i>=1;i--){
            if(a%i==0 && b%i==0){
                 gcdd=i;
                 break;
            }
        }
        return gcdd;    
    }
    public static void main(String arg[]){
        try(Scanner sc=new Scanner(System.in)){
            int a=sc.nextInt();
            int b=sc.nextInt();
            System.out.print("the greatest common divisor is :"+gcd(a,b));
        }
    }
}
