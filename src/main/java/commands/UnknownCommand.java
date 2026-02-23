package commands;

import controller.Command;

public class UnknownCommand extends Command {


    public String execute() {
        return "I don't know what that means.";
    }

    public String undo() { return "Removed UnknownCommand from stack.";}

}
