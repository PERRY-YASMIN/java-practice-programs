import java.util.Scanner;

public class exp_3_15 {

public static void main(String[] args) {

Scanner sc = new Scanner(System.in);

// register number
System.out.println("URK24CS1044 - SHAIK YASMIN");
// Input values

System.out.print("Enter an integer: ");
int number = sc.nextInt();
System.out.print("Enter a boolean (true/false): ");
boolean flag = sc.nextBoolean();
System.out.print("Enter a decimal number: ");
double decimal = sc.nextDouble();

// Convert each to string and join with commas

String formatted = String.join(", ",
String.valueOf(number),
String.valueOf(flag),
String.valueOf(decimal));

// Display result

System.out.println("Formatted String: " + formatted);
sc.close();

}

}