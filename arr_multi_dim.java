import java.util.Scanner;
//Used for enterprise development.
public class arr_multi_dim {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int marks[][] = new int[3][5]; // [3 internals][5 subjects]
        int tot_marks[] = new int[3];  // total marks for each internal

        // Reading and summing marks
        for (int i = 0; i < marks.length; i++) {
            tot_marks[i] = 0;

            for (int j = 0; j < marks[i].length; j++) {
                System.out.print("Enter marks for Internal " + (i + 1) + ", Subject " + (j + 1) + ": ");
                marks[i][j] = sc.nextInt();
                tot_marks[i] += marks[i][j];
            }
        }

        System.out.println();
        for (int i = 0; i < 3; i++) { // for 3 internals (rows)
            for (int j = 0; j < 5; j++) { // for 5 subjects (columns)
                System.out.print(marks[i][j] + "\t");
            }
            System.out.println();
        }
        
        // Display total marks for each internal
        System.out.println("\nTotal marks per internal:");
        for (int i = 0; i < tot_marks.length; i++) {
            System.out.println("Internal " + (i + 1) + ": " + tot_marks[i]);
        }

        

        sc.close();
    }
}
