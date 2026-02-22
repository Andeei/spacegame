package commands;

import controller.Command;
import model.items.Item;
import model.Player;

public class InventoryCommand extends Command {
    private final Player player;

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
            return itemString;
        }

        return "You don't have any items.";

    }

}


