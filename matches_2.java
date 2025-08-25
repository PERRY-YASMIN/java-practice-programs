//Q2: Check if a string matches a simple email regex like .+@.+\\..+.

import java.util.Scanner;

public class matches_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter email: ");
        String email = sc.nextLine();

        if (email.matches(".+@.+\\..+"))
            System.out.println("Valid email format.");
        else
            System.out.println("Invalid email format.");
    }
}
