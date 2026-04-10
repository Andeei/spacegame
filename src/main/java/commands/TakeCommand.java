package commands;

import model.CommandExe;
import model.Player;

public class TakeCommand implements Command {
    private final Player player;
    private final String input;
    private boolean executed = false;

    public TakeCommand( String input, Player player ) {
        this.input = input;
        this.player = player;
    }

    // attempt to take an item from the room
    public String execute() {
        CommandExe exec = new CommandExe();
        String result = player.tryTake(input, exec);
        this.executed = exec.isExecuted();
        return result;
    }

    public String undo(){
        if (executed) {
            if (player.removeItem(input)) {

                return input + " removed from inventory.";
            } else {
                return "You don't have this item in your inventory.";
            }
        }
        return "You tried to do something but it didn't work.";
    }


}
