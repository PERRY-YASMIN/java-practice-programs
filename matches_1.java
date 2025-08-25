//Q1: Validate if a string is a 10-digit numeric string (e.g., '^[0-9]{10}$').
import java.util.Scanner;

public class matches_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 10-digit number: ");
        String number = sc.nextLine();

        if (number.matches("^[0-9]{10}$"))
            System.out.println("Valid number.");
        else
            System.out.println("Invalid number.");
    }
}

