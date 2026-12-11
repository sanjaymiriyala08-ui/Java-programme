import java.util.*;
public class loops2 {
    public static void main(String arg[]){
        try(Scanner sc = new Scanner(System.in)){
            System.out.print("enter the value of n:");
            int n=sc.nextInt();
            int i=0;
            while(i<=n){
                System.out.print(i+" ");
                i++;
            }
        }
    }
}