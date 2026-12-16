import java.util.*;
public class strings8 {
    public static void main(String arg[]){
        try(Scanner sc=new Scanner(System.in)){
            int size=sc.nextInt();
            String arr[]=new String[size];
            int totallen=0;
            for(int i=0;i<size;i++){
                arr[i]=sc.nextLine();
                totallen +=arr[i].length();

            }
            System.out.print("total length is : "+totallen);
        }
    }
}
