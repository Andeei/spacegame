package controller;


public abstract class Command {


    public String execute() {
        return null;
    }

    public void undo() {
        // does nothing
    }

    public boolean isUndoable() {
        return false;
    }
}
