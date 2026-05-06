package commands;

import model.Player;

public class BuyCommand implements Command {
    private final Player player;
    private final String target;
    private boolean executed = false;

    public BuyCommand(Player player, String target) {
        this.player = player;
        this.target = target;
    }

    @Override
    public void execute() {
        this.executed = player.getPlayerState().tryBuy(player, target);
    }

    @Override
    public String undo() {
        return "You can't undo buying something.";
    }
}
