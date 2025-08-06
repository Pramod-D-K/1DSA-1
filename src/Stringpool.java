public class Stringpool {
    public static void main(String[] args) {

        String s1=  "Hello";
        String s2 = "Hello";
        System.out.println(s1==s2);
        String s3= "hello";
        System.out.println(s1==s3);
        String s4= "Hello";
        System.out.println(s1==s4);
        String s5 = new String("Hello");
        System.out.println(s1==s5);
        String s6=new String("Hello").intern();
        System.out.println(s1==s6);// addressing to s1 string pool instead of new string pool
        //because we used .intern();
        System.out.println(s5==s6);
         s1="Hi";
        System.out.println(s1==s2);
        System.out.println(s2==s4);
    }
}
