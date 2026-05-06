package handlers;

import commands.Command;
import commands.RemoveCommand;
import model.Player;

public class RemoveHandler extends CommandHandler {
    private final Player player;

    public RemoveHandler( Player player ) {
        this.player = player;
    }

    @Override
    public Command tryParse( String input ) {
        String[] s = splitInput( input );

        if( s.length >= 2 && isRemovePrefix(s[0])) {
            String target = input.substring( s[0].length() ).trim();
            return new RemoveCommand( player, target );
        }

        return passToNext( input );
    }

    private boolean isRemovePrefix( String input ) {
        return switch (input) {
            case "remove", "drop", "discard" -> true;
            default -> false;
        };
    }
}
