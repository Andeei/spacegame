package controller;

import java.util.Stack;

public class CommandInvoker {

    private Stack<Command> undoStack;
    private Stack<Command> redoStack;


    public String invoke( Command command ) {
        undoStack.push(command);
        return command.execute();
    }

    public String undo(){
        return undoStack.pop().undo();
    }

}
