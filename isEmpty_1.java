//Q1: Validate input field – reject if empty.
import java.util.Scanner;

public class isEmpty_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        String input = sc.nextLine();

        if (input.isEmpty()) {
            System.out.println("Input rejected – field is empty.");
        } else {
            System.out.println("Hello, " + input);
        }
    }
}
