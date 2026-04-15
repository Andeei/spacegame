package handlers;

import commands.TakeCommand;
import commands.Command;
import model.Player;

public class TakeHandler extends CommandHandler {
    private final Player player;

    public TakeHandler( Player player ) {
        this.player = player;
    }

    @Override
    public Command tryParse( String input ) {
        String[] s = splitInput( input );

        // check if first word is take word and an item was typed
        if( s.length >= 2 && isTakePrefix( s[0] ) ) {
            String target = input.substring(s[0].length()).trim();
            return new TakeCommand( target, player );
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
