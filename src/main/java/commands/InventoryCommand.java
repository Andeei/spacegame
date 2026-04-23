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

    public InventoryCommand( Player player ) {
        this.player = player;
    }

    // prints the player's inventory one item per line
    public void execute() {

        // Equipped armor
        player.getModel().getView().printMessage(player.getInventoryDisplay());
        player.setPlayerState(new EquippingState());
        player.getModel().getView().printMessage("Inventory Mode: You can equip items by typing 'equip <item>' " +
                "\nInventory Mode: You can close the inventory by typing 'use close'");



    }

    public String undo(){
        // just displays room info again
        return "Sorry, can't delete what's already in the console.";
    }

}


