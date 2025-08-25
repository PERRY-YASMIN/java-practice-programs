//Q2: Verify if email contains @ and ..
import java.util.Scanner;

public class conatains_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter email: ");
        String email = sc.nextLine();

        if (email.contains("@") && email.contains(".")) {
            System.out.println("Valid email format.");
        } else {
            System.out.println("Invalid email format.");
        }
    }
}
