// 2D array
// switch case(check availability(available ->1 and not available ->0) and book tickets)
/* array:
 * 0 0 0 0 0 0 
 * 0 0 0 0 0 0 
 * 0 0 0 1 0 0 
 * 0 1 1 0 0 0
 */
import java.util.Scanner;

public class bus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int rows = 4, cols = 6;
        int[][] seats = new int[rows][cols];

        // Input seat layout
        System.out.println("Enter seat status (0 = Available, 1 = Booked):");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Seat[" + i + "][" + j + "]: ");
                seats[i][j] = sc.nextInt();
                while (seats[i][j] != 0 && seats[i][j] != 1) {
                    System.out.print("Invalid input. Enter 0 or 1: ");
                    seats[i][j] = sc.nextInt();
                }
            }
        }

        int row, col, choice;

        do {
            System.out.println("\n--- Ticket Booking Menu ---");
            System.out.println("1. Check Seat Availability");
            System.out.println("2. Book Ticket");
            System.out.println("3. Display Seat Layout");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter row (0-3): ");
                    row = sc.nextInt();
                    System.out.print("Enter column (0-5): ");
                    col = sc.nextInt();
                    if (row >= 0 && row < rows && col >= 0 && col < cols) {
                        System.out.println(seats[row][col] == 0 ? "Seat is AVAILABLE." : "Seat is already BOOKED.");
                    } else {
                        System.out.println("Invalid seat coordinates.");
                    }
                    break;

                case 2:
                    System.out.print("Enter row (0-3): ");
                    row = sc.nextInt();
                    System.out.print("Enter column (0-5): ");
                    col = sc.nextInt();
                    if (row >= 0 && row < rows && col >= 0 && col < cols) {
                        if (seats[row][col] == 0) {
                            seats[row][col] = 1;
                            System.out.println("Ticket BOOKED successfully!");
                        } else {
                            System.out.println("Sorry! Seat is already BOOKED.");
                        }
                    } else {
                        System.out.println("Invalid seat coordinates.");
                    }
                    break;

                case 3:
                    System.out.println("Seat Layout (0=Available, 1=Booked):");
                    for (int i = 0; i < rows; i++) {
                        for (int j = 0; j < cols; j++) {
                            System.out.print(seats[i][j] + " ");
                        }
                        System.out.println();
                    }
                    break;

                case 4:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}
