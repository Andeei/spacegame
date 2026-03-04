package spacegame;

import commands.Command;
import controller.GameController;
import model.*;
import view.GameView;

import java.io.IOException;
import java.util.Set;

public enum GameEngine {

    INSTANCE;

    private final GameModel model;
    private final GameController controller;
    private final GameView view;
    private Player player;


    GameEngine() {
        this.view = new GameView();
        this.model = new GameModel( view );
        this.player = new Player( model );
        this.controller = new GameController( player );
    }

    public void run() throws IOException {
        System.out.println( "Game engine is running" );

        model.loadFromJSON();
        player.setCurrentRoom( "start" );

        Room currentRoom = player.getCurrentRoom();

        // testing loading
        view.welcomeMessage( "New Game", "Load Save");

        String inpt = controller.getInput();

        if (inpt.equals( "load" )) {
            this.player = player.deserializeState();
            this.player.setModel( this.model );

            //added
            String roomName = this.player.getCurrentRoomName();
            if (roomName == null) {
                roomName = "start";
            }
            this.player.setCurrentRoom(roomName);

            this.controller.setPlayer(this.player);
        }



        view.printMessage( "-".repeat(50) );


        // int turns = 0;

        while( !model.isGameOver() ) {

            // turns++;

            view.showPrompt();
            // get input:
            String input = controller.getInput();

            if (input.equals( "undo" )) {
               view.render( controller.getInvoker().undo() );
            } else {


                // execute command & show output
                Command cmd = controller.parseInput( input );

                // print result of command
                String result = controller.invokeCommand( cmd );
                if( result != null ) {
                    view.printMessage( result );
                }

            }

            // update current room
            currentRoom = this.player.getCurrentRoom();

           // print description of next room
            view.welcomeMessage( currentRoom.getRoomDescription(), currentRoom.printItemDescriptions() );

            // bottom line under new room description
            view.printMessage( "-".repeat(50) );

            if( Set.of( "exit", "quit", "esc" ).contains( input ) ) {
                model.setQuitRequested( true );
            }


        }

    }

}

