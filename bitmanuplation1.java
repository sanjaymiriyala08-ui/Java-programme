public class bitmanuplation1 {
    public static void main(String arg[]){
        int n=5;//0101
        int pos=1;
        int bitmask=1<<pos;
        int newnumber=bitmask|n;//setbit

        System.out.print(newnumber);
    }
}
