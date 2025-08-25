//Q2: For a CSV-style string, find the index of the last comma.

import java.util.Scanner;

public class lastIndexOf_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a CSV string: ");
        String csv = sc.nextLine();

        int index = csv.lastIndexOf(',');
        System.out.println("Last comma is at index: " + index);
        sc.close();
    }
}