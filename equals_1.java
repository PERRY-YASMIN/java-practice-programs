//Q1: Check if a username entered by a user exactly matches 'Admin'.
import java.util.Scanner;

public class equals_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter username: ");
        String username = sc.nextLine();

        if (username.equals("Admin"))
            System.out.println("Access Granted.");
        else
            System.out.println("Access Denied.");
    }
}
