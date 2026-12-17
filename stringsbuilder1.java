public class stringsbuilder1 {
    public static void main(String arg[]){
        StringBuilder sb = new StringBuilder("Tony");

        System.out.println(sb);

        System.out.println(sb.charAt(0));

        sb.insert(2,'n');
        System.out.println(sb);

        sb.delete(2,4);
        System.out.println(sb);

        sb.append("e");
        sb.append("h");

        System.out.println(sb);
        System.out.print(sb.length());
    }
}
