import java.util.*;

public class functions2 {
    public static int sum(int a,int b){
        int sum=a+b;
        return sum;

    }
    public static void main(String arg[]){
        try(Scanner sc=new Scanner(System.in)){
            int a=sc.nextInt();
            int b=sc.nextInt();
            System.out.print("the sum is : "+sum(a,b));

        }

    }
}
