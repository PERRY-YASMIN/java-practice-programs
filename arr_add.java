import java.util.Scanner;
//get 5 number and print their sum using arrays
public class arr_add {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int arr[] =new int[5];
		int sum=0;
		for(int i=0; i<(arr.length);i++) {
			System.out.print("Enter the element "+(i+1)+" : ");
			arr[i]=sc.nextInt();
			sum+=arr[i];
		}
		System.out.println("The sum is :"+sum);
		sc.close();
	}
}
