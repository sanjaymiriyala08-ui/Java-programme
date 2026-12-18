public class bitmanuplation2 {
    public static void main(String arg[]){
        int n=5;
        int pos=2;
        int bitmask=1<<pos;
        int notbitmask=~(bitmask);


        int newnumber=notbitmask&n;
        System.out.print(newnumber);
    }
}
