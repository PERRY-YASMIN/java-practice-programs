//Q1: Replace all spaces ' ' in a string with underscores '_'.

import java.util.Scanner;

public class replace_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String str = sc.nextLine();

        String replaced = str.replace(' ', '_');
        System.out.println("After replacement: " + replaced);
        
        sc.close();
    }
}
