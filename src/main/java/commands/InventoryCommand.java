package commands;

import model.items.Item;
import model.Player;
import model.playerstate.EncounterState;
import model.playerstate.PlayerState;

public class InventoryCommand implements Command {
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
        return "You can't really undo that";
    }

}


