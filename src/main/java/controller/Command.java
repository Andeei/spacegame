package controller;


public abstract class Command {

    public String execute() {
        return null;
    }
    public String undo(){return "Nothing to undo.";}


}
