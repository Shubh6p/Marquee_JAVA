package DSA_Java.May19;
import java.util.*;
public class squareofnumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        while(n > 0){
            sum += (int)Math.pow(n%10, 2);
            n /= 10;
        }
        System.out.println(sum);
    }
}
