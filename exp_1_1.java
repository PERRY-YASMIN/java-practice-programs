import java.util.Scanner;

class RollNumberPrinter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter roll number: ");
        int roll = sc.nextInt();
        System.out.print("Enter how many times to print: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println(roll);
        }
        sc.close();
    }
}
