package commands;

import model.CommandExe;
import model.items.Item;
import model.Player;
import model.playerstate.EquippingState;
import model.playerstate.ExploringState;

/*
    Displays the player's inventory.
 */
public class InventoryCommand implements Command {
    private final Player player;
    private boolean executed = false;

    public InventoryCommand( Player player ) {
        this.player = player;
    }

    // prints the player's inventory one item per line
    public void execute() {
        if( !player.getInventory().isEmpty() ) {
            String itemString = "";
            for ( Item item : player.getInventory() ) {
                //list all items
                itemString += ( player.getModel().getView().colorItem(item.getName()) + "\n" );
            }
            this.executed = true;
            player.getModel().getView().printMessage(itemString);
        }

        if (!this.executed) player.getModel().getView().printMessage("You don't have any items.");

        // Equipped armor
        player.getModel().getView().printMessage(player.getInventoryDisplay());
        player.setPlayerState(new EquippingState());
        player.getModel().getView().printMessage("""
                Inventory Mode: You can equip items by typing 'equip <item>'
                Inventory Mode: You can remove items by typing 'remove <item>'
                Inventory Mode: You can close the inventory by typing 'use close'""");



    }

    public String undo(){
        // just displays room info again
        return "Sorry, can't delete what's already in the console.";
    }

}


