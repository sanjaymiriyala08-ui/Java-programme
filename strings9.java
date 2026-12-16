import java.util.*;
public class strings9 {
    public static void main(String arg[]){
        try(Scanner sc=new Scanner(System.in)){
            String str=sc.nextLine();
            String fake=str.replace('e','i');
            System.out.print(fake);
        }
    }
}
