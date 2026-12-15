import java.util.*;
public class arrays4{
    public static void main(String arg[]){
        try(Scanner sc=new Scanner (System.in)){
            int size=sc.nextInt();
            int arr[]=new int[size];

            for(int i=0;i<size;i++){
                arr[i]=sc.nextInt();

            }
            int x=sc.nextInt();

            for(int i=0;i<size;i++){
                if(arr[i]==x){
                    System.out.print("the index is: "+i);
                    break;
                }
            }

        }
    }
}