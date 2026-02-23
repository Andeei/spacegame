package controller;

import commands.UndoCommand;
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

    public String invokeCommand( Command cmd ) {

        if (cmd instanceof UndoCommand) return invoker.undo();
        return invoker.invoke(cmd);
    }


}
