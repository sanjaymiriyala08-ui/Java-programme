import java.util.*;

public class calculator {
    public static void main(String arg[]){
        try(Scanner sc =new Scanner (System.in)){
            System.out.print("enter the first number:");
            int a=sc.nextInt();
            System.out.print("enter the second number:");
            int b=sc.nextInt();
            System.out.print("enter the operator:");
            char op=sc.next().charAt(0);

            switch(op){
                case '+':
                    System.out.println("addition is:"+(a+b));
                    break;
                case '-':
                    System.out.println("Subtraction is:"+(a-b));
                    break;
                case '*':
                    System.out.println("the multiplication is :"+(a*b));
                    break;
                case '/':
                    System.out.println("the division is:"+(a/b));
                    break;
                default:
                    System.out.println("invalid operator");

            }


        }
    }    
}
