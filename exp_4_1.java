
import java.util.Scanner;



class Movie {

    // Data members

    String movieName;

    double ticketPrice;

    int availableSeats;



    // Default constructor

    Movie() {

        this.movieName = "Unknown";

        this.ticketPrice = 0.0;

        this.availableSeats = 0;

    }



    // Parameterized constructor

    Movie(String movieName, double ticketPrice, int availableSeats) {

        this.movieName = movieName;

        this.ticketPrice = ticketPrice;

        this.availableSeats = availableSeats;

    }



    // Method overloading for booking tickets

    void bookTickets(int seats) {

        if (seats <= availableSeats) {

            double cost = seats * ticketPrice;

            availableSeats -= seats;

            System.out.println(seats + " tickets booked. Total: ₹" + cost);

        } else {

            System.out.println("Not enough seats available.");

        }

    }



    void bookTickets(int seats, double discountPercent) {

        if (seats <= availableSeats) {

            double discount = (ticketPrice * discountPercent) / 100;

            double discountedPrice = ticketPrice - discount;

            double cost = seats * discountedPrice;

            availableSeats -= seats;

            System.out.println(seats + " tickets booked with " + discountPercent +

                               "% discount. Total: ₹" + cost);

        } else {

            System.out.println("Not enough seats available.");

        }

    }

}



public class exp_4_1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("URK24CS1044 - SHAIK YASMIN");


        // Store 3 movies in an array

        Movie[] movies = {

            new Movie("Avengers", 200, 50),

            new Movie("Inception", 180, 30),

            new Movie("Interstellar", 220, 40)

        };



        // Display movie list

        System.out.println("Available Movies:");

        for (int i = 0; i < movies.length; i++) {

            System.out.println((i+1) + ". " + movies[i].movieName + 

                               " (₹" + movies[i].ticketPrice + ", Seats: " + movies[i].availableSeats + ")");

        }



        System.out.print("Select a movie (1-3): ");

        int choice = sc.nextInt();



        if (choice >= 1 && choice <= 3) {

            Movie selected = movies[choice - 1];

            

            System.out.print("Enter number of seats to book: ");

            int seats = sc.nextInt();



            // Booking without discount

            selected.bookTickets(seats);



            // Booking with discount

            System.out.print("Enter discount percentage: ");

            double discount = sc.nextDouble();

            selected.bookTickets(seats, discount);

        } else {

            System.out.println("Invalid choice!");

        }
sc.close();
    }

}

