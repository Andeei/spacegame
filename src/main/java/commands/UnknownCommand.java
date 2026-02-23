package commands;

public class UnknownCommand implements Command {


    public String execute() {
        return "I don't know what that means.";
    }

    public String undo() { return "Removed UnknownCommand from stack.";}

}
