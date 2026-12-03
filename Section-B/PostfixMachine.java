
import java.util.Scanner;
import java.util.Stack;
import java.util.StringTokenizer;

public class PostfixMachine {

    public static int evaluatePostfix(String expression) {

        Stack<Integer> stack = new Stack<Integer>();

        StringTokenizer tokenizer =
            new StringTokenizer(expression);

        boolean endFound = false;

        while (tokenizer.hasMoreTokens()) {

            String token = tokenizer.nextToken();

            // Check semicolon
            if (token.equals(";")) {
                endFound = true;
                break;
            }

            // Check whether token is an operator
            if (token.equals("+") ||
                token.equals("-") ||
                token.equals("*") ||
                token.equals("/")) {

                if (stack.size() < 2) {
                    throw new IllegalArgumentException(
                        "Invalid postfix expression");
                }

                int operand2 = stack.pop();
                int operand1 = stack.pop();

                int result = 0;

                if (token.equals("+")) {
                    result = operand1 + operand2;
                }
                else if (token.equals("-")) {
                    result = operand1 - operand2;
                }
                else if (token.equals("*")) {
                    result = operand1 * operand2;
                }
                else if (token.equals("/")) {

                    if (operand2 == 0) {
                        throw new ArithmeticException(
                            "Division by zero");
                    }

                    result = operand1 / operand2;
                }

                stack.push(result);
            }

            // Check whether token is an operand
            else {

                try {

                    int number = Integer.parseInt(token);

                    if (number < 0 || number > 999) {
                        throw new IllegalArgumentException(
                            "Operand must be between 0 and 999");
                    }

                    stack.push(number);

                }
                catch (NumberFormatException e) {

                    throw new IllegalArgumentException(
                        "Invalid operand: " + token);
                }
            }
        }

        // Check semicolon
        if (!endFound) {
            throw new IllegalArgumentException(
                "ERROR: no END OF STRING in the expression");
        }

        // Check final stack
        if (stack.size() != 1) {
            throw new IllegalArgumentException(
                "Invalid postfix expression");
        }

        return stack.pop();
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("POSTFIX MACHINE");
        System.out.print("Enter postfix expression: ");

        String expression = input.nextLine();

        try {

            int result = evaluatePostfix(expression);

            System.out.println("Result: " + result);

        }
        catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());

        }
        catch (ArithmeticException e) {

            System.out.println("Error: " + e.getMessage());

        }

        input.close();
    }
}
