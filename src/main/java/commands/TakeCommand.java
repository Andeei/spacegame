package commands;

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

        // takeItem returns true if the item is in the room
        if( player.takeItem( input ) ) {
            // we took an item from the room
            this.executed = true;
            return input + " added to your inventory.";
        } else {
            return "I don't see that here.";
        }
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
