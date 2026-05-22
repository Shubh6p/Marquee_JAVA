package DSA_Java;
public class ShortCircuiting {
    public static void main(String[] args) {
        int a = 10;
        if(a < 10 && ++a > 10){
            System.out.println("Inside if block");
        }
        else{
            System.out.println("Inside else Block");
        }
    System.out.println(a);
    int b = 10;
    if(b > 5 | ++b > 20){
        System.out.println("Inside");
    }
    System.out.println(b);

    int c = 10;
    if(c > 20 & ++c < 20 && ++c > 13){
        System.out.println("Inside");
    }
    System.out.println(c);
    int d = 10;
    
    double e = 0.1 + 0.2;
    System.out.println(e == 0.3);
    System.out.println(e);

    System.out.print("System.out.print(Java)");
    }
}
