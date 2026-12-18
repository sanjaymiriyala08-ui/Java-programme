public class bitmanuplation {
    public static void main(String arg[]){
       int n=5;//0101
       int pos=3;
       int bitmask=1<<pos;

       if((bitmask&n)==0){
        System.out.print("the bit was zero");

       }else{
        System.out.print("the bit was not zero");
       }
    }
    
}
