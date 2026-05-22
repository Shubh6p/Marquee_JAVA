package DSA_Java;
public class May15 {
    public static void main(String[] args) {
    int a = 5;
    --a;
    System.out.println(a);
    int b = a-- + ++a;
    System.out.println(b);

    int x = 5;
    System.out.println(x++ + ++x * x++);

    int y = 1;
    System.out.println(++y + y++ + --y + y--);

    int f = 6;
    if (f == 5)
    {
        System.out.println("Java");
    }

int g = 10;
int h = 9;
int i = 12;
System.out.println(g > h & g > i ? "G is Greater": (h > g && h > i) ? "H os Greater" : "I is Greater");

}
}
