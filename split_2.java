//Q2: Parse semicolon-separated numbers ("12;35;7;100") into an integer array.
import java.util.Scanner;

public class split_2
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter semicolon-separated numbers: ");
        String input = sc.nextLine();

        String[] parts = input.split(";");
        int[] numbers = new int[parts.length];

        for (int i = 0; i < parts.length; i++) {
            numbers[i] = Integer.parseInt(parts[i]);
        }

        System.out.print("Parsed integers: ");
        for (int n : numbers) {
            System.out.print(n + " ");
        }
    }
}
