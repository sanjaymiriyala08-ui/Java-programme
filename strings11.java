import java.util.*;
public class strings11 {
    public static void main(String arg[]){
        try(Scanner sc=new Scanner (System.in)){
            String email=sc.nextLine();
            int endindex=0;
            for(int i=0;i<email.length();i++){
                if(email.charAt(i)=='@'){
                    endindex=i;
                    break;
                }
            }
            String name=email.substring(0,endindex);
            System.out.print(name);
        }
    }
}
