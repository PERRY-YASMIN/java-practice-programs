//Q1: Copy first 5 characters of a string into a char array and print it.
import java.util.Scanner;

public class getChars_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string (at least 5 characters): ");
        String str = sc.nextLine();

        if (str.length() < 5) {
            System.out.println("Input too short.");
            return;
        }

        char[] chars = new char[5];
        str.getChars(0, 5, chars, 0);

        System.out.print("First 5 characters: ");
        for (char c : chars) {
            System.out.print(c + " ");
        }
    }
}
