package commands;

import model.Player;
import model.playerstate.EquippingState;

// Remove an item from the player's inventory' and place it in the room.
public class RemoveCommand implements Command {
    private final Player player;
    private final String target;
    private boolean executed = false;

    public RemoveCommand(Player player, String target) {
        this.player = player;
        this.target = target;
    }

    @Override
    public void execute() {
        if (!(player.getPlayerState() instanceof EquippingState)) {
            player.getModel().getView().printMessage("You need to be in the inventory to remove something.");
            return;
        }
        this.executed = player.removeItem(target);

        if (executed) {
            player.getModel().getView().printMessage(target + " removed from inventory.");
        } else {
            player.getModel().getView().printMessage("You don't have that item.");
        }
    }

    @Override
    public String undo() {
        if (executed) {
            if (player.takeItem(target)) {
                return "You took " + target + " from the room.";
            } else {
                return "You couldn't take " + target + " from the room.";
            }
        }
        return "You never removed that item..";
    }
}
