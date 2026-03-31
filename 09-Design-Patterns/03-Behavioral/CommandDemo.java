// CommandDemo.java — 09-Design-Patterns/03-Behavioral
// Concept: Command pattern — encapsulate actions as objects (with undo support)
// Module: 09-Design-Patterns
//
// The Command pattern encapsulates a request as an object, allowing:
//   • Parameterization of clients with different requests
//   • Queuing or logging of requests
//   • Undoable operations
//
// Components:
//   Command   — interface with execute() and undo()
//   Receiver  — the object that performs the actual work
//   Invoker   — stores and executes commands (also manages undo history)

import java.util.ArrayDeque;
import java.util.Deque;

public class CommandDemo {

    // Command interface — every action implements this
    interface Command {
        void execute();
        void undo();
    }

    // Receiver — the text document being edited
    static class TextDocument {
        private StringBuilder content = new StringBuilder();

        public void insert(int pos, String text) {
            content.insert(pos, text);
        }

        public void delete(int pos, int length) {
            content.delete(pos, pos + length);
        }

        public String getContent() { return content.toString(); }
    }

    // Concrete command: insert text
    static class InsertCommand implements Command {
        private final TextDocument doc;
        private final int position;
        private final String text;

        InsertCommand(TextDocument doc, int position, String text) {
            this.doc = doc; this.position = position; this.text = text;
        }

        @Override public void execute() { doc.insert(position, text); }
        @Override public void undo()    { doc.delete(position, text.length()); }
    }

    // Concrete command: delete text
    static class DeleteCommand implements Command {
        private final TextDocument doc;
        private final int position;
        private final int length;
        private String deleted;  // saved for undo

        DeleteCommand(TextDocument doc, int position, int length) {
            this.doc = doc; this.position = position; this.length = length;
        }

        @Override
        public void execute() {
            deleted = doc.getContent().substring(position, position + length);
            doc.delete(position, length);
        }

        @Override
        public void undo() { doc.insert(position, deleted); }
    }

    // Invoker — manages command history for undo/redo
    static class Editor {
        private final TextDocument doc = new TextDocument();
        private final Deque<Command> history = new ArrayDeque<>();

        public void execute(Command cmd) {
            cmd.execute();
            history.push(cmd);  // push to undo stack
            System.out.println("  → \"" + doc.getContent() + "\"");
        }

        public void undo() {
            if (!history.isEmpty()) {
                history.pop().undo();  // pop and reverse the last command
                System.out.println("  ↩ \"" + doc.getContent() + "\"");
            }
        }
    }

    public static void main(String[] args) {
        Editor editor = new Editor();

        System.out.println("Executing commands:");
        editor.execute(new InsertCommand(editor.doc, 0, "Hello"));
        editor.execute(new InsertCommand(editor.doc, 5, ", World"));
        editor.execute(new InsertCommand(editor.doc, 12, "!"));
        editor.execute(new DeleteCommand(editor.doc, 5, 7));  // delete ", World"

        System.out.println("\nUndo operations:");
        editor.undo();  // restore ", World"
        editor.undo();  // remove "!"
        editor.undo();  // remove ", World"
    }
}
