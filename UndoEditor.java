import java.util.Stack;

public class UndoEditor {
    public static void main(String[] args) {
        Stack<String> history = new Stack<>();
        history.push("A");
        history.push("B");
        System.out.println(history.pop());
    }
}
