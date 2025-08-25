//Q2: Count non-ASCII characters using getBytes().
import java.util.Scanner;

public class getBytes_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        byte[] bytes = str.getBytes();
        int count = 0;
        for (byte b : bytes) {
            if ((b & 0x80) != 0) {
                count++;
            }
        }

        System.out.println("Non-ASCII character count: " + count);
    }
}
