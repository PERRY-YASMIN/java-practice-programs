import java.util.Scanner;
// get input for reg number as string variable
// use switch case to identify the department(out of 5) from the reg no.
//use switch case 
// also extract the year of admission
//example:URK24CS1044
public class reg_no {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter your register number:");
		String reg=sc.nextLine().toUpperCase();
		String dept=reg.substring(5,7); // since only 5 and 6 position taken into consideration
		String year=reg.substring(3,5); // since only 3 and 4 position taken into consideration
		
		String department;
		switch(dept) {
			case "CS":
				department="Computrer Science";
				break;
			case "AI":
				department="Artificial Intelligence";
				break;
			case "BM":
				department="Biomedical";
				break;
			case "BT":
				department="Biotechnology";
				break;
			case "EC":
				department="Electronical Engineering";
				break;
			default:
				department="Unkown";
	}
		System.out.println("The Student belongs to "+department+" department.");
		System.out.println("The student took admission in the year : 20"+year);
		
		
		
		sc.close();
	}
}
