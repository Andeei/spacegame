package commands;

import model.CommandExe;
import model.Player;

/*
    Attempt to take an item that the player sees.
 */
public class TakeCommand implements Command {
    private final Player player;
    private final String input;
    private boolean executed = false;

    public TakeCommand( String input, Player player ) {
        this.input = input;
        this.player = player;
    }

    // attempt to take an item from the room
    public void execute() {
        this.executed = player.getPlayerState().tryTake(player, input);
    }

    public String undo(){
        if (executed) {
            if (player.removeItem(input)) {

                return input + " removed from inventory.";
            } else {
                return "You don't have this item in your inventory.";
            }
        }
        return "You never took this item.";
    }


}
