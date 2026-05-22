package DSA_Java;
import java.util.*;
public class May16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int j = sc.nextInt();

        for(int i = 1; i <= j; i++){
            if(i * i == j){
                System.out.println(i);
                break; 
            }
        }
    }
}
