package commands;

import model.Player;

/*
    Captures invalid inputs.
 */
public class UnknownCommand implements Command {
    private final Player player;

    public UnknownCommand(Player player) {
        this.player = player;
    }

    public void execute() {
        player.getModel().getView().printMessage("I don't know what that means.\n\n");
    }

    public String undo() {
        return "Removed UnknownCommand from stack.";
    }

}
