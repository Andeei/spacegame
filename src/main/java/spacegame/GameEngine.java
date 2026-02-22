package spacegame;

import controller.Command;
import controller.GameController;
import model.*;
import model.items.Item;
import view.GameView;

import java.io.IOException;
import java.util.Set;

public enum GameEngine {

    INSTANCE;

    private final GameModel model;
    private final GameController controller;
    private final GameView view;
    private final Player player;


    GameEngine() {
        this.view = new GameView();
        this.model = new GameModel( view );
        this.player = new Player( model );
        this.controller = new GameController( player, view );
    }

    public void run() throws IOException {
        System.out.println( "Game engine is running" );

        model.loadFromJSON();
        player.setCurrentRoom( "start" );

        Room currentRoom = player.getCurrentRoom();

        // since the description gets printed at the end of the loop
        // printing the first room description here
        view.welcomeMessage( currentRoom.getRoomDescription(), currentRoom.printItemDescriptions() );


        // int turns = 0;

        while( !model.isGameOver() ) {

            // turns++;

            System.out.println( "-------------------------------------" );

            // System.out.println("Turn: " + turns);

            // get the current room
            currentRoom = player.getCurrentRoom();

            // print room description
            // view.printMessage( currentRoom.getRoomDescription() );


            // describe items in room
            // for ( Item item : currentRoom.getRoomItems() ) {
            //    view.printMessage( item.getDescription() );
            // }

            view.showPrompt();
            // get input:
            String input = controller.getInput();

            // execute command & show output
            Command cmd = controller.parseInput( input );

            //maybe this is bad
            String result = controller.invokeCommand( cmd );
            if ( result != null ) {
                view.printMessage( result );
            }

            // i think this is wrong
            if ( cmd != null ) {
                controller.printRoomDescription();
            }
            // view.printMessage( controller.invokeCommand( cmd ) );


            if( Set.of( "exit", "quit", "esc" ).contains( input ) ) {
                model.setQuitRequested( true );
            }


        }

    }

}