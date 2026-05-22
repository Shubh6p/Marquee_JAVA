package DSA_Java.May18;
import java.util.*;
public class Palindrome {
    public static void main(String[] args) {
        
    
    Scanner sc = new Scanner(System.in);
    int num = sc.nextInt();
    int rev = 0;
    int newnum = num;
    while(num > 0){
        rev = rev * 10 + (num % 10);
        num = num / 10;

    }
    if(rev == newnum){
        System.out.println("Palindrome");
    }
    else{
        System.out.println("Not Palindrome");
    }
}
}