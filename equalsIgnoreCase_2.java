//Q2: Write a program that checks whether a city entered by user is 'London' (ignore case).
import java.util.Scanner;

public class equalsIgnoreCase_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter city name: ");
        String city = sc.nextLine();

        if (city.equalsIgnoreCase("London"))
            System.out.println("City matched: London");
        else
            System.out.println("Different city entered.");
    }
}
