public class intIntoStringVice {
    public static void main(String[] args) {

        int n=10;
        String s="10";

        int a = Integer.parseInt(s);
        int b =Integer.valueOf(s);

        String c = Integer.toString(n);
        String d = String .valueOf(n);
    }
}
