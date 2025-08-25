//1.Count how many times a given character (e.g., 'x') appears in the string.

import java.util.Scanner;

public class charAt_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        System.out.print("Enter the character to count: ");
        char ch = sc.next().charAt(0);

        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ch) {
                count++;
            }
        }

        System.out.println("Character '" + ch + "' appears " + count + " times.");
        sc.close();
    }
}
