//Q2: Check if string starts with http:// or https://.
import java.util.Scanner;

public class startsWith_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a URL: ");
        String url = sc.nextLine();

        if (url.startsWith("http://") || url.startsWith("https://")) {
            System.out.println("Valid URL format.");
        } else {
            System.out.println("Invalid URL format.");
        }
    }
}
