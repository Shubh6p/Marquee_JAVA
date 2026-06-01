package May27;
import java.util.*;
public class Array2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr = new int[n];

        for(int i = 0; i < n - 1; i++){
            arr[n] = sc.nextInt();
        }
        System.out.println(arr[n-1]);
    }
}
