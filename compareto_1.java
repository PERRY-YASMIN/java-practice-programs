//Q1: Write a method that takes two strings and returns which comes first alphabetically.
import java.util.Scanner;

public class compareto_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();
        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();

        if (str1.compareTo(str2) < 0)
            System.out.println(str1 + " comes before " + str2);
        else if (str1.compareTo(str2) > 0)
            System.out.println(str2 + " comes before " + str1);
        else
            System.out.println("Both strings are equal.");
    }
}
