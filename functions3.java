import java.util.*;

public class functions3 {
    public static int product(int a,int b){
        int prod=a*b;
        return prod;

    }
    public static void main(String arg[]){
        try(Scanner sc=new Scanner(System.in)){
            int a=sc.nextInt();
            int b=sc.nextInt();
            int total=product(a,b);
            System.out.print("the product is : "+total);

        }

    }
}