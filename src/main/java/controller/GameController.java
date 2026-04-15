package controller;

import commands.Command;
import commands.CommandInvoker;
import handlers.HandlerChain;
import model.Player;

import java.util.Scanner;

public class GameController {
    private HandlerChain chain;
    private final CommandInvoker invoker = new CommandInvoker();
    private final Scanner scanner = new Scanner( System.in );


    public GameController( Player player ) {
        chain = new HandlerChain( player );
    }
    public void setPlayer(Player player) {
        this.chain = new HandlerChain(player);
    }

    public String getInput() {
        return scanner.nextLine().trim().toLowerCase();
    }

    public Command parseInput( String input ) {
        return chain.parse( input );
    }

    public void invokeCommand( Command cmd ) {
        invoker.invoke(cmd);
    }

    public String undo() { return this.invoker.undo(); }
}
