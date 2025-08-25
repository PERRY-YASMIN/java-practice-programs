// Counts the occurrence of a given character.
// Finds the highest occurred character in the array.

import java.util.Scanner;

public class exp_2_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("URK24CS1044 - SHAIK YASMIN");
        
        // Input size and characters
        System.out.print("Enter the size of the character array: ");
        int n = sc.nextInt();
        char[] arr = new char[n];

        System.out.println("Enter " + n + " characters:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.next().charAt(0);
        }

        // Count Occurrence of a Given Character
        System.out.print("Enter the character to search: ");
        char search = sc.next().charAt(0);
        int searchCount = 0;

        // Frequency array for ASCII characters
        int[] freq = new int[256]; // for all ASCII chars

        for (char c : arr) {
            freq[c]++; // build frequency
            if (c == search) {
                searchCount++;
            }
        }

        System.out.println("\nCharacter '" + search + "' occurred " + searchCount + " time(s).");

        //Find Highest Occurred Character
        char maxChar = arr[0];
        int maxCount = freq[maxChar];

        for (int i = 0; i < 256; i++) {
            if (freq[i] > maxCount) {
                maxCount = freq[i];
                maxChar = (char) i;
            }
        }

        System.out.println("The highest occurred character is '" + maxChar + "' with " + maxCount + " occurrence(s).");

        sc.close();
    }
}
