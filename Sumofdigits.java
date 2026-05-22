package DSA_Java;
import java.util.*;
public class Sumofdigits {
    public static void main(String[] args) {
        int j = 20;
        int count = 1;
        int sum = 0;
        
        while(count <= j){
            sum = sum + count;
            count++;
        }
        System.out.println(sum);

    }
}
