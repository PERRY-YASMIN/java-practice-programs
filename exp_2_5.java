/*Create an array to store a given number by the user. Write a java program to find out
all the search array (another input array) and its positions. Finally prints out the all
search array elements with its positions.
 * 
 * Takes input for a main array from the user.
 * Takes input for a search array (numbers to search).
 * For each element in the search array, finds all positions it occurs in the main array.
 * Prints each search element along with all its positions (indexes).
 */



import java.util.Scanner;

public class exp_2_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("URK24CS1044 - SHAIK YASMIN");
        // Step 1: Input main array
        System.out.print("Enter size of main array: ");
        int n = sc.nextInt();
        int[] mainArray = new int[n];

        System.out.println("Enter " + n + " elements for the main array:");
        for (int i = 0; i < n; i++) {
            mainArray[i] = sc.nextInt();
        }

        // Step 2: Input search array
        System.out.print("Enter size of search array: ");
        int m = sc.nextInt();
        int[] searchArray = new int[m];

        System.out.println("Enter " + m + " elements to search:");
        for (int i = 0; i < m; i++) {
            searchArray[i] = sc.nextInt();
        }

        // Step 3: Find positions of each search element
        System.out.println("\nSearch Results:");
        for (int i = 0; i < m; i++) {
            int searchElement = searchArray[i];
            boolean found = false;
            System.out.print("Element " + searchElement + " found at positions: ");

            for (int j = 0; j < n; j++) {
                if (mainArray[j] == searchElement) {
                    System.out.print(j + " ");
                    found = true;
                }
            }

            if (!found) {
                System.out.print("Not found");
            }

            System.out.println(); // move to next line
        }

        sc.close();
    }
}
