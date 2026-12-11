import java.util.*;

public class conditional3 {
    public static void main(String arg[]){
        try(Scanner sc= new Scanner(System.in)){
            int button=sc.nextInt();

            switch(button){
                case 18:
                    System.out.println("hello");
                    break;
                case 25:
                    System.out.println("Namaste");
                    break;
                case 36:
                    System.out.println("Bhonjour");
                    break;
                default:
                    System.out.println("Invalid button");
                    
            }
        }
    }
}
