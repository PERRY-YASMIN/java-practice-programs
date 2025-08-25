import java.util.Scanner;

public class simple_calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input;

        while (true) {
            System.out.print("\nEnter expression or type 'exit' to quit: ");
            input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Calculator exited.");
                break;
            }

            // Remove spaces for cleaner parsing
            input = input.replaceAll(" ", "");

            // Variables to store operands and operator
            int operatorIndex = -1;
            char operator = ' ';

            // Find the operator in the input
            for (int i = 0; i < input.length(); i++) {
                char ch = input.charAt(i);
                if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                    operator = ch;
                    operatorIndex = i;
                    break;
                }
            }

            if (operatorIndex == -1) {
                System.out.println("Invalid input! No operator found.");
                continue;
            }

            try {
                // Extract operands
                String left = input.substring(0, operatorIndex);
                String right = input.substring(operatorIndex + 1);

                double num1 = Double.parseDouble(left);
                double num2 = Double.parseDouble(right);
                double result = 0;

                // Perform calculation
                switch (operator) {
                    case '+':
                        result = num1 + num2;
                        break;
                    case '-':
                        result = num1 - num2;
                        break;
                    case '*':
                        result = num1 * num2;
                        break;
                    case '/':
                        if (num2 == 0) {
                            System.out.println("Error: Cannot divide by zero.");
                            continue;
                        }
                        result = num1 / num2;
                        break;
                }

                // Display result
                System.out.println("Result: " + result);

            } catch (NumberFormatException e) {
                System.out.println("Invalid numbers in expression.");
            }
        }
        sc.close();    }
}
