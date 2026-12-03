
import java.util.Scanner;
import java.util.Stack;

public class InfixPostfixConverter {

    // Check operator precedence
    public static int precedence(String operator) {
        if (operator.equals("+") || operator.equals("-")) {
            return 1;
        } else if (operator.equals("*") || operator.equals("/")) {
            return 2;
        } else if (operator.equals("^")) {
            return 3;
        }
        return 0;
    }

    // Check whether operator is right associative
    public static boolean isRightAssociative(String operator) {
        return operator.equals("^");
    }

    // Check whether token is an operator
    public static boolean isOperator(String token) {
        return token.equals("+") ||
               token.equals("-") ||
               token.equals("*") ||
               token.equals("/") ||
               token.equals("^");
    }

    // Convert infix expression to postfix
    public static String convertToPostfix(String infix) {

        Stack<String> stack = new Stack<String>();
        String postfix = "";

        int i = 0;

        while (i < infix.length()) {

            char ch = infix.charAt(i);

            // Ignore whitespace
            if (Character.isWhitespace(ch)) {
                i++;
            }

            // Read numbers or operands
            else if (Character.isLetterOrDigit(ch)) {

                String operand = "";

                while (i < infix.length() &&
                       Character.isLetterOrDigit(infix.charAt(i))) {

                    operand = operand + infix.charAt(i);
                    i++;
                }

                if (postfix.length() > 0) {
                    postfix = postfix + " ";
                }

                postfix = postfix + operand;
            }

            // Opening parenthesis
            else if (ch == '(') {

                stack.push("(");
                i++;
            }

            // Closing parenthesis
            else if (ch == ')') {

                while (!stack.isEmpty() &&
                       !stack.peek().equals("(")) {

                    postfix = postfix + " " + stack.pop();
                }

                if (stack.isEmpty()) {
                    throw new IllegalArgumentException(
                        "Invalid parentheses");
                }

                stack.pop();
                i++;
            }

            // Operators
            else if (isOperator(String.valueOf(ch))) {

                String currentOperator = String.valueOf(ch);

                while (!stack.isEmpty() &&
                       !stack.peek().equals("(") &&
                       (precedence(stack.peek()) >
                        precedence(currentOperator) ||
                       (precedence(stack.peek()) ==
                        precedence(currentOperator) &&
                        !isRightAssociative(currentOperator)))) {

                    postfix = postfix + " " + stack.pop();
                }

                stack.push(currentOperator);
                i++;
            }

            else {
                throw new IllegalArgumentException(
                    "Invalid character: " + ch);
            }
        }

        // Pop remaining operators
        while (!stack.isEmpty()) {

            if (stack.peek().equals("(")) {
                throw new IllegalArgumentException(
                    "Invalid parentheses");
            }

            postfix = postfix + " " + stack.pop();
        }

        return postfix;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("INFIX TO POSTFIX CONVERTER");
        System.out.print("Enter infix expression: ");

        String expression = input.nextLine();

        try {

            String result = convertToPostfix(expression);

            System.out.println("Postfix expression: " + result);

        } catch (IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());
        }

        input.close();
    }
}
