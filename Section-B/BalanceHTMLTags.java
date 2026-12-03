
import java.util.Scanner;
import java.util.Stack;

public class BalanceHTMLTags {

    public static boolean isBalanced(String html) {

        Stack<String> stack = new Stack<String>();

        int i = 0;

        while (i < html.length()) {

            char ch = html.charAt(i);

            if (ch == '<') {

                int end = html.indexOf('>', i);

                // Invalid HTML tag
                if (end == -1) {
                    return false;
                }

                String tag = html.substring(i + 1, end).trim();

                boolean closingTag = false;

                if (tag.startsWith("/")) {
                    closingTag = true;
                    tag = tag.substring(1).trim();
                }

                // Check supported HTML tags
                if (tag.equals("p") ||
                    tag.equals("b") ||
                    tag.equals("i") ||
                    tag.equals("u")) {

                    if (closingTag) {

                        if (stack.isEmpty()) {
                            return false;
                        }

                        String openingTag = stack.pop();

                        if (!openingTag.equals(tag)) {
                            return false;
                        }

                    } else {

                        stack.push(tag);
                    }
                }

                i = end + 1;

            } else {

                i++;
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("BALANCE HTML TAGS");
        System.out.print("Enter HTML text: ");

        String html = input.nextLine();

        if (isBalanced(html)) {
            System.out.println("Balance");
        } else {
            System.out.println("Not balance");
        }

        input.close();
    }
}
