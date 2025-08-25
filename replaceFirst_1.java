//Q1: Replace only the first digit in a string with '#'.

import java.util.Scanner;

public class replaceFirst_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string with digits: ");
        String str = sc.nextLine();

        String result = str.replaceFirst("\\d", "#");
        System.out.println("After replacement: " + result);
        
        sc.close();
    }
}
