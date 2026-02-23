package model.handlers;

import model.commands.InventoryCommand;
import model.commands.Command;
import model.Player;

public class InventoryHandler extends CommandHandler {
    private final Player player;

    public InventoryHandler( Player player ) {
        this.player = player;
    }

    @Override
    public Command tryParse( String input ) {
        String[] s = splitInput( input );

        // check if first word is an inventory word
        if( s.length == 1 ) {
            if( s[0].equals( "inv" ) || s[0].equals( "inventory" ) ) {
                return new InventoryCommand( player );
            } else {
                return passToNext( input );
            }
        }
        return passToNext( input );
    }

}
