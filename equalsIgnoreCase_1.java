//Q1: Create a method to check if the user's input matches a predefined keyword (case-insensitive).
import java.util.Scanner;

public class equalsIgnoreCase_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String keyword = "Welcome";

        System.out.print("Enter input: ");
        String input = sc.nextLine();

        if (input.equalsIgnoreCase(keyword))
            System.out.println("Keyword Matched!");
        else
            System.out.println("No Match.");
    }
}
