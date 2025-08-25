//Q2: Join student names with '\n' and display.

import java.util.Scanner;

public class join_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] names = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            names[i] = sc.nextLine();
        }

        String result = String.join(", ", names);
        System.out.print("Student List:" + result);
        
        sc.close();
    }
}
