import java.util.Scanner;

class Book {

    String title, author;
    double price;
    int copies;

    // Default constructor

    Book() {
        title = author = "Unknown";
        price = 0.0;
        copies = 0;
    }

    // Parameterized constructor

    Book(String t, String a, double p, int c) {
        title = t; author = a; price = p; copies = c;
    }

    // Overloaded search methods

    boolean search(String t) { return title.equalsIgnoreCase(t); }
    boolean search(String t, String a) { 
        return title.equalsIgnoreCase(t) && author.equalsIgnoreCase(a); 
    }

    void display() {
        System.out.println(title + " by " + author + " (₹" + price + ", Copies: " + copies + ")");
    }
}



public class exp_4_2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("URK24CS1044 - SHAIK YASMIN");
        // Create book array
        Book[] library = new Book[3];

        for (int i = 0; i < 3; i++) {
            System.out.println("Enter title, author, price, copies:");
            library[i] = new Book(sc.nextLine(), sc.nextLine(),
                                  sc.nextDouble(), sc.nextInt());
            sc.nextLine(); // consume newline
        }
        // Search by title
        System.out.print("Enter title to search: ");
        String t = sc.nextLine();
        boolean found = false;
        for (Book b : library) if (b.search(t)) { b.display(); found = true; }
        if (!found) System.out.println("Not Found");
        // Search by title + author
        System.out.print("Enter title & author to search: ");
        String t2 = sc.nextLine(), a2 = sc.nextLine();
        found = false;
        for (Book b : library) if (b.search(t2, a2)) { b.display(); found = true; }
        if (!found) System.out.println("Not Found");
        sc.close();
    }
}