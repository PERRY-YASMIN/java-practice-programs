//Q2: Check if a pattern occurs in text after index 5.

import java.util.Scanner;

public class indexOf_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        System.out.print("Enter pattern: ");
        String pattern = sc.nextLine();

        int index = text.indexOf(pattern, 6); // starts after index 5
        if (index != -1) {
            System.out.println("Pattern found at index: " + index);
        } else {
            System.out.println("Pattern not found after index 5.");
        }
        sc.close();
    }
}
