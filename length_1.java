// Q1: Write a method that checks if a string is at least 8 characters long.

import java.util.Scanner;

public class length_1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the String: ");
		 
		String str=sc.nextLine();
		if(str.length()>=8) {
			System.out.print("Yes, it is atleast 8 character long");
		}
		else {
			System.out.print("No, it is not atleast 8 character long");
		}
		
		sc.close();
	}
}
