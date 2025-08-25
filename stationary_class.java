import java.util.Scanner;

class Item {
    // Data members
    String name;
    int quantity;
    int price;

    // Constructor
    Item(String name, int quantity, int price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    // Add quantity to existing item
    void addProduct(int qty) {
        this.quantity += qty;
    }

    // Purchase product by reducing quantity
    void purchaseProduct(int qty) {
        if (qty <= this.quantity) {
            this.quantity -= qty;
            System.out.println("Purchased " + qty + " of " + name);
        } else {
            System.out.println("Not enough stock for item: " + name);
        }
    }

    // Display item details
    void displayItem() {
        System.out.println("Item: " + name + ", Quantity: " + quantity + ", Price: ₹" + price);
    }
}

public class stationary_class {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Item[] items = new Item[100]; // Max 100 unique items
        int count = 0;

        System.out.print("Enter number of products to add: ");
        int n = sc.nextInt();

        // Add or update products
        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter item name: ");
            String name = sc.next();

            System.out.print("Enter quantity: ");
            int qty = sc.nextInt();

            System.out.print("Enter price: ");
            int price = sc.nextInt();

            boolean found = false;
            for (int j = 0; j < count; j++) {
                if (items[j].name.equalsIgnoreCase(name)) {
                    items[j].addProduct(qty);
                    found = true;
                    break;
                }
            }

            if (!found) {
                items[count] = new Item(name, qty, price);
                count++;
            }
        }

        // Purchase process
        System.out.print("\nEnter number of different items to purchase: ");
        int m = sc.nextInt();

        for (int i = 0; i < m; i++) {
            System.out.print("\nEnter item name to purchase: ");
            String name = sc.next();

            System.out.print("Enter quantity to purchase: ");
            int qty = sc.nextInt();

            boolean found = false;
            for (int j = 0; j < count; j++) {
                if (items[j].name.equalsIgnoreCase(name)) {
                    items[j].purchaseProduct(qty);
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Item " + name + " not found in stock.");
            }
        }

        // Display all items in the shop
        System.out.println("\nAvailable items in the shop:");
        for (int i = 0; i < count; i++) {
            items[i].displayItem();
        }

        sc.close();
    }
}
