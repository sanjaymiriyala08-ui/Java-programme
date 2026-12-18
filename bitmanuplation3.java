public class bitmanuplation3 {
    public static void main(String arg[]){
        int n=5;
        int pos=1;
        int bitmask=1<<pos;

        int newnumber=bitmask|n;
        System.out.print(newnumber);
    }
}
