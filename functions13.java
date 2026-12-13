import java.util.*;
public class functions13 {
    public static int powernum(int x,int n){
        return (int)Math.pow(x,n);
    }

    public static void main(String arg[]){
        try(Scanner sc=new Scanner(System.in)){
            int n=sc.nextInt();
            int x=sc.nextInt();
            System.out.print("the power is : "+powernum(x,n));

        }
    }
    
}
