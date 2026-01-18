import java.util.Scanner;

// Main class for the program
public class Main {

    // Method to check if a character is an operator
    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    // Method to get precedence of an operator
    private static int precedence(char operator) {
        switch (operator) {
            case '+': case '-': return 1;  // Low precedence
            case '*': case '/': return 2;  // Medium precedence
            case '^': return 3;           // High precedence
            default: return -1;           // Invalid operator
        }
    }

    // Method to convert infix expression to postfix
    public static String infixToPostfix(String infix) {
        Stack<Character> stack = new Stack<>();
        Queue<String> queue = new Queue<>(); // Use Queue<String> to handle multi-digit numbers

        for (int i = 0; i < infix.length(); i++) {
            char c = infix.charAt(i);

            if (Character.isDigit(c)) {
                // Handle multi-digit numbers
                StringBuilder number = new StringBuilder();
                while (i < infix.length() && Character.isDigit(infix.charAt(i))) {
                    number.append(infix.charAt(i));
                    i++;
                }
                i--; // Adjust index after the loop
                queue.enqueue(number.toString()); // Enqueue the full number
            } else if (c == '(') {
                stack.push(c); // Push '(' onto the stack
            } else if (c == ')') {
                // Pop and enqueue operators until '(' is found
                while (!stack.isEmpty() && stack.peek() != '(') {
                    queue.enqueue(String.valueOf(stack.pop()));
                }
                if (stack.isEmpty()) throw new IllegalArgumentException("Mismatched parentheses");
                stack.pop(); // Remove '(' from stack
            } else if (isOperator(c)) {
                // Handle operator precedence
                while (!stack.isEmpty() && precedence(c) <= precedence(stack.peek())) {
                    queue.enqueue(String.valueOf(stack.pop()));
                }
                stack.push(c);
            } else if (!Character.isWhitespace(c)) {
                throw new IllegalArgumentException("Invalid character: " + c);
            }
        }

        // Pop remaining operators from the stack
        while (!stack.isEmpty()) {
            char op = stack.pop();
            if (op == '(') throw new IllegalArgumentException("Mismatched parentheses");
            queue.enqueue(String.valueOf(op));
        }

        // Build the postfix expression
        return queue.toString();
    }

    // Method to evaluate postfix expression
    public static int evaluatePostfix(String postfix) {
        Stack<Integer> stack = new Stack<>();

        String[] tokens = postfix.split("\\s+"); // Split by space to handle multi-digit numbers
        for (String token : tokens) {
            if (token.matches("\\d+")) { // Check if token is a number
                stack.push(Integer.parseInt(token)); // Push the full number onto the stack
            } else if (isOperator(token.charAt(0))) {
                int b = stack.pop();
                int a = stack.pop();

                // Apply the operator
                switch (token.charAt(0)) {
                    case '+': stack.push(a + b); break;
                    case '-': stack.push(a - b); break;
                    case '*': stack.push(a * b); break;
                    case '/':
                        if (b == 0) throw new ArithmeticException("Division by zero");
                        stack.push(a / b);
                        break;
                    case '^': stack.push((int) Math.pow(a, b)); break;
                }
            }
        }

        return stack.pop(); // Final result
    }

    // Main method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Print the title of the program
        System.out.println("Arithmetic Expression Evaluation - Infix to Postfix");

        // Loop to process multiple expressions until the user exits
        while (true) {
            System.out.print("Enter an infix expression (or type 'exit' to quit): ");
            String infix = scanner.nextLine();

            // Exit condition
            if (infix.equalsIgnoreCase("exit")) {
                System.out.println("Exiting the program. Goodbye!");
                break;
            }

            try {
                // Convert infix to postfix
                String postfix = infixToPostfix(infix);
                System.out.println("Postfix Expression: " + postfix);

                // Evaluate postfix expression
                int result = evaluatePostfix(postfix);
                System.out.println("Evaluated Result: " + result);
            } catch (Exception e) {
                // Handle errors and display a message
                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close(); // Close the scanner
    }
}
