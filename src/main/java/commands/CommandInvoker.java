package commands;

import java.util.Stack;

public class CommandInvoker {

    private Stack<Command> undoStack;
    private Stack<Command> redoStack;

    public CommandInvoker() {
        this.undoStack = new Stack<>();
        this.redoStack = new Stack<>();
    }


    public String invoke( Command command ) {
        undoStack.push(command);
        return command.execute();
    }

    public String undo(){
        if (!undoStack.isEmpty()) {

            return undoStack.pop().undo();
        }
        return "Nothing to undo";
    }



}
