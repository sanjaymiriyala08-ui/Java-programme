import java.util.*;
public class functions12 {
    public static boolean countprime(int n){
        boolean isprime=true;
        for(int i=2;i<n;i++){
            if(n%i==0){
                 isprime=false;
                 break;
            }
        }
        return isprime;
    }
    public static void main(String arg[]){
        try(Scanner sc=new Scanner (System.in)){
            int n=sc.nextInt();
            int count=0;
           for(int i=2;i<n;i++){
            if(countprime(i)){
                count++;
            }
           }
            System.out.print("total prime numbers is : "+count);
        }
    }
}
