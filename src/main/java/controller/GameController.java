package controller;

import handlers.HandlerChain;
import model.Player;
import view.GameView;

import java.util.Scanner;

public class GameController {
    private final HandlerChain chain;
    private final CommandInvoker invoker = new CommandInvoker();
    private final GameView view;
    private final Player player;

    public GameController( Player player, GameView view ) {

        chain = new HandlerChain( player );
        this.view = view;
        this.player = player;
    }

    public String getInput() {
        Scanner scanner = new Scanner( System.in );
        return scanner.nextLine().toLowerCase();
    }

    public Command parseInput( String input ) {
        return chain.parse( input );
    }

    public void invokeCommand( Command cmd ) {

        view.printMessage( cmd.execute() );

    }


    // maybe this should go in view somehow
    public void printRoomDescription() {
        view.render( player.getCurrentRoom().getRoomDescription() );
        view.render( player.getCurrentRoom().printItemDescriptions() );
    }


}
