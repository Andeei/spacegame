package commands;

import model.Player;

/*
    Save current player and game state into a JSON
 */
public class SaveCommand implements Command {
    private final Player player;

    public SaveCommand( Player player ) {
        this.player = player;
    }

    @Override
    public void execute() {
         player.getModel().getView().printMessage(player.serializeState());
    }

    @Override
    public String undo() {
        // TODO rollback save?
        return "";
    }
}
