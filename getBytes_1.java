//Q1: Convert a string to byte array and display ASCII values.
import java.util.Scanner;

public class getBytes_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        byte[] bytes = str.getBytes();
        System.out.print("ASCII values: ");
        for (byte b : bytes) {
            System.out.print(b + " ");
        }
    }
}
