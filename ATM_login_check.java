import java.util.Scanner;

public class ATM_login_check {
	public static void main(String[] args) {
	 int n=3; // maximum number of attempts
	 int ap=1102; // actual password
	 Scanner sc= new Scanner(System.in);
	 for (int i=1; i<=n; i++) {  // loop for attempts
		System.out.println("Enter Password:");
		int pwd=sc.nextInt();
		if(pwd==ap) {
			System.out.println("You are logged in Successfully!");
			break;
		}
		else {
			if(i==3) {
				System.out.println("You are out of chances. -_-");
			}
			else {
			    System.out.println("Chances left to try("+(n-i)+"/3)");}
		}
	 }
	 sc.close();
	}
}
