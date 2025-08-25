//Q1: Split a sentence into words using space as delimiter and count the words.
import java.util.Scanner;

public class split_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        String[] words = sentence.split(" ");
        System.out.println("Total words: " + words.length);
    }
}