
import java.util.Scanner;
import java.util.Stack;

public class UndoEditor {

    private Stack<String> textStack;
    private Stack<String> undoStack;

    // Constructor
    public UndoEditor() {

        textStack = new Stack<String>();
        undoStack = new Stack<String>();
    }

    // Add a word to the editor
    public void addText(String word) {

        textStack.push(word);
    }

    // Remove the last word
    public String undo() {

        if (textStack.isEmpty()) {

            return null;

        } else {

            String removedWord = textStack.pop();

            undoStack.push(removedWord);

            return removedWord;
        }
    }

    // Display undo history in chronological order
    public void displayUndoHistory() {

        System.out.println("Undo history:");

        for (int i = 0; i < undoStack.size(); i++) {

            System.out.print(undoStack.get(i));

            if (i < undoStack.size() - 1) {
                System.out.print(" ");
            }
        }

        System.out.println();
    }

    // Display final sentence
    public void displayFinalSentence() {

        System.out.println("Final sentence:");

        for (int i = 0; i < textStack.size(); i++) {

            System.out.print(textStack.get(i));

            if (i < textStack.size() - 1) {
                System.out.print(" ");
            }
        }

        System.out.println();
    }

    // Main method
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        UndoEditor editor = new UndoEditor();

        while (input.hasNextLine()) {

            String word = input.nextLine().trim();

            if (word.equals("EXIT")) {
                break;
            }

            if (word.equalsIgnoreCase("UNDO")) {

                String removedWord = editor.undo();

                if (removedWord == null) {
                    System.out.println("Nothing to undo.");
                }

            } else if (!word.equals("")) {

                editor.addText(word);
            }
        }

        editor.displayFinalSentence();

        editor.displayUndoHistory();

        input.close();
    }
}
