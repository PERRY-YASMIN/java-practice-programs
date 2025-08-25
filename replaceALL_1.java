//Q1: Remove all digits from a string using regex.

import java.util.Scanner;

public class replaceALL_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string with digits: ");
        String str = sc.nextLine();

        String result = str.replaceAll("\\d", "");
        System.out.println("Without digits: " + result);
        
        sc.close();
    }
}
