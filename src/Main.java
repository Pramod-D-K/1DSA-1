import java.util.*;
public class Main {
    public static void fun(int n) {

        for (int i=0;i<n;i++){
            int sj=i+1;

            for (int j=0;j<sj;j++){
                System.out.print(" * ");
            }
            int sk = n-i-1;
            for (int k=0;k<sk;k++){
                System.out.print(" - ");
            }

            System.out.println();
        }



    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //String s = sc.nextLine();
        int n=sc.nextInt();
        fun(n);

    }
}
