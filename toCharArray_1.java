//Q1: Count the number of vowels in a string.

import java.util.Scanner;

public class toCharArray_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine().toLowerCase();

        char[] arr = str.toCharArray();
        int count = 0;
        for (char c : arr) {
            if ("aeiou".indexOf(c) != -1) {
                count++;
            }
        }

        System.out.println("Number of vowels: " + count);
    }
}
