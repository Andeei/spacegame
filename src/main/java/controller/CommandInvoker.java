package controller;

import java.util.Stack;
import java.util.ArrayDeque;
import java.util.Deque;

public class CommandInvoker {

    private final Deque<Command> undoStackDeque = new ArrayDeque<>();
    private final Deque<Command> redoStackDeque = new ArrayDeque<>();


    public String invokeCommand( Command command ) {
        String result = command.execute();

        if (command.isUndoable()) {
            undoStackDeque.push(command);

            // undo stack limited to 3
            if( undoStackDeque.size() > 3 ) {
                undoStackDeque.removeLast();
            }

            // if a new command is executed, history is cleared
            redoStackDeque.clear();

        }
        return result;
    }
    // undo command
    public String undoLastCommand() {
        if (undoStackDeque.isEmpty()) {
            return "You cannot undo any more.";
        }

        Command command = undoStackDeque.removeLast();
        command.undo();
        redoStackDeque.push(command);

        return "Undid last command.";
    }
    // redo command
    public String redoLastCommand() {
        if (redoStackDeque.isEmpty()) {
            return "You cannot redo any more.";
        }

        Command command = redoStackDeque.pop();
        String result = command.execute();

        if (command.isUndoable()) {
            undoStackDeque.push(command);
        }

        if (undoStackDeque.size() > 3) {
            undoStackDeque.removeLast();
        }
        return result;
    }

}
