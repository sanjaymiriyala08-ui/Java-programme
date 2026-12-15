import java.util.Scanner;
public class arrays6 {
    public static void main(String arg[]){
        try(Scanner sc=new Scanner (System.in)){
            int size=sc.nextInt();
            int num[]=new int[size];
            for(int i=0;i<size;i++){
                num[i]=sc.nextInt();

            }
            int max=Integer.MIN_VALUE;
            int min=Integer.MAX_VALUE;
            for(int i=0;i<size;i++){
                if(num[i]<min){
                    min=num[i];
                }
                if(num[i]>max){
                    max=num[i];
                }
            }
            System.out.println("the max number is :"+max);
            System.out.println("The min number is : "+min);
        }
    }
}
