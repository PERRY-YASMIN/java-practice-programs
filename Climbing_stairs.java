import java.util.Scanner;

public class Climbing_stairs {
	public static void main(String[] args) {
		int first=1;
		int second=2;
		int next=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of stairs:");
		int n=sc.nextInt();
		if(n==1) {
			next=first;
		}
		else if (n==2){
			next=second;
		}
		else {
			for(int i=3; i<=n;i++){
			next=(first + second);
			first=second;
			second=next;
		    }}
		System.out.println("The number of ways "+n+" Stairs can be climbed are: "+next);
		sc.close();
	}
}
