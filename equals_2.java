//Q2: Create a login system where both username and password must match exactly.
import java.util.Scanner;

public class equals_2 {
    public static void main(String[] args) {
        String correctUsername = "Admin";
        String correctPassword = "12345";

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if (username.equals(correctUsername) && password.equals(correctPassword))
            System.out.println("Login Successful!");
        else
            System.out.println("Invalid credentials.");
    }
}
