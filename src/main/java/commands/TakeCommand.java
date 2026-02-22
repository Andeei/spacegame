package commands;

import controller.Command;
import model.Player;

public class TakeCommand extends Command {
    private final Player player;
    private final String input;

    public TakeCommand( String input, Player player ) {
        this.input = input;
        this.player = player;
    }

    public String execute() {

        if( player.takeItem( input ) ) {
            // we took an item from the room
            return input + " added to your inventory.";
        } else {
            return "I don't see that here.";
        }
    }

    public String undo(){
        if(player.removeItem(input) ) {
            return input + " removed from inventory.";
        } else {
            return "You don't have this item in your inventory.";
        }
    }


}
