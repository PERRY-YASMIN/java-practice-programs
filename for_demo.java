/*
public class for_demo {
	public static void main(String[] args) {
		int x=5;
		for(int i=0; i<x; i++) {
			for(int k=x; k>=i;k--) {
				 System.out.print(" ");
			 }
			for(int j=0; j<=i;j++) {
				System.out.print((i+1)+" ");
			
			}System.out.println();
			
		}
	}
}*/
//HW
//   1
//  121
// 12321
//1234321

import java.util.Scanner;

public class for_demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // 1. Create a Scanner object for input
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt(); // 2. Take input from user
        
        for (int i = 1; i <= rows; i++) { // 3. Outer loop for each row

            for (int j = 1; j <= rows - i; j++) { // 4. Print spaces before numbers
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) { // 5. Print increasing numbers from 1 to i
                System.out.print(j);
            }

            for (int j = i - 1; j >= 1; j--) { // 6. Print decreasing numbers from i-1 to 1
                System.out.print(j);
            }

            System.out.println(); // 7. Go to the next line
        }

        sc.close(); // 8. Close the scanner
    }
}
