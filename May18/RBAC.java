package DSA_Java.May18;
import java.util.*;
public class RBAC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String role = sc.nextLine();

        switch (role) {
            case ("admin"):
                System.out.println("Full Access");
                break;
            case ("student"):
                System.out.println("Student Dashboard");
                break;
            case ("teacher"):
                System.out.println("Moderator Access");
                break;
            case ("guest"):
                System.out.println("View Only");
                break;
        
            default:
                System.out.println("Role not defined");
                break;
        }
    }
}
