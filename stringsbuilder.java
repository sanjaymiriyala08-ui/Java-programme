public class stringsbuilder {
    public static void main(String arg[]){
        StringBuilder sb = new StringBuilder("Tony");

        System.out.println(sb);

        System.out.println(sb.charAt(0));

        sb.setCharAt(0,'p');
        System.out.println(sb);
    }
}
