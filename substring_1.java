//Q1: Return second half of even-length string.

import java.util.Scanner;

public class substring_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string with even length: ");
        String str = sc.nextLine();

        if (str.length() % 2 == 0) {
            String secondHalf = str.substring(str.length() / 2);
            System.out.println("Second half: " + secondHalf);
        } else {
            System.out.println("String length is not even.");
        }
        sc.close();
    }
}
