package commands;

import model.Player;

public class UseCommand implements Command {
    private final String target;
    private final Player player;
    private boolean executed = false;

    public UseCommand(String target, Player player) {
        this.target = target;
        this.player = player;
    }

    @Override
    public void execute() {
        this.executed = this.player.getPlayerState().tryUse(player, target);
    }

    @Override
    public String undo() {
        return "You can't undo using something.";
    }

}
