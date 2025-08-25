//Q2: Given a string, return all characters at even indices using length() to bound the loop.

import java.util.Scanner;

public class length_2 {
	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		
		System.out.print("Enter the string: ");
		String str=sc.nextLine();
		
		for(int i=0; i<str.length(); i++) {
			System.out.println(str.charAt(i));
		}
		
		sc.close();
	}
}