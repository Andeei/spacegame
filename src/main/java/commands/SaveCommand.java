package commands;

import model.Player;

public class SaveCommand implements Command {
    private final Player player;

    public SaveCommand( Player player ) {
        this.player = player;
    }

    @Override
    public String execute() {
        return player.serializeState();
    }

    @Override
    public String undo() {
        return "";
    }
}
