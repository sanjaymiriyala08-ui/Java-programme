public class strings3 {
    public static void main(String arg[]){
        String name1="Sanjay";
        String name2="Sanjanjay";

        //s1==s2 returns 0 value
        //s1>s2 returns positive value
        //s1<s2 returns negative value

        if(name1.compareTo(name2)==0){
            System.out.print("they are equal");
        }else if (name1.compareTo(name2)<=0){
            System.out.print("name2 is greater");

        }else{
            System.out.println("name1 is greater");
        }
    }
}
