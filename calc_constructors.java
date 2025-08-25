import java.util.Scanner;

class calc {
    // 3 data members
    int num1, num2;
    double result;

    // no argument constructor
    calc() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        num1 = sc.nextInt();
        System.out.print("Enter second number: ");
        num2 = sc.nextInt();
        sc.close();
    }

    // Two argument constructor
    calc(int a, int b) {
        num1 = a;
        num2 = b;
    }

    // 4 member functions
    void add() {
        result = num1 + num2;
        System.out.println("Addition: " + result);
    }

    void subtract() {
        result = num1 - num2;
        System.out.println("Subtraction: " + result);
    }

    void multiply() {
        result = num1 * num2;
        System.out.println("Multiplication: " + result);
    }

    void divide() {
        if (num2 != 0) {
            result = (double) num1 / num2;
            System.out.println("Division: " + result);
        } else {
            System.out.println("Division: Cannot divide by zero");
        }
    }
}

public class calc_constructors {
    public static void main(String[] args) {
        System.out.println("Using no-argument constructor:");
        calc obj1 = new calc();
        obj1.add();
        obj1.subtract();
        obj1.multiply();
        obj1.divide();

        System.out.println("\nUsing two-argument constructor:");
        calc obj2 = new calc(6, 5);
        obj2.add();
        obj2.subtract();
        obj2.multiply();
        obj2.divide();
        
    }
}
