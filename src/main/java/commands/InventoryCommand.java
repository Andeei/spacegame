package commands;

import controller.Command;
import model.Item;
import model.Player;

public class InventoryCommand extends Command {
    private final Player player;

    public InventoryCommand( Player player ) {
        this.player = player;
    }

    public String execute() {

        if( !player.getInventory().isEmpty() ) {
            String itemString = "";
            for ( Item item : player.getInventory() ) {
                //list all items
                itemString += ( item.getItemName() + "\n" );
            }
            return itemString;
        }

        return "You don't have any items.";

    }

    public String undo(){
        // just displays room info again
        return player.getCurrentRoom().printRoomInfo();
    }

}


