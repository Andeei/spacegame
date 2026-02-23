package handlers;

import commands.InventoryCommand;
import commands.UndoCommand;
import controller.Command;

public class UndoHandler extends CommandHandler{

    @Override
    public Command tryParse(String input ) {

            if( input.equals( "undo" ) ) {
                return new UndoCommand();
            } else {
                return passToNext( input );
            }
    }

}
