import java.util.Scanner;

public class pyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Get number of blocks
        System.out.print("Enter the number of blocks: ");
        int blocks = sc.nextInt();

        int currentRow = 1;
        int rowsFormed = 0;

        // Step 2: Use while loop to subtract 1, then 2, then 3, ...
        while (blocks >= currentRow) {
            blocks -= currentRow;
            rowsFormed++;
            currentRow++;
        }

        // Step 3: Output results
        System.out.println("Number of complete rows formed: " + rowsFormed);
        System.out.println("Unused blocks left: " + blocks);

        // Step 4: Print pyramid
        System.out.println("\nPyramid formed:");
        for (int i = 1; i <= rowsFormed; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Optional: Print remaining blocks
        if (blocks > 0) {
            System.out.println("\nUnused blocks:");
            for (int i = 1; i <= blocks; i++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        sc.close();
    }
}
