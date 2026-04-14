package controller;

import handlers.HandlerChain;
import model.Player;
import view.GameView;

import java.util.Scanner;

public class GameController {
    private final HandlerChain chain;
    private final CommandInvoker invoker = new CommandInvoker();


    public GameController( Player player, GameView view ) {
        chain = new HandlerChain( player, view );
    }

    public String getInput() {
        Scanner scanner = new Scanner( System.in );
        return scanner.nextLine().toLowerCase();
    }

    public Command parseInput( String input ) {

        return chain.parse( input );
    }

    public String invokeCommand( Command cmd ) {
        return cmd.execute();
    }


}
