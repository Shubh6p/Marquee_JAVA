package DSA_Java.May19;
import java.util.*;
public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int first = 0;
        int second = 1;
        for(int i = 1; i <= a; i++){
            System.out.println(first + " ");
            int sum = first + second;
            first = second;
            second = sum;
        }
    }
}
