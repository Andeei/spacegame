package commands;

import model.Player;

// Equips an item to the player
// Must be in the player's inventory'
public class EquipCommand implements Command {
    private final Player player;
    private final String target;
    private boolean executed = false;

    public EquipCommand(Player player, String target) {
        this.player = player;
        this.target = target;
    }

    @Override
    public void execute() {
        this.executed = player.getPlayerState().tryEquip(player, target);
    }

    @Override
    public String undo() {
        return "You can't undo equipping yet..";
    }
}
