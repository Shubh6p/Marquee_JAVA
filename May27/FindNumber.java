package May27;
import java.util.*;
public class FindNumber {
    public static boolean number(int[] arr, int x) {
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == x){
                return true;
            }
        }
        return false;
    }

    public static int index(int[] arr, int x) {
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == x){
                return i;
            }
        }
        return -1;
    }
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    
    int [] arr = new int[n];

    for(int i = 0; i < arr.length; i++){
        arr[i] = sc.nextInt();
    }

    int x = sc.nextInt();


}
}