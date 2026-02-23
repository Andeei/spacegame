package model.handlers;

import model.commands.Command;
import model.Player;

public class HandlerChain {

    private final CommandHandler chainHead;

    public HandlerChain( Player player ) {

        // declare model.handlers
        CommandHandler move = new MoveHandler( player );
        CommandHandler take = new TakeHandler( player );
        CommandHandler inv = new InventoryHandler( player );
        CommandHandler undo = new UndoHandler();
        CommandHandler unknown = new UnknownHandler();

        // link model.handlers in chain
        move.setNext( take );
        take.setNext( inv );
        inv.setNext( undo );
        undo.setNext( unknown );

        // set chain start
        this.chainHead = move;

    }

    // send input to first handler in chain
    public Command parse( String input ) {
        return chainHead.tryParse( input );
    }


}
