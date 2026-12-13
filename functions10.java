import java.util.*;
public class functions10 {
    public static int infiniteloop(int n){
        while(n>0){
            System.out.println(n);
        }
        return n;
    }
    public static void main(String arg[]){
        try(Scanner sc=new Scanner(System.in)){
            int n=sc.nextInt();
            System.out.print(infiniteloop(n));  
        }
    }
}
