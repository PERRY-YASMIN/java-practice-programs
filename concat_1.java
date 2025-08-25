//Q1: Concatenate firstName and lastName with space.

import java.util.Scanner;

public class concat_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first name: ");
        String first = sc.nextLine();
        System.out.print("Enter last name: ");
        String last = sc.nextLine();

        String fullName = first.concat(" ").concat(last);
        System.out.println("Full name: " + fullName);
        
        sc.close();
    }
}
