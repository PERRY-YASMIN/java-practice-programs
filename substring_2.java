//Q2: Extract domain from email.

import java.util.Scanner;

public class substring_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter email: ");
        String email = sc.nextLine();

        int atIndex = email.indexOf('@');
        if (atIndex != -1) {
            String domain = email.substring(atIndex + 1);
            System.out.println("Domain: " + domain);
        } else {
            System.out.println("Invalid email.");
        }
        sc.close();
    }
}
