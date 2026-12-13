import java.util.*;

public class functions4 {
    public static int factorial(int n){
        int fact=1;
        if(n<0){
            System.out.println("invalid input");
            return -1;
        }else{
        for(int i=1;i<=n;i++){
            fact=fact*i;
        }
        return fact;
    }
}
    public static void main(String arg[]){
        try(Scanner sc= new Scanner (System.in)){   
        int n=sc.nextInt();
        int result=factorial(n);
        System.out.print("the factorial is : "+result); 
    }
}
}