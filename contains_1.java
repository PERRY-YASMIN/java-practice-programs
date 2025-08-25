//Q1: Check if password contains "123".

import java.util.Scanner;

public class contains_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if (password.contains("123")) {
            System.out.println("Weak password (contains 123).");
        } else {
            System.out.println("Password looks good.");
        }
    }
}
