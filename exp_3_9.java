import java.util.Arrays;
import java.util.Scanner;


public class exp_3_9 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("URK24CS1044 - SHAIK YASMIN");
		System.out.print("Enter the string:");
		String str = sc.nextLine();

		// Replace spaces with underscores
		String replaced = str.replace(" ", "_");
		
		// Convert to byte array
		byte[] byteArray = replaced.getBytes();
		
		// Display results
		System.out.println("Modified String: " + replaced);
		System.out.println("Byte Array: " + Arrays.toString(byteArray));
		sc.close();
		}
	}