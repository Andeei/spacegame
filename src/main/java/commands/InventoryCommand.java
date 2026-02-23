package commands;

import controller.Command;
import model.items.Item;
import model.Player;

public class InventoryCommand extends Command {
    private final Player player;
    private boolean executed = false;

    public InventoryCommand( Player player ) {
        this.player = player;
    }

    // return the player's inventory one item per line
    public String execute() {

        if( !player.getInventory().isEmpty() ) {
            String itemString = "";
            for ( Item item : player.getInventory() ) {
                //list all items
                itemString += ( item.getName() + "\n" );
            }
            this.executed = true;
            return itemString;
        }

        return "You don't have any items.";

    }

    public String undo(){
        // just displays room info again
        if(executed) return player.getCurrentRoom().printRoomInfo();
        return super.undo();
    }

}


