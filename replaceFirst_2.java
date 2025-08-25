//Q2: Replace the first occurrence of 'is' with 'was'.

import java.util.Scanner;

public class replaceFirst_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String str = sc.nextLine();

        String result = str.replaceFirst("is", "was");
        System.out.println("After replacement: " + result);
        
        sc.close();
    }
}
