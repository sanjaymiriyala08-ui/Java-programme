import java.util.*;
public class functions11 {
    public static void count(int n,Scanner sc){
        int poscount=0;
        int negcount=0;
        int count=0;
        for(int i=0;i<=n;i++){
            int num=sc.nextInt();
            if(num>0){
                poscount++;
            }else if (num<0) {
                negcount++;
            }else{
                count++;
            }
        }
        System.out.println("the positive numbers is :"+poscount);
        System.out.println("the negative numbers is :"+negcount);
        System.out.println("the count of zeroes is :"+count);
        
    }
    public static void main(String arg[]){
        try(Scanner sc=new Scanner (System.in)){
            int n=sc.nextInt();
            count(n,sc);
        }
    }
}
