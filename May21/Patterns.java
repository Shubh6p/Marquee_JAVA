package DSA_Java.May21;
public class Patterns {
    public static void main(String[] args) {
        Solution sol = new Patterns().new Solution();
        sol.printTriangle(5);
    }

    class Solution {
        void printTriangle(int n) {
            for(int i = 1; i <= n; i++){
                for(int j = 1; j <= i; j++){
                    System.out.print(i + " ");
                }
                System.out.println();
            }
        }
    }
}
