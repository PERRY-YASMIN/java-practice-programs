/*Takes N numbers from the user into an array.
 * Copies them into:
 * One array sorted in ascending order.
 * Another array sorted in descending order.
*/
import java.util.Scanner;

public class exp_2_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("URK24CS1044 - SHAIK YASMIN");
        //Input number of elements
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] original = new int[n];

        //Input array elements
        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            original[i] = sc.nextInt();
        }

        //Copy original array to ascending and descending arrays
        int[] ascending = new int[n];
        int[] descending = new int[n];
        for (int i = 0; i < n; i++) {
            ascending[i] = original[i];
            descending[i] = original[i];
        }

        //Sort ascending array
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (ascending[i] > ascending[j]) {
                    int temp = ascending[i];
                    ascending[i] = ascending[j];
                    ascending[j] = temp;
                }
            }
        }

        //Sort descending array
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (descending[i] < descending[j]) {
                    int temp = descending[i];
                    descending[i] = descending[j];
                    descending[j] = temp;
                }
            }
        }

        //Print results
        System.out.print("\nOriginal Array: ");
        for (int i = 0; i < n; i++) {
            System.out.print(original[i] + " ");
        }

        System.out.print("\nAscending Order: ");
        for (int i = 0; i < n; i++) {
            System.out.print(ascending[i] + " ");
        }

        System.out.print("\nDescending Order: ");
        for (int i = 0; i < n; i++) {
            System.out.print(descending[i] + " ");
        }

        sc.close();
    }
}
