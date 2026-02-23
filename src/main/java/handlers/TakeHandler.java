package model.handlers;

import model.commands.TakeCommand;
import model.commands.Command;
import model.Player;

public class TakeHandler extends CommandHandler {
    private final Player player;

    public TakeHandler( Player player ) {
        this.player = player;
    }

    @Override
    public Command tryParse( String input ) {
        String[] s = splitInput( input );

        // check if first word is take word & 2 words typed
        if( s.length == 2 && isTakePrefix( s[0] ) ) {
            return new TakeCommand( s[1], player );
        } else {
            return passToNext( input );
        }
    }


    private boolean isTakePrefix( String input ) {
        return switch ( input ) {
            case "get", "take", "grab" -> true;
            default -> false;
        };
    }


}
