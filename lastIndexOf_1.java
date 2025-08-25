//Q1: Find the last occurrence of the letter 'a'.

import java.util.Scanner;

public class lastIndexOf_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int index = str.lastIndexOf('a');
        System.out.println("Last occurrence of 'a' is at index: " + index);
        sc.close();
    }
}
