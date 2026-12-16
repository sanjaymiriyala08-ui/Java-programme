import java.util.*;
public class strings10 {
    public static void main(String arg[]){
        try(Scanner sc=new Scanner(System.in)){
            String name=sc.nextLine();
            String result="";

            for(int i=0;i<name.length();i++){
                if(name.charAt(i)=='e'){
                    result+='i';
                }else{
                    result+=name.charAt(i);
                }
            }
            System.out.print(result);
        }
    }
}
