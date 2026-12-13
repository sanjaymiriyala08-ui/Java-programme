import java.util.*;

public class functions5 {
    public static int average(int a,int b,int c){
        int ave=(a+b+c)/3;
        return ave;
    }
    public static void main(String arg[]){
        try(Scanner sc=new Scanner (System.in)){
            int a=sc.nextInt();
            int b=sc.nextInt();
            int c=sc.nextInt();

            int result=average(a,b,c);
            System.out.print("the average of three numbers is : "+result);

        }
    }
}
