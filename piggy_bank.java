import java.util.Scanner; // net banking type escalation of the program
public class piggy_bank {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int balance=50;
		String ch;
		do {
			System.out.println("Welcome to the BANK! \n Choose your option: \n 1.Deposit coins \n 2.Withdraw coins \n 3.Check Balance coins \n 4.Exit");
			System.out.print("Enter your choice:");
			int op=sc.nextInt();
			switch(op) {
				case 1:
					System.out.println("Enter amount:");
					int dp_amt=sc.nextInt();
					balance+=dp_amt;
					break;
				case 2:
					System.out.println("Enter amount:");
					int wt_amt=sc.nextInt();
					if (balance<wt_amt) {
						System.out.println("Insufficient Balance.");
						break;}
					else {
						balance-=wt_amt;
					    break;}
				case 3:
					System.out.println(balance);
					break;
				case 4:
					System.out.print("Exiting program...");
					break;
			}
			System.out.println("Do you want to continue?(yes/no) : ");
			ch=sc.next();
		}while(ch.equalsIgnoreCase("yes"));
	sc.close();
	}
}
