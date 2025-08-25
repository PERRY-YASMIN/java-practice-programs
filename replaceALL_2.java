//Q2: Replace multiple spaces with a single space.

import java.util.Scanner;

public class replaceALL_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence with multiple spaces: ");
        String str = sc.nextLine();

        String cleaned = str.replaceAll("\\s+", " ");
        System.out.println("Cleaned sentence: " + cleaned);
        
        sc.close();
    }
}
