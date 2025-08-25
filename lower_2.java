//Q2: Count uppercase letters in original string.
import java.util.Scanner;

public class lower_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int count = 0;
        for (char c : str.toCharArray()) {
            if (Character.isUpperCase(c)) {
                count++;
            }
        }

        System.out.println("Uppercase letters: " + count);
    }
}