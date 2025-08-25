//Q2: Trim CSV values before processing.

import java.util.Scanner;

public class trim_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter comma-separated values: ");
        String input = sc.nextLine();

        String[] values = input.split(",");
        System.out.println("Trimmed values:");
        for (String val : values) {
            System.out.println(val.trim());
        }
    }
}
