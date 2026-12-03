
import java.util.Scanner;
import java.util.Stack;

public class BalanceSymbolChecker {

    public static boolean isBalanced(String expression) {

        Stack<Character> stack = new Stack<Character>();

        int i = 0;
        boolean endFound = false;
        boolean balanced = true;

        while (i < expression.length()) {

            char ch = expression.charAt(i);

            // Stop when semicolon is found
            if (ch == ';') {
                endFound = true;
                break;
            }

            // Push opening symbols
            if (ch == '(' || ch == '[') {
                stack.push(ch);
            }

            // Check closing symbols
            else if (ch == ')' || ch == ']') {

                if (stack.isEmpty()) {
                    balanced = false;
                    break;
                }

                char opening = stack.pop();

                if ((ch == ')' && opening != '(') ||
                    (ch == ']' && opening != '[')) {

                    balanced = false;
                    break;
                }
            }

            // Ignore other characters
            i++;
        }

        // Check whether semicolon exists
        if (!endFound) {
            throw new IllegalArgumentException(
                "ERROR: no END OF STRING in the expression");
        }

        // Check remaining opening symbols
        if (!stack.isEmpty()) {
            balanced = false;
        }

        return balanced;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("BALANCE SYMBOL CHECKER");
        System.out.print("Enter expression: ");

        String expression = input.nextLine();

        try {

            boolean result = isBalanced(expression);

            if (result) {
                System.out.println("Balance");
            } else {
                System.out.println("Unbalance");
            }

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        input.close();
    }
}
