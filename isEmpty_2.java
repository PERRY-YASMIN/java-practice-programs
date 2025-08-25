//Q2: Keep asking until a non-empty string is entered.
import java.util.Scanner;

public class isEmpty_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input;

        do {
            System.out.print("Enter a non-empty string: ");
            input = sc.nextLine();
        } while (input.isEmpty());

        System.out.println("Hey, " + input);
    }
}
