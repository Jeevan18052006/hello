package String;

public class Demo1 {
    public static void main(String[] args) {
        String s1 = "js";
        String s2 = "js";
        String s3 = new String("js");
        System.out.println(s1 == s2);
        System.out.println(s1 == s3);
    }
}
