package DSA_Java;
import java.util.*;

public class May12 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int lastdigit = (Math.abs(n))%10;
        System.out.print(lastdigit);
    }
}