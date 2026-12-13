import java.util.*;
public class functions7 {
    public static int maxofnum(int a,int b){
        if(a>b){
            return a;
        }else{
            return b;
        }
    }
    public static void main(String arg[]){
        try(Scanner sc=new Scanner(System.in)){
            int a=sc.nextInt();
            int b=sc.nextInt();
            System.out.print("the greatest number is : "+maxofnum(a,b));
        }
    }
}
