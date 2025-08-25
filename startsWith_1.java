//Q1: Check if file ends with .java or .txt.

import java.util.Scanner;

public class startsWith_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter filename: ");
        String filename = sc.nextLine();

        if (filename.endsWith(".java") || filename.endsWith(".txt")) {
            System.out.println("Valid file extension.");
        } else {
            System.out.println("Unsupported file type.");
        }
    }
}
