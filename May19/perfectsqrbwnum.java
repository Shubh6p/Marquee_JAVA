package DSA_Java.May19;
import java.util.*;

public class perfectsqrbwnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        int j = sc.nextInt();

        for(int i = 1; i * i <= j; i++){
            if(i*i >= k){
                System.out.println(i*i);
            }
        }
    }
}
