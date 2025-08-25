// In a shop there are 5 items(pen, pencil, eraser, ruler,sharpener) <-- 1D array
//Quantity(15, 10, 0, 2, 2)
// any product whose quantity is less than 5 should be listed in output
import java.util.Scanner;

public class stationary_shop {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the number of products: ");
		int size=sc.nextInt();
		sc.nextLine();
		
		String[] prod=new String[size];
		int[] qty=new int[size];
		
		for(int i=0; i<size;i++) {
			System.out.println("Enter the product name: ");
			prod[i]=sc.nextLine();
			
			System.out.println("Enter the product quantity: ");
			qty[i]=sc.nextInt();
			sc.nextLine();
		}
		
		System.out.println("The the list of items with quantity less than 5 are:");
		
		for(int i=0; i<size;i++) {
			if(qty[i]<5) {
				System.out.println(prod[i]);
			}
		}
		
		sc.close();
	}
}
//