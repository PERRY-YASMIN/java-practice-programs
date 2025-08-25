//Q2: Extract substring into char array and replace a character.

import java.util.Scanner;

public class getChars_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int len = Math.min(5, str.length());
        char[] chars = new char[len];
        str.getChars(0, len, chars, 0);

        // Replace 'a' with '@'
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == 'a') {
                chars[i] = '@';
            }
        }

        System.out.println("Modified characters: " + new String(chars));
    }
}
