import java.util.Scanner;

public class SubString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ans = "";
        int a[];
        String s = sc.nextLine();
        char []arr = s.replaceAll("[,.; ]","").toCharArray();
        for (int i=0;i<arr.length;i++){
            ans+=arr[i];
        }
        System.out.println(ans);
    }
}
