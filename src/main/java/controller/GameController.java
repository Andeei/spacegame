package controller;

import handlers.HandlerChain;
import model.Player;

import java.util.Scanner;

public class GameController {
    private final HandlerChain chain;
    private final CommandInvoker invoker = new CommandInvoker();


    public GameController( Player player ) {
        chain = new HandlerChain( player );
    }

    public String getInput() {
        Scanner scanner = new Scanner( System.in );
        return scanner.nextLine().toLowerCase();
    }

    public Command parseInput( String input ) {
        return chain.parse( input );
    }

    // TODO: add a check to see if it is an undo command object, then call cmd.undo() instead
    //TODO: create UndoCommand
    //TODO: create UndoHandler
    public String invokeCommand( Command cmd ) {
        return cmd.execute();
    }


}
