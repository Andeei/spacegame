package handlers;

import commands.UnknownCommand;
import commands.Command;
import model.Player;

public class UnknownHandler extends CommandHandler {
    private final Player player;

    public UnknownHandler( Player player ) {
        this.player = player;
    }

    @Override
    public Command tryParse( String input ) {
        return new UnknownCommand(player);
    }

}
