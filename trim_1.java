//Q1: Trim name and check if empty.
import java.util.Scanner;

public class trim_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name (spaces allowed): ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
        } else {
            System.out.println("Hello, " + name);
        }
    }
}
