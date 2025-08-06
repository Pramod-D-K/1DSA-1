import java.util.Arrays;

public class subarray {
    public static void main(String[] args) {

        int arr[] = {1,2,3,4,5,6};



               int ans[]= Arrays.copyOfRange(arr,0,3);

        System.out.println(Arrays.toString(ans));
    }
}
