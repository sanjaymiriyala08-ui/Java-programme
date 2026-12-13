import java.util.*;
public class functions8 {
    public static double areaofcir(float r){
        double area=3.14*r*r;
        return area;
        
    }
    public static void main(String arg[]){
        try(Scanner sc=new Scanner(System.in)){
            float r=sc.nextFloat();
            System.out.print("the area is : "+areaofcir(r));
        }
    }
}
