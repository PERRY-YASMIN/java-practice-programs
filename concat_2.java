//Q2: Concatenate list of strings into one sentence.

import java.util.Scanner;

public class concat_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of words: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        String result = "";
        for (int i = 0; i < n; i++) {
            System.out.print("Enter word " + (i + 1) + ": ");
            String word = sc.nextLine();
            result = result.concat(word).concat(" ");
        }

        System.out.println("Sentence: " + result.trim());
        sc.close();
    }
}
