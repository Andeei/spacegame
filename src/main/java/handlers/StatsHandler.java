package handlers;

import commands.Command;
import commands.InventoryCommand;
import commands.StatsCommand;
import model.Player;

public class StatsHandler extends CommandHandler {

    private final Player player;

    public StatsHandler(Player player) {
        this.player = player;
    }

    @Override
    public Command tryParse(String input ) {
        String[] s = splitInput( input );

        // check if first word is an inventory word
        if( s.length == 1 ) {
            if( s[0].equals( "stats" ) ) {
                return new StatsCommand( player );
            } else {
                return passToNext( input );
            }
        }
        return passToNext( input );
    }



}
