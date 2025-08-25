//Q1: Normalize input to lowercase before comparison.
import java.util.Scanner;

public class lower_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter answer (yes/no): ");
        String input = sc.nextLine().toLowerCase();

        if (input.equals("yes")) {
            System.out.println("Affirmative.");
        } else {
            System.out.println("Negative.");
        }
    }
}