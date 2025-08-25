import java.util.Scanner;

public class arr_max {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int[] arr= new int[5];
		
		for(int i=0; i<arr.length;i++) {
			System.out.print("Enter the element "+(i+1)+" : ");
			arr[i]= sc.nextInt();
		}
		
		int max=arr[0];
		for(int element: arr) {
			if(element>max) {
				max=element;
			}
		}
		System.out.print("The maximum value in the given array is : "+max);
		sc.close();
	}
}
