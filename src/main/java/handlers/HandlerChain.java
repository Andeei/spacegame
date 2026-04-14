package handlers;

import controller.Command;
import model.Player;
import view.GameView;

public class HandlerChain {

    private final CommandHandler chainHead;

    public HandlerChain( Player player, GameView view ) {

        CommandHandler move = new MoveHandler( player );
        CommandHandler take = new TakeHandler( player );
        CommandHandler inv = new InventoryHandler( player );
        CommandHandler unknown = new UnknownHandler(view);


        move.setNext( take );
        take.setNext( inv );
        inv.setNext( unknown );

        this.chainHead = move;

    }


    public Command parse( String input ) {
        return chainHead.tryParse( input );
    }


}
